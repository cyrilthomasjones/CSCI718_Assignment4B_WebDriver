package base;

/*
 * BaseTest.java
 *
 * This is the base class for my test project. Both StaticTests and DynamicTests
 * extend this class so they share the same browser setup code.
 *
 * What it does:
 *   - Opens Chrome browser before each test
 *   - Takes a screenshot after every test (pass or fail)
 *   - Closes browser after each test
 *   - Builds a simple HTML report at the end with all results
 *
 * To run: mvn clean test
 *
 * Screenshots go to: test-output/screenshots/Run_<timestamp>/
 * HTML report goes to: test-reports/Report_<timestamp>.html
 */

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BaseTest {

    // this is the Selenium browser controller - all tests use this
    protected WebDriver driver;

    // the website we are testing
    protected static final String BASE_URL =
            "https://students.cs.ndsu.nodak.edu/~myronovy/testing/home.html";

    // timestamp so each run gets its own folder and report file
    private static final String RUN_TIMESTAMP =
            new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

    // where screenshots and reports get saved
    private static final String SCREENSHOTS_DIR =
            "test-output/screenshots/Run_" + RUN_TIMESTAMP;
    private static final String REPORTS_DIR = "test-reports";

    // stores each test result so we can put them in the HTML report later
    private static final List<String[]> allResults = new ArrayList<>();
    // each entry: [className, methodName, description, status, duration, screenshotPath, errorMsg]

    // runs once before all tests - just creates the folders we need
    @BeforeSuite
    public void createFolders() {
        try {
            Files.createDirectories(Paths.get(SCREENSHOTS_DIR));
            Files.createDirectories(Paths.get(REPORTS_DIR));
            System.out.println("Screenshots folder: " + SCREENSHOTS_DIR);
            System.out.println("Report will be at: " + REPORTS_DIR + "/Report_" + RUN_TIMESTAMP + ".html");
        } catch (IOException e) {
            System.out.println("Error creating folders: " + e.getMessage());
        }
    }

    // runs before EACH test - opens a new Chrome browser and goes to the website
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // auto-downloads chromedriver
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");          // no visible browser window
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get(BASE_URL);
    }

    // runs after EACH test - takes screenshot, saves result, closes browser
    @AfterMethod
    public void tearDown(ITestResult result) {

        // take screenshot no matter what
        String screenshotFile = takeScreenshot(result.getMethod().getMethodName(),
                result.getStatus() == ITestResult.SUCCESS ? "PASS" : "FAIL");

        // figure out the status
        String status;
        if (result.getStatus() == ITestResult.SUCCESS) {
            status = "PASS";
        } else if (result.getStatus() == ITestResult.FAILURE) {
            status = "FAIL";
        } else {
            status = "SKIP";
        }

        // get error message if test failed
        String errorMsg = "";
        if (result.getThrowable() != null) {
            errorMsg = result.getThrowable().getMessage();
        }

        // calculate how long the test took
        long duration = result.getEndMillis() - result.getStartMillis();

        // save this result for the report
        String[] entry = {
            result.getTestClass().getRealClass().getSimpleName(),
            result.getMethod().getMethodName(),
            result.getMethod().getDescription(),
            status,
            duration + " ms",
            screenshotFile,
            errorMsg
        };
        allResults.add(entry);

        // close the browser
        if (driver != null) {
            driver.quit();
        }
    }

    // takes a screenshot and saves it as a .png file
    private String takeScreenshot(String testName, String status) {
        try {
            String fileName = testName + "_" + status + ".png";
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path destPath = Paths.get(SCREENSHOTS_DIR, fileName);
            Files.copy(srcFile.toPath(), destPath);
            System.out.println("  Screenshot saved: " + destPath);
            return destPath.toString();
        } catch (Exception e) {
            System.out.println("  Could not take screenshot: " + e.getMessage());
            return "";
        }
    }

    // runs once AFTER all tests are done - creates the HTML report
    @AfterSuite
    public void buildReport() {
        String reportFile = REPORTS_DIR + "/Report_" + RUN_TIMESTAMP + ".html";

        try {
            PrintWriter pw = new PrintWriter(new FileWriter(reportFile));

            // count pass/fail/skip
            int passed = 0, failed = 0, skipped = 0;
            for (String[] r : allResults) {
                if (r[3].equals("PASS")) passed++;
                else if (r[3].equals("FAIL")) failed++;
                else skipped++;
            }

            // write the HTML
            pw.println("<html><head>");
            pw.println("<title>Test Report - " + RUN_TIMESTAMP + "</title>");
            pw.println("<style>");
            pw.println("body { font-family: Arial, sans-serif; margin: 20px; }");
            pw.println("h1 { color: #333; }");
            pw.println(".info { margin-bottom: 15px; }");
            pw.println(".box { display: inline-block; padding: 10px 20px; color: white; margin-right: 10px; border-radius: 5px; font-weight: bold; }");
            pw.println(".green { background: #4CAF50; }");
            pw.println(".red { background: #f44336; }");
            pw.println(".orange { background: #FF9800; }");
            pw.println(".blue { background: #2196F3; }");
            pw.println("table { border-collapse: collapse; width: 100%; margin-top: 15px; }");
            pw.println("th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }");
            pw.println("th { background: #333; color: white; }");
            pw.println(".pass { color: green; font-weight: bold; }");
            pw.println(".fail { color: red; font-weight: bold; }");
            pw.println("img { max-width: 180px; border: 1px solid #ccc; }");
            pw.println(".err { color: red; font-size: 12px; }");
            pw.println("</style>");
            pw.println("</head><body>");

            pw.println("<h1>Test Report</h1>");
            pw.println("<div class='info'>");
            pw.println("<p><b>Date/Time:</b> " + RUN_TIMESTAMP + "</p>");
            pw.println("<p><b>Website Tested:</b> " + BASE_URL + "</p>");
            pw.println("</div>");

            // summary boxes
            pw.println("<div>");
            pw.println("<span class='box blue'>Total: " + allResults.size() + "</span>");
            pw.println("<span class='box green'>Passed: " + passed + "</span>");
            pw.println("<span class='box red'>Failed: " + failed + "</span>");
            pw.println("<span class='box orange'>Skipped: " + skipped + "</span>");
            pw.println("</div>");

            // results table
            pw.println("<table>");
            pw.println("<tr><th>#</th><th>Class</th><th>Test</th><th>Description</th><th>Status</th><th>Time</th><th>Screenshot</th><th>Error</th></tr>");

            for (int i = 0; i < allResults.size(); i++) {
                String[] r = allResults.get(i);
                String statusStyle = r[3].equals("PASS") ? "pass" : "fail";

                // make screenshot clickable link
                String imgHtml = "";
                if (!r[5].isEmpty()) {
                    String relPath = "../" + r[5];
                    imgHtml = "<a href='" + relPath + "' target='_blank'><img src='" + relPath + "'></a>";
                }

                // show error message if any
                String errHtml = r[6].isEmpty() ? "-" : "<span class='err'>" + safeHtml(r[6]) + "</span>";

                pw.println("<tr>");
                pw.println("<td>" + (i + 1) + "</td>");
                pw.println("<td>" + r[0] + "</td>");
                pw.println("<td>" + r[1] + "</td>");
                pw.println("<td>" + r[2] + "</td>");
                pw.println("<td class='" + statusStyle + "'>" + r[3] + "</td>");
                pw.println("<td>" + r[4] + "</td>");
                pw.println("<td>" + imgHtml + "</td>");
                pw.println("<td>" + errHtml + "</td>");
                pw.println("</tr>");
            }

            pw.println("</table>");
            pw.println("<p style='color:gray; margin-top:20px;'>Report generated: " + new Date() + "</p>");
            pw.println("</body></html>");
            pw.close();

            System.out.println("HTML Report saved: " + reportFile);
            System.out.println("Screenshots at: " + SCREENSHOTS_DIR);

        } catch (IOException e) {
            System.out.println("Could not create report: " + e.getMessage());
        }
    }

    // helper to make text safe for putting inside HTML
    private String safeHtml(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
