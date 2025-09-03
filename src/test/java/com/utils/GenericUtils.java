package com.utils;

import java.util.Set;
import org.openqa.selenium.WebDriver;

public class GenericUtils {

    public WebDriver driver;

    public GenericUtils(WebDriver driver) {
        this.driver = driver;
    }

    public void switchToChildWindow() {
        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();

        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                System.out.println("Switched to child window: " + driver.getCurrentUrl());
                return;
            }
        }

        throw new RuntimeException("No child window found to switch to.");
    }
}
