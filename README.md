# 📱 Swag Labs Mobile Automation Testing

This project is a mobile automation testing portfolio built using Katalon Studio and Appium on the Swag Labs Android application.

The framework is designed using the **Page Object Model (POM)** approach to improve:
- test readability
- reusability
- maintainability
- scalability

This project covers several mobile automation testing scenarios including:
- Login testing
- Add to cart
- Checkout flow
- Logout flow
- Negative validation testing
- Smoke testing
- Regression testing
- End-to-End (E2E) testing

---

# 🚀 Tech Stack

- Katalon Studio
- Appium
- Groovy
- Android SDK
- ADB
- Real Android Device Testing

---

# 📥 Application Under Test

Swag Labs Mobile App APK:

https://github.com/saucelabs/sample-app-mobile/releases

Package Name:

```text
com.swaglabsmobileapp
```

---

# 📂 Project Structure

```text
Project Root
│
├── Test Cases
│   ├── E2E
│   │   ├── TC_E2E_Checkout_Empty_Form
│   │   ├── TC_E2E_Checkout_Flow
│   │   ├── TC_E2E_Checkout_Multiple_Items
│   │   └── TC_E2E_Login_Logout
│   │
│   └── Features
│
├── Object Repository
│   ├── Page_Cart
│   ├── Page_Checkout
│   ├── Page_Complete
│   ├── Page_Inventory
│   └── Page_Login
│
├── Test Suites
│   ├── TS Regression
│   │   └── TS_Login
│   │
│   ├── TS Smoke
│   │   └── TS_Smoke_CriticalFlow
│   │
│   ├── TS_E2E_Checkout
│   ├── TS_Regression
│   └── TS_Smoke
│
├── Data Files
│
├── Keywords
│   └── pages
│
└── README.md
```

---

# 🧪 Implemented Test Scenarios

## Login
- Login success
- Invalid password
- Locked user validation
- Logout

## Inventory
- Add product to cart
- Multiple item checkout
- Open cart

## Checkout
- Checkout success
- Empty form validation
- Complete checkout flow

---

# ⚙️ Framework Design Pattern

This project implements:
- Page Object Model (POM)
- Reusable custom keywords
- Centralized Object Repository
- Modular test cases
- Smoke & Regression suite grouping

Example:

```groovy
LoginPage.login('standard_user', 'secret_sauce')
InventoryPage.addProductToCart()
CartPage.checkoutProcess()
```

---

# ▶️ How To Run

## Prerequisites
- Install Katalon Studio
- Install Android SDK
- Enable USB Debugging
- Connect Android device
- Install Appium

Check connected device:

```bash
adb devices
```

---

# 📊 Reporting

Katalon automatically generates:
- HTML Reports
- Execution Logs
- Screenshots on Failure

Reports can be found in:

```text
Reports/
```

---

# 🎯 Purpose

This project was created for learning and portfolio purposes to strengthen skills in:
- Mobile Automation Testing
- Katalon Studio
- Appium
- Test Framework Design
- Automation Best Practices
- QA Automation Engineering

---

# 👨‍💻 Author

Dian Lesmana  
QA Automation Engineer Portfolio Project
