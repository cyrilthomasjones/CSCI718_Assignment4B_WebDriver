# Test Cases Document - Red Ball Pizza Website
## System Functional Exploratory Testing
### URL: https://students.cs.ndsu.nodak.edu/~myronovy/testing/home.html

---

## Test Case Summary

| Test Case ID | Error Type | Test Name | Type | Expected to Pass? |
|-------------|------------|-----------|------|-------------------|
| TC-01 | TYPE 1 | Page title exists | Static | Yes |
| TC-02 | TYPE 1 | "BUILTT" typo check | Static | **No (Bug)** |
| TC-03 | TYPE 1 | "Red Boll" typo check | Static | **No (Bug)** |
| TC-04 | TYPE 1 | Headings not empty | Static | Yes |
| TC-05 | TYPE 1 | No placeholder text | Static | Yes |
| TC-06 | TYPE 2 | Logo image loads | Dynamic | Yes |
| TC-07 | TYPE 2 | All images load | Dynamic | Yes |
| TC-08 | TYPE 2 | Main sections visible | Dynamic | Yes |
| TC-09 | TYPE 2 | Shopping cart table exists | Dynamic | Yes |
| TC-10 | TYPE 3 | Add to Cart button exists | Dynamic | Yes |
| TC-11 | TYPE 3 | Pizza size dropdown works | Dynamic | Yes |
| TC-12 | TYPE 3 | Topping checkboxes work | Dynamic | Yes |
| TC-13 | TYPE 3 | Radio buttons exist | Dynamic | Yes |
| TC-14 | TYPE 3 | Quantity input exists | Dynamic | Yes |
| TC-15 | TYPE 3 | Add pizza to cart workflow | Dynamic | Verify |
| TC-16 | TYPE 4 | Mobile view check | Dynamic | Verify |
| TC-17 | TYPE 4 | Tablet view check | Dynamic | Yes |
| TC-18 | TYPE 4 | Images responsive on mobile | Dynamic | Verify |
| TC-19 | TYPE 4 | Viewport meta tag exists | Static | Verify |
| TC-20 | TYPE 5 | Nav links not broken | Dynamic | **No (Bug)** |
| TC-21 | TYPE 5 | Navigation bar exists | Static | Yes |
| TC-22 | TYPE 5 | Footer links exist | Static | Yes |
| TC-23 | TYPE 5 | Home link works | Dynamic | Yes |
| TC-24 | TYPE 6 | Page load time < 10s | Dynamic | Yes |
| TC-25 | TYPE 6 | Document fully loaded | Dynamic | Yes |
| TC-26 | TYPE 6 | No JavaScript errors | Dynamic | Verify |
| TC-27 | TYPE 8 | Images have alt text | Static | **No (Bug)** |
| TC-28 | TYPE 8 | Form inputs have labels | Static | Verify |
| TC-29 | TYPE 8 | HTML lang attribute | Static | Verify |
| TC-30 | TYPE 8 | Heading hierarchy | Static | Yes |
| TC-31 | TYPE 8 | Keyboard focusable elements | Dynamic | Verify |
| TC-32 | TYPE 9 | Zero quantity input | Dynamic | Verify |
| TC-33 | TYPE 9 | Negative quantity input | Dynamic | **No (Bug)** |
| TC-34 | TYPE 9 | Very large quantity input | Dynamic | Verify |
| TC-35 | TYPE 9 | No toppings selected | Dynamic | Verify |

---

## Detailed Test Cases

### TC-02: Check "BUILTT YOUR PIZZA" Typo
- **Precondition:** Page is loaded
- **Steps:** Read the heading text of the pizza builder section
- **Expected:** Heading should say "BUILD YOUR PIZZA"
- **Actual:** Heading says "BUILTT YOUR PIZZA" — **FAIL**
- **Error Type:** TYPE 1 - Syntax and Semantics

### TC-03: Check "Red Boll Pizza" Typo
- **Precondition:** Page is loaded
- **Steps:** Read the footer under "CUSTOMER SERVICE"
- **Expected:** Company name should be "Red Ball Pizza"
- **Actual:** Company name says "Red Boll Pizza" — **FAIL**
- **Error Type:** TYPE 1 - Syntax and Semantics

### TC-20: Check Navigation Links Are Not Broken
- **Precondition:** Page is loaded
- **Steps:** Click each navigation link (home, menu, directions, coupons, orders, catering, reviews)
- **Expected:** Each link navigates to a real page
- **Actual:** All links point to "#" and don't navigate anywhere — **FAIL**
- **Error Type:** TYPE 5 - Navigation & User Flow

### TC-27: Check Images Have Alt Text
- **Precondition:** Page is loaded
- **Steps:** Inspect all `<img>` elements for `alt` attributes
- **Expected:** All images should have descriptive alt text
- **Actual:** Some images have non-descriptive alt text — **FAIL**
- **Error Type:** TYPE 8 - Accessibility

### TC-33: Negative Quantity Input Validation
- **Precondition:** Page is loaded
- **Steps:** Enter "-1" in quantity field, click Add to Cart
- **Expected:** Error message should appear for invalid quantity
- **Actual:** No validation, negative quantity is accepted — **FAIL**
- **Error Type:** TYPE 9 - Error Handling & Messages
