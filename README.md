# 🍕 Pizza Website - System Functional Exploratory Testing
## Selenium WebDriver (Java) Test Framework

---

## 📌 Project Overview
This project implements an automated testing framework using **Selenium WebDriver with Java** to test the **Red Ball Pizza** web application.

- **Course:** CSCI 718 — Software Testing  
- **Assignment:** Assignment 04 — Selenium WebDriver Test Framework  
- **Target URL:**  
  https://students.cs.ndsu.nodak.edu/~myronovy/testing/home.html  

The framework performs both **Static Testing** (structure/content validation) and **Dynamic Testing** (user interaction simulation).

---

## 🧰 Tech Stack
- Java (JDK 17+)
- Maven
- Selenium WebDriver 4.18
- TestNG 7.9
- WebDriverManager (auto manages ChromeDriver)

---

## ⚙️ Prerequisites

1. **Java JDK 17+** installed  
2. **Maven** installed  
3. **Google Chrome** browser installed  
4. Internet connection  

### Verify installation:
```bash
java -version
mvn -version
```

---

## 📁 Project Structure

```
Assignment 04/
├── pom.xml
├── README.md
├── TEST_CASES.md
├── BUG_REPORTS.md
├── src/test/java/
│   ├── base/
│   │   └── BaseTest.java
│   └── tests/
│       ├── StaticTests.java
│       └── DynamicTests.java
├── test-output/screenshots/
└── test-reports/
```

---

## 🧪 Test Strategy

### 🔹 Static Testing (ST-01 → ST-05)
Verifies page content without interaction:
- Page title
- Headings
- Image alt text (accessibility)
- Navigation links
- Page load state

### 🔹 Dynamic Testing (DT-01 → DT-05)
Simulates user behavior:
- Checkbox toggle
- Dropdown selection
- Radio button click
- Page scrolling
- Navigation link behavior

---

## ▶️ How to Run Tests

### Run ALL tests:
```bash
mvn clean test
```

### Run only Static tests:
```bash
mvn test -Dtest=StaticTests
```

### Run only Dynamic tests:
```bash
mvn test -Dtest=DynamicTests
```

### Run a single test:
```bash
mvn test -Dtest=StaticTests#checkImagesHaveAltText
```

---

## 📊 Test Results

| Metric | Value |
|------|------|
| Total Tests | 10 |
| Passed | 9 |
| Failed | 1 |
| Pass Rate | 90% |

### ❌ Failed Test
- **ST-03 — Image alt text validation**

👉 This test intentionally fails to expose an accessibility issue (BUG-004), where images contain **non-descriptive alt text**.

---

## 🐞 Bugs Identified

See `BUG_REPORTS.md` for full details.

1. **BUG-001:** Typo in heading ("BUILTT YOUR PIZZA")  
2. **BUG-002:** Typo in footer ("Red Boll Pizza")  
3. **BUG-003:** Navigation links do not work (`href="#"`)  
4. **BUG-004:** Images use non-descriptive alt text  
5. **BUG-005:** No validation on quantity input field  

---

## 📸 Test Evidence

After running tests:

- Screenshots:
```
test-output/screenshots/Run_<timestamp>/
```

- HTML Report:
```
test-reports/Report_<timestamp>.html
```

Screenshots are automatically captured for both **PASS and FAIL cases**.

---

## 🔍 Static vs Dynamic Testing

| Type | Description | Example |
|------|------------|--------|
| Static | Inspect without interaction | Checking headings, alt text |
| Dynamic | Simulate user actions | Clicking buttons, dropdowns |

---

## 🚀 Features

- Automated UI testing with Selenium
- Headless Chrome execution
- Automatic screenshot capture
- HTML reporting
- Maven-based project structure
- Separation of static and dynamic tests

---

## 🧠 Key Learning Outcomes

- Designing Selenium automation frameworks  
- Static vs Dynamic testing strategies  
- Writing maintainable test cases  
- Detecting accessibility issues via automation  
- Linking test failures to real bugs  

---

## 👤 Author

**Cyril Thomas Jones**

---

## 📌 Notes

- WebDriverManager eliminates manual ChromeDriver setup  
- ST-03 intentionally fails to highlight an accessibility issue  
- Framework supports repeatable automated testing  

---