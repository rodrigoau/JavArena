package com.rodrigo.tests.mobile;

import com.rodrigo.automation.mobile.screens.GesturesScreen;
import com.rodrigo.automation.mobile.screens.HomeScreen;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

public class GesturesTest extends BaseMobileTest{

    @Test
    @Story("Gestures Functionality")
    @Description("Verifies that the gestures works as expected")
    public void verifyGestures(){
        HomeScreen homeScreen = new HomeScreen();
        GesturesScreen gesturesScreen = new GesturesScreen();
        homeScreen.clickOnGesturesCard();
        gesturesScreen.openGesturesScreen();
        gesturesScreen.leftGesture().upGesture().rightGesture().downGesture();

    }

}
