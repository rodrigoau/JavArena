package com.rodrigo.automation.mobile.screens;

import com.rodrigo.automation.mobile.BaseMobilePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class TapScreen extends BaseMobilePage {

    public TapScreen() { super(); }

    private final By tapLocator = AppiumBy.xpath("//*[@resource-id='gestures_tap_target']");

    public TapScreen tapCard(int tapTimes){
        for (int i=0; i<=tapTimes; i++){
            driver.findElement(tapLocator).click();
        }
        return this;
    }
}
