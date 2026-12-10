package com.rodrigo.tests.mobile;

import com.rodrigo.automation.mobile.screens.GesturesScreen;
import com.rodrigo.automation.mobile.screens.HomeScreen;
import com.rodrigo.automation.mobile.screens.TapScreen;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

public class GesturesTest extends BaseMobileTest{

    @Test
    @Story("Swipe Functionality")
    @Description("Verifies that the swipe works as expected")
    public void verifySwipe(){
        HomeScreen homeScreen = new HomeScreen();
        GesturesScreen gesturesScreen = new GesturesScreen();
        homeScreen.clickOnGesturesCard();
        gesturesScreen.openGesturesScreen();
        gesturesScreen.leftGesture().upGesture().rightGesture().downGesture();
    }

    @Test
    @Story("Tap Functionality")
    @Description("Verifies that the tap works as expected")
    public void verifyTap(){
        HomeScreen homeScreen = new HomeScreen();
        TapScreen tapScreen = new TapScreen();
        homeScreen.clickOnGesturesCard();
        tapScreen.tapCard(15);

    }

}
