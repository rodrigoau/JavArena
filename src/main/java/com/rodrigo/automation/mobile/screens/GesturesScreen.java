package com.rodrigo.automation.mobile.screens;

import com.rodrigo.automation.mobile.BaseMobilePage;
import com.rodrigo.automation.mobile.Utils;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Map;

public class GesturesScreen extends BaseMobilePage {
    Utils utils = new Utils();

    public GesturesScreen() { super(); }

    private final By swipeTabLocator = AppiumBy.xpath("//*[@resource-id='gestures_tab_swipe']");
    private final By swipeArea = AppiumBy.xpath("//*[@resource-id='gestures_swipe_area']");

    public GesturesScreen openGesturesScreen() {
        driver.findElement(swipeTabLocator).click();
        return this;
    }

    public GesturesScreen leftGesture(){
        utils.swipe(swipeArea, Utils.Direction.LEFT);
        return this;
    }

    public GesturesScreen upGesture(){
        utils.swipe(swipeArea, Utils.Direction.UP);
        return this;
    }

    public GesturesScreen rightGesture(){
        utils.swipe(swipeArea, Utils.Direction.RIGHT);
        return this;
    }

    public GesturesScreen downGesture(){
        utils.swipe(swipeArea, Utils.Direction.DOWN);
        return this;
    }


}
