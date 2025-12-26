# Selenium Automation Framework – EDM

This repository contains a Selenium-based automation testing framework built using **Java**, **TestNG**, and **Maven**.  
The framework is designed with **Page Object Model (POM)** principles to ensure maintainability, reusability, and scalability.

---

## 📌 Tech Stack

- **Java**
- **Selenium WebDriver**
- **TestNG**
- **Maven**
- **Git & GitHub**
- **Log4j2** (logging)
- **JSON** (test data management)

---

## 📂 Project Structure
selenium-demo
├── pom.xml
├── src
│ ├── test
│ │ ├── java
│ │ │ ├── base
│ │ │ │ └── BaseTest.java
│ │ │ ├── pages
│ │ │ │ ├── BasePage.java
│ │ │ │ ├── LoginPage.java
│ │ │ │ ├── NGroupPage.java
│ │ │ │ ├── NMappingPage.java
│ │ │ │ ├── NSurveyPage.java
│ │ │ │ └── RptTabulationPage.java
│ │ │ ├── tests
│ │ │ │ ├── loginedm
│ │ │ │ ├── nwsgroup
│ │ │ │ ├── nwsmapping
│ │ │ │ ├── nwssurvey
│ │ │ │ └── reporttabulation
│ │ │ └── utils
│ │ │ └── JsonDataReader.java
│ │ └── resources
│ │ ├── log4j2.xml
│ │ ├── testng.xml
│ │ └── testData
│ │ ├── loginData.json
│ │ ├── groupData.json
│ │ ├── mappingData.json
│ │ └── surveyData.json


---

## 🧠 Framework Design

### ✔ Page Object Model (POM)
- Each page has its own class
- Locators and page actions are separated from test logic

### ✔ Base Classes
- `BaseTest` handles WebDriver setup & teardown
- `BasePage` contains reusable WebDriver utilities

### ✔ Data-Driven Testing
- Test data stored in **JSON files**
- `JsonDataReader` used to fetch dynamic test data

### ✔ Logging
- Logging implemented using **Log4j2**
- Clear execution flow and error tracking

---

## ▶️ How to Run Tests

### 1. Prerequisites
- Java installed
- Maven installed
- Chrome browser
- ChromeDriver compatible with browser version

### 2. Run via TestNG
- Open testng.xml
- Right click -> Run as TestNG Suite
  
### 3. Run via Maven
```bash
