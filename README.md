# Pizza Website - System Functional Exploratory Testing
## Selenium WebDriver (Java) Test Framework

### Project Overview
This project tests the **Red Ball Pizza** web application using Selenium WebDriver with Java.  
**Target URL:** https://students.cs.ndsu.nodak.edu/~myronovy/testing/home.html

---

### Prerequisites
1. **Java JDK 17+** installed ([Download](https://adoptium.net/))
2. **Maven** installed ([Download](https://maven.apache.org/download.cgi))
3. **Google Chrome** browser installed
4. (ChromeDriver is auto-downloaded by WebDriverManager — no manual setup needed)

### How to Verify Prerequisites
```bash
java -version      # Should show 17+
mvn -version       # Should show Maven version
```

---

### Project Structure
```
demo_Project/
├── pom.xml                          # Maven config (dependencies)
├── README.md                        # This file
├── TEST_CASES.md                    # All test cases documented
├── BUG_REPORTS.md                   # 5 bug reports with details
├── src/test/java/
│   ├── base/
│   │   └── BaseTest.java            # Base class (setup, teardown, screenshot)
│   └── tests/
│       ├── SyntaxSemanticsTest.java  # ERROR TYPE 1 tests
│       ├── LayoutVisualTest.java     # ERROR TYPE 2 tests
│       ├── UIElementsControlsTest.java # ERROR TYPE 3 tests
│       ├── ResponsivenessTest.java   # ERROR TYPE 4 tests
│       ├── NavigationTest.java       # ERROR TYPE 5 tests
│       ├── LoadingBehaviorTest.java  # ERROR TYPE 6 tests
│       ├── AccessibilityTest.java    # ERROR TYPE 8 tests
│       └── ErrorHandlingTest.java    # ERROR TYPE 9 tests
└── test-output/screenshots/          # Screenshots saved here after running
```

---

### How to Run ALL Tests
```bash
cd demo_Project
mvn clean test
```

### How to Run a SINGLE Test Class
```bash
# Example: run only Syntax tests
mvn test -Dtest=tests.SyntaxSemanticsTest

# Example: run only Navigation tests
mvn test -Dtest=tests.NavigationTest

# Example: run only Accessibility tests
mvn test -Dtest=tests.AccessibilityTest
```

### How to Run a SINGLE Test Method
```bash
mvn test -Dtest=tests.SyntaxSemanticsTest#testBuildPizzaHeadingSpelling
```

---

### Screenshots
- Screenshots are **automatically taken** for every test (pass or fail).
- Failed tests also get an automatic failure screenshot.
- All screenshots are saved in: `test-output/screenshots/`
- Use these screenshots as evidence in your submission.

---

### What Each Test File Covers

| Test File | Error Type | What It Tests |
|-----------|-----------|---------------|
| `SyntaxSemanticsTest.java` | TYPE 1 | Spelling errors, typos, empty headings |
| `LayoutVisualTest.java` | TYPE 2 | Broken images, missing sections, layout |
| `UIElementsControlsTest.java` | TYPE 3 | Buttons, dropdowns, checkboxes, inputs |
| `ResponsivenessTest.java` | TYPE 4 | Mobile/tablet views, viewport meta tag |
| `NavigationTest.java` | TYPE 5 | Broken links, nav menu, page flow |
| `LoadingBehaviorTest.java` | TYPE 6 | Page load time, ready state |
| `AccessibilityTest.java` | TYPE 8 | Alt text, labels, lang attribute, headings |
| `ErrorHandlingTest.java` | TYPE 9 | Invalid inputs, edge cases |

---

### Bugs Already Found (5 Bug Reports)
See `BUG_REPORTS.md` for full details:

1. **BUG-001:** "BUILTT YOUR PIZZA" typo (TYPE 1)
2. **BUG-002:** "Red Boll Pizza" typo in footer (TYPE 1)
3. **BUG-003:** All navigation links are broken / point to "#" (TYPE 5)
4. **BUG-004:** Images lack descriptive alt text (TYPE 8)
5. **BUG-005:** No input validation on quantity field (TYPE 9)

---

### Static vs Dynamic Testing

| Testing Type | Description | Examples in This Project |
|-------------|-------------|-------------------------|
| **Static** | Inspecting code/content without executing | Checking for typos, checking HTML for alt text, checking for meta tags |
| **Dynamic** | Running the application and interacting with it | Clicking buttons, filling forms, resizing browser, checking load time |

---

### Tips for Your Submission
1. Run `mvn clean test` and capture the terminal output
2. Collect screenshots from `test-output/screenshots/`
3. Use the `BUG_REPORTS.md` file — fill in [Your Name] and [Date]
4. Use the `TEST_CASES.md` file as your test case documentation
5. You may find MORE bugs when running — document them using the same format!

### Running Headless (No Browser Window)
If you want tests to run without opening a browser window, uncomment this line in `BaseTest.java`:
```java
// options.addArguments("--headless");
```
