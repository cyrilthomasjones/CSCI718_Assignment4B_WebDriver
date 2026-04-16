package tests;

/*
 * DynamicTests.java - Dynamic Testing
 *
 * Dynamic testing means we actually interact with the page like a real user.
 * We click buttons, select dropdowns, scroll around etc. and check what happens.
 *
 * 5 tests total:
 *   DT-01: Click a checkbox and see if it toggles
 *   DT-02: Select a pizza size from dropdown
 *   DT-03: Click a radio button and see if it gets selected
 *   DT-04: Scroll the page to the bottom
 *   DT-05: Click the Home link and make sure we stay on the site
 */

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class DynamicTests extends BaseTest {

    // DT-01: click first checkbox, check if it toggled
    @Test(description = "DT-01: Clicking a checkbox should toggle its state")
    public void clickCheckboxTogglesState() {
        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        Assert.assertTrue(checkboxes.size() > 0, "Page should have at least one checkbox");

        WebElement checkbox = checkboxes.get(0);
        boolean before = checkbox.isSelected();
        checkbox.click();
        boolean after = checkbox.isSelected();

        System.out.println("Checkbox: " + before + " -> " + after);
        Assert.assertNotEquals(before, after, "Checkbox state should change after click");
    }

    // DT-02: try selecting a different option from the pizza size dropdown
    @Test(description = "DT-02: Pizza size dropdown should allow selecting an option")
    public void selectFromDropdown() {
        List<WebElement> selects = driver.findElements(By.tagName("select"));
        Assert.assertTrue(selects.size() > 0, "Page should have at least one dropdown");

        Select dropdown = new Select(selects.get(0));
        List<WebElement> options = dropdown.getOptions();
        System.out.println("Dropdown has " + options.size() + " option(s)");
        Assert.assertTrue(options.size() > 1, "Dropdown should have multiple options");

        // pick the last option
        dropdown.selectByIndex(options.size() - 1);
        String selected = dropdown.getFirstSelectedOption().getText();
        System.out.println("Selected: " + selected);
        Assert.assertFalse(selected.isEmpty(), "Selected option should have text");
    }

    // DT-03: click a radio button and verify it becomes selected
    @Test(description = "DT-03: Clicking a radio button should select it")
    public void clickRadioButtonSelectsIt() {
        List<WebElement> radios = driver.findElements(By.cssSelector("input[type='radio']"));
        Assert.assertTrue(radios.size() > 0, "Page should have at least one radio button");

        WebElement radio = radios.get(0);
        radio.click();
        System.out.println("Radio selected: " + radio.isSelected());
        Assert.assertTrue(radio.isSelected(), "Radio button should be selected after click");
    }

    // DT-04: scroll to the bottom of the page using JavaScript
    @Test(description = "DT-04: Page should scroll to the bottom")
    public void scrollPageToBottom() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        Long before = (Long) js.executeScript("return window.scrollY");
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Long after = (Long) js.executeScript("return window.scrollY");

        System.out.println("Scroll position: " + before + " -> " + after);
        Assert.assertTrue(after > before, "Page should have scrolled down");
    }

    // DT-05: find the "home" link, click it, check we stay on the same site
    @Test(description = "DT-05: Home link should navigate within the site")
    public void clickHomeLinkNavigation() {
        List<WebElement> links = driver.findElements(By.tagName("a"));

        for (WebElement link : links) {
            if (link.getText().trim().equalsIgnoreCase("home")) {
                String before = driver.getCurrentUrl();
                link.click();
                String after = driver.getCurrentUrl();
                System.out.println("Before: " + before + "  After: " + after);
                Assert.assertTrue(after.contains("ndsu"), "Should stay on the same website");
                return;
            }
        }

        Assert.fail("Home link not found on the page");
    }
}
