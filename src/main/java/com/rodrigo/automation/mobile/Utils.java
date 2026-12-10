package com.rodrigo.automation.mobile;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Utils extends BaseMobilePage {

    public enum Direction { LEFT, RIGHT, UP, DOWN }

    private static final double DEFAULT_SWIPE_PERCENT = 0.75;
    private static final int DEFAULT_MAX_SCROLLS = 10;

    public Utils() { super(); }

    // ---------------------------------------------------------------------
    // SWIPE sobre un elemento
    // ---------------------------------------------------------------------

    public void swipe(By locator, Direction direction) {
        swipe(waitForElementVisible(locator), direction, DEFAULT_SWIPE_PERCENT);
    }

    public void swipe(By locator, Direction direction, double percent) {
        swipe(waitForElementVisible(locator), direction, percent);
    }

    public void swipe(WebElement element, Direction direction, double percent) {
        Map<String, Object> args = new HashMap<>();
        args.put("elementId", ((RemoteWebElement) element).getId());
        args.put("direction", direction.name().toLowerCase());
        args.put("percent", percent);
        driver.executeScript("mobile: swipeGesture", args);
    }

    public void swipeLeft(By locator)  { swipe(locator, Direction.LEFT); }
    public void swipeRight(By locator) { swipe(locator, Direction.RIGHT); }
    public void swipeUp(By locator)    { swipe(locator, Direction.UP); }
    public void swipeDown(By locator)  { swipe(locator, Direction.DOWN); }

    // ---------------------------------------------------------------------
    // SWIPE sobre la pantalla completa (sin elemento)
    // ---------------------------------------------------------------------

    public void swipe(Direction direction) {
        swipe(direction, DEFAULT_SWIPE_PERCENT);
    }

    public void swipe(Direction direction, double percent) {
        Map<String, Object> args = new HashMap<>(screenArea());
        args.put("direction", direction.name().toLowerCase());
        args.put("percent", percent);
        driver.executeScript("mobile: swipeGesture", args);
    }

    public void swipeLeft()  { swipe(Direction.LEFT); }
    public void swipeRight() { swipe(Direction.RIGHT); }
    public void swipeUp()    { swipe(Direction.UP); }
    public void swipeDown()  { swipe(Direction.DOWN); }

    // ---------------------------------------------------------------------
    // TAP
    // ---------------------------------------------------------------------

    /** Tap en el centro del elemento (espera a que sea visible). */
    public void tap(By locator) {
        tap(waitForElementVisible(locator));
    }

    /** Tap en el centro del elemento. */
    public void tap(WebElement element) {
        Map<String, Object> args = new HashMap<>();
        args.put("elementId", ((RemoteWebElement) element).getId());
        driver.executeScript("mobile: clickGesture", args);
    }

    /** Tap en coordenadas absolutas de la pantalla. */
    public void tap(int x, int y) {
        Map<String, Object> args = new HashMap<>();
        args.put("x", x);
        args.put("y", y);
        driver.executeScript("mobile: clickGesture", args);
    }

    // ---------------------------------------------------------------------
    // SCROLL INTO VIEW
    // ---------------------------------------------------------------------

    /**
     * Hace scroll hacia abajo hasta que el elemento sea visible.
     */
    public WebElement scrollIntoView(By locator) {
        return scrollIntoView(locator, Direction.DOWN, DEFAULT_MAX_SCROLLS);
    }

    /**
     * Hace scroll en la dirección indicada hasta encontrar el elemento.
     * Nota: con scrollGesture, DOWN = el contenido avanza hacia abajo (dedo hacia arriba).
     *
     * @param maxScrolls número máximo de intentos antes de fallar
     */
    public WebElement scrollIntoView(By locator, Direction direction, int maxScrolls) {
        for (int i = 0; i <= maxScrolls; i++) {
            List<WebElement> found = driver.findElements(locator);
            if (!found.isEmpty() && found.get(0).isDisplayed()) {
                return found.get(0);
            }

            Map<String, Object> args = new HashMap<>(screenArea());
            args.put("direction", direction.name().toLowerCase());
            args.put("percent", 0.7);
            Boolean canScrollMore = (Boolean) driver.executeScript("mobile: scrollGesture", args);

            // Llegó al final del contenido: última comprobación y salir
            if (Boolean.FALSE.equals(canScrollMore)) {
                found = driver.findElements(locator);
                if (!found.isEmpty() && found.get(0).isDisplayed()) {
                    return found.get(0);
                }
                break;
            }
        }
        throw new NoSuchElementException(
                "Elemento no encontrado tras hacer scroll " + direction + ": " + locator);
    }

    /**
     * Alternativa nativa de Android (UiScrollable): hace scroll hasta el texto indicado.
     */
    public WebElement scrollIntoViewByText(String text) {
        return driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))"
                        + ".scrollIntoView(new UiSelector().text(\"" + text + "\"))"));
    }

    /**
     * Alternativa nativa de Android (UiScrollable): hace scroll hasta el resource-id indicado.
     */
    public WebElement scrollIntoViewByResourceId(String resourceId) {
        return driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))"
                        + ".scrollIntoView(new UiSelector().resourceId(\"" + resourceId + "\"))"));
    }

    // ---------------------------------------------------------------------
    // Helpers
    // ---------------------------------------------------------------------

    /** Área central de la pantalla (deja márgenes para no tocar status/nav bar). */
    private Map<String, Object> screenArea() {
        Dimension size = driver.manage().window().getSize();
        int left = (int) (size.width * 0.1);
        int top = (int) (size.height * 0.2);
        Map<String, Object> area = new HashMap<>();
        area.put("left", left);
        area.put("top", top);
        area.put("width", (int) (size.width * 0.8));
        area.put("height", (int) (size.height * 0.6));
        return area;
    }
}
