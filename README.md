# SauceDemo Selenium TestNG Framework

A Selenium + Java + TestNG automation framework for SauceDemo.com with Page Object Model and CI-ready structure.

## 🔧 Stack
- Java 17+
- Selenium 4
- TestNG
- WebDriverManager
- Page Object Model

## ✅ Features
- Login tests (positive & negative)
- Reusable WebDriver setup with WebDriverManager
- Data-driven testing with TestNG DataProvider
- ConfigReader to handle properties and environment variables securely

## ▶️ How to Run
```bash
mvn clean test
```

## 🔐 Set Environment Variables (optional)
```bash
export USERNAME=your_username
export PASSWORD=your_password
```

## 📂 Test Cases Covered
- Valid login
- Invalid login
- Locked out user

## 📌 To-Do
- Add to Cart tests
- Checkout workflow
- CI with GitHub Actions
- Allure reporting
