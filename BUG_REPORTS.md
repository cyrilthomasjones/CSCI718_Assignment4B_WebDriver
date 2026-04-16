# Bug Reports - Red Ball Pizza Website Testing
## https://students.cs.ndsu.nodak.edu/~myronovy/testing/home.html

---

## BUG REPORT #1

| Field              | Details |
|--------------------|---------|
| **Bug ID**         | BUG-001 |
| **Title**          | Typo in heading: "BUILTT YOUR PIZZA" should be "BUILD YOUR PIZZA" |
| **Error Type**     | ERROR TYPE 1: Syntax and Semantics |
| **Severity**       | Medium |
| **Priority**       | Low |
| **Status**         | Open |
| **Found By**       | [Your Name] |
| **Date Found**     | [Date] |
| **Environment**    | Chrome (latest), macOS/Windows |
| **URL**            | https://students.cs.ndsu.nodak.edu/~myronovy/testing/home.html |

**Description:**
The main heading in the pizza builder section reads "BUILTT YOUR PIZZA" with a double "T". The correct spelling should be "BUILD YOUR PIZZA".

**Steps to Reproduce:**
1. Open the home page URL in a browser.
2. Look at the section heading above the pizza customization area.
3. Observe the heading text.

**Expected Result:**
The heading should read: **"BUILD YOUR PIZZA"**

**Actual Result:**
The heading reads: **"BUILTT YOUR PIZZA"** (extra "T")

**Screenshot:** See `test-output/screenshots/buildPizzaHeading_*.png`

**Testing Type:** Static Testing (visual inspection of page content)

---

## BUG REPORT #2

| Field              | Details |
|--------------------|---------|
| **Bug ID**         | BUG-002 |
| **Title**          | Typo in footer: "Red Boll Pizza" should be "Red Ball Pizza" |
| **Error Type**     | ERROR TYPE 1: Syntax and Semantics |
| **Severity**       | Medium |
| **Priority**       | Low |
| **Status**         | Open |
| **Found By**       | [Your Name] |
| **Date Found**     | [Date] |
| **Environment**    | Chrome (latest), macOS/Windows |
| **URL**            | https://students.cs.ndsu.nodak.edu/~myronovy/testing/home.html |

**Description:**
In the "CUSTOMER SERVICE" section of the footer, the company name is misspelled as "Red Boll Pizza" instead of "Red Ball Pizza".

**Steps to Reproduce:**
1. Open the home page URL in a browser.
2. Scroll down to the footer area.
3. Look at the "CUSTOMER SERVICE" section.
4. Read the last item in the list.

**Expected Result:**
The text should read: **"Red Ball Pizza"**

**Actual Result:**
The text reads: **"Red Boll Pizza"** ("Boll" instead of "Ball")

**Screenshot:** See `test-output/screenshots/footerCompanyName_*.png`

**Testing Type:** Static Testing (visual inspection of page content)

---

## BUG REPORT #3

| Field              | Details |
|--------------------|---------|
| **Bug ID**         | BUG-003 |
| **Title**          | All navigation links are broken (point to "#") |
| **Error Type**     | ERROR TYPE 5: Navigation & User Flow |
| **Severity**       | High |
| **Priority**       | High |
| **Status**         | Open |
| **Found By**       | [Your Name] |
| **Date Found**     | [Date] |
| **Environment**    | Chrome (latest), macOS/Windows |
| **URL**            | https://students.cs.ndsu.nodak.edu/~myronovy/testing/home.html |

**Description:**
The navigation links (home, menu, directions, coupons, orders, catering, reviews) all have their `href` attribute set to `"#"`. Clicking any of these links does not navigate to a different page; it just scrolls to the top of the current page.

**Steps to Reproduce:**
1. Open the home page URL in a browser.
2. Click on any navigation link (e.g., "menu", "directions", "coupons").
3. Observe the URL and page content.

**Expected Result:**
Each navigation link should navigate to its corresponding page (e.g., a menu page, a directions page, etc.).

**Actual Result:**
All navigation links point to `"#"` — clicking them does nothing useful. The URL changes to `home.html#` and the page stays the same.

**Screenshot:** See `test-output/screenshots/brokenLinks_*.png`

**Testing Type:** Dynamic Testing (clicking links and verifying behavior)

---

## BUG REPORT #4

| Field              | Details |
|--------------------|---------|
| **Bug ID**         | BUG-004 |
| **Title**          | Images lack descriptive alt text (Accessibility violation) |
| **Error Type**     | ERROR TYPE 8: Accessibility |
| **Severity**       | High |
| **Priority**       | Medium |
| **Status**         | Open |
| **Found By**       | [Your Name] |
| **Date Found**     | [Date] |
| **Environment**    | Chrome (latest), macOS/Windows |
| **URL**            | https://students.cs.ndsu.nodak.edu/~myronovy/testing/home.html |

**Description:**
Several images on the page either have missing `alt` attributes or have non-descriptive alt text (e.g., "full", "left", "right", "none"). The logo image alt text just says "Red Ball Pizza" which is acceptable, but the topping placement images have alt text that doesn't describe the purpose of the image to screen reader users.

**Steps to Reproduce:**
1. Open the home page URL in a browser.
2. Open Developer Tools (F12).
3. Inspect the `<img>` tags in the pizza builder section.
4. Check the `alt` attributes of the topping placement radio button images.

**Expected Result:**
Images should have descriptive alt text such as:
- "Full pizza topping placement"
- "Left half topping placement"
- "Right half topping placement"
- "No topping placement"

**Actual Result:**
Images have non-descriptive alt text: "full", "left", "right", "none"

**Screenshot:** See `test-output/screenshots/accessibilityImages_*.png`

**Testing Type:** Static Testing (HTML inspection) + Dynamic Testing (automated Selenium check)

---

## BUG REPORT #5 (BONUS)

| Field              | Details |
|--------------------|---------|
| **Bug ID**         | BUG-005 |
| **Title**          | No input validation on pizza quantity field |
| **Error Type**     | ERROR TYPE 9: Error Handling & Messages |
| **Severity**       | Medium |
| **Priority**       | Medium |
| **Status**         | Open |
| **Found By**       | [Your Name] |
| **Date Found**     | [Date] |
| **Environment**    | Chrome (latest), macOS/Windows |
| **URL**            | https://students.cs.ndsu.nodak.edu/~myronovy/testing/home.html |

**Description:**
The quantity input field does not validate user input. Users can enter negative numbers (e.g., -1), zero (0), or extremely large numbers (99999) without any error message or validation feedback.

**Steps to Reproduce:**
1. Open the home page URL in a browser.
2. In the Quantity field, type "-1".
3. Click "ADD TO CART".
4. Observe: no error message is displayed.
5. Repeat with "0" and "99999".

**Expected Result:**
The application should validate the quantity input and show an error message for invalid values (negative numbers, zero, or unreasonably large numbers).

**Actual Result:**
No validation occurs. The application accepts any value without feedback.

**Screenshot:** See `test-output/screenshots/negativeQuantity_*.png`

**Testing Type:** Dynamic Testing (entering invalid values and observing behavior)
