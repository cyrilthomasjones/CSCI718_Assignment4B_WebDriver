package tests;

/*
 * StaticTests.java - Static Testing
 *
 * Static testing means we just look at the page without clicking anything.
 * Like proofreading - we check text, images, links etc. just by reading them.
 *
 * 5 tests total:
 *   ST-01: Check if page has a title
 *   ST-02: Check if headings have text
 *   ST-03: Check if images have alt text and description (accessibility)
 *   ST-04: Check if navigation links exist
 *   ST-05: Check if page loaded completely
 */

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class StaticTests extends BaseTest {

    // ST-01: just check if the browser tab has a title
    @Test(description = "ST-01: Page title should not be empty")
    public void checkPageTitle() {
        String title = driver.getTitle();
        System.out.println("Page title: " + title);
        Assert.assertFalse(title.isEmpty(), "Page title should not be empty");
    }

    // ST-02: find all headings (h1, h2, h3) and make sure they have text
    @Test(description = "ST-02: Headings should exist and have text")
    public void checkHeadingsHaveText() {
        List<WebElement> headings = driver.findElements(By.cssSelector("h1, h2, h3"));
        System.out.println("Found " + headings.size() + " heading(s)");

        // there should be at least one heading on the page
        Assert.assertTrue(headings.size() > 0, "Page should have at least one heading");

        // loop through each heading and check its not blank
        for (WebElement h : headings) {
            String text = h.getText().trim();
            System.out.println("  " + h.getTagName() + ": " + text);
            Assert.assertFalse(text.isEmpty(), h.getTagName() + " should not be empty");
        }
    }

    // ST-03: images need descriptive alt text for screen readers
  @Test(description = "ST-03: All images should have descriptive alt text")
public void checkImagesHaveAltText() {
    List<WebElement> images = driver.findElements(By.tagName("img"));
    System.out.println("Found " + images.size() + " image(s)");

    int invalid = 0;
    for (WebElement img : images) {
        String alt = img.getAttribute("alt");

        if (alt == null || alt.trim().isEmpty()) {
            invalid++;
            System.out.println("  MISSING ALT: " + img.getAttribute("src"));
        } else {
            String normalized = alt.trim().toLowerCase();
            if (normalized.equals("full") ||
                normalized.equals("left") ||
                normalized.equals("right") ||
                normalized.equals("none")) {
                invalid++;
                System.out.println("  NON-DESCRIPTIVE ALT: " + alt + " -> " + img.getAttribute("src"));
            }
        }
    }

    Assert.assertEquals(invalid, 0,
            invalid + " image(s) have missing or non-descriptive alt text");
}

    // ST-04: page should have clickable links for navigation
    @Test(description = "ST-04: Navigation links should exist on the page")
    public void checkNavigationLinksExist() {
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Found " + links.size() + " link(s) on page");
        Assert.assertTrue(links.size() > 0, "Page should have at least one link");
    }

    // ST-05: use JavaScript to check if the page is done loading
    @Test(description = "ST-05: Page should be fully loaded")
    public void checkPageFullyLoaded() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String state = (String) js.executeScript("return document.readyState");
        System.out.println("Page ready state: " + state);
        Assert.assertEquals(state, "complete", "Page should be fully loaded");
    }
}
