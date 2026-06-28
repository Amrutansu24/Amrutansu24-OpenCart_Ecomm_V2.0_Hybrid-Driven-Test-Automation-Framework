# 🛒 OpenCart E-Commerce V2.0 Hybrid Driven Test Automation Framework

<p align="center">

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge\&logo=openjdk)
![Selenium](https://img.shields.io/badge/Selenium-4.x-brightgreen?style=for-the-badge\&logo=selenium)
![TestNG](https://img.shields.io/badge/TestNG-Testing-red?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-blue?style=for-the-badge\&logo=apachemaven)
![Jenkins](https://img.shields.io/badge/Jenkins-CI-red?style=for-the-badge\&logo=jenkins)
![Docker](https://img.shields.io/badge/Docker-Container-blue?style=for-the-badge\&logo=docker)
![GitHub](https://img.shields.io/badge/GitHub-Version_Control-black?style=for-the-badge\&logo=github)

</p>

<p align="center">

### 🚀 Enterprise Hybrid Driven Selenium Automation Framework

A scalable, maintainable and reusable Test Automation Framework built using **Java**, **Selenium WebDriver**, **TestNG**, **Maven**, **Page Object Model (POM)**, **Docker**, **Selenium Grid**, and **Jenkins CI/CD**.

</p>

---

# 📌 Project Overview

This project automates the functional testing of the **OpenCart E-Commerce** application using an industry-standard Hybrid Driven Automation Framework.

The framework has been designed following software engineering best practices to ensure:

* High Reusability
* Low Maintenance
* Scalability
* Cross Browser Support
* Parallel Execution
* Easy CI/CD Integration

---

# ✨ Framework Highlights

✅ Hybrid Driven Framework

✅ Page Object Model (POM)

✅ Data Driven Testing (Excel)

✅ Cross Browser Testing

✅ Parallel Execution

✅ Docker Integration

✅ Selenium Grid

✅ Jenkins Integration

✅ Extent HTML Reports

✅ Screenshot Capture on Failure

✅ Log4j2 Logging

✅ Maven Build Management

---

# 🛠 Tech Stack

| Category         | Technology           |
| ---------------- | -------------------- |
| Language         | Java 17              |
| Automation       | Selenium WebDriver 4 |
| Test Framework   | TestNG               |
| Design Pattern   | Page Object Model    |
| Build Tool       | Maven                |
| Data Driven      | Apache POI           |
| Reporting        | Extent Reports       |
| Logging          | Log4j2               |
| Version Control  | Git                  |
| Repository       | GitHub               |
| CI/CD            | Jenkins              |
| Containerization | Docker               |
| Grid Execution   | Selenium Grid        |

---

# 🏗 Framework Architecture

```text
                                  TestNG XML
                   (master.xml / crossBrowserAndParallelTesting.xml)
                                       │
                                       ▼
                              BaseClass.java
                                       │
         ┌─────────────────────────────┼─────────────────────────────┐
         ▼                             ▼                             ▼
   Test Cases                  Page Objects                  Utilities
(TC001,TC002,TC003)       LoginPage,HomePage...      ExcelUtility,DataProviders
         │                             │                             │
         └─────────────── Selenium WebDriver ─────────────────────────┘
                                       │
                                       ▼
                              OpenCart Application
```

---

# 🔄 Execution Flow

```text
Start
   │
   ▼
Execute TestNG XML
(master.xml / crossBrowserAndParallelTesting.xml)
   │
   ▼
Load Configuration
(config.properties)
   │
   ▼
Initialize BaseClass
   │
   ▼
Launch Browser
(WebDriver)
   │
   ▼
Execute Test Cases
(TC001 / TC002 / TC003)
   │
   ▼
Interact with Page Objects
   │
   ▼
Read Excel Data (if required)
   │
   ▼
Capture Screenshots on Failure
   │
   ▼
Generate Logs
(Log4j2)
   │
   ▼
Generate Extent Report
   │
   ▼
Close Browser
```

---

# 📂 Framework Folder Structure

```text
OpenCart_Ecom_V2.0
│
├── src
│   └── test
│       ├── java
│       │   ├── pageObjects
│       │   ├── testBase
│       │   ├── testCases
│       │   └── utilities
│       │
│       └── resources
│           ├── config.properties
│           └── log4j2.xml
│
├── testData
├── reports
├── screenshots
├── logs
├── target
├── test-output
│
├── master.xml
├── crossBrowserAndParallelTesting.xml
├── docker-compose.yaml
├── pom.xml
└── README.md
```

---

# 📖 Design Pattern

The framework follows the **Page Object Model (POM)**.

Benefits:

* Better Code Reusability
* Easy Maintenance
* Separation of Test Logic
* Less Code Duplication
* Improved Readability

---

# 📊 Reporting

After execution the framework automatically generates

* Extent HTML Report

* Screenshots on Failure

* Execution Logs

Reports are available inside

```text
reports/
```

Screenshots are stored inside

```text
screenshots/
```

---

# 🐳 Docker & Selenium Grid

Framework supports execution using Selenium Grid inside Docker Containers.

Benefits

* Faster Execution

* Parallel Testing

* Cross Browser Execution

* Lightweight Environment

---

# 🤖 Jenkins Integration

Framework supports Jenkins Continuous Integration.

Typical Pipeline

```text
GitHub
   │
   ▼
Jenkins
   │
   ▼
Maven Build
   │
   ▼
Execute TestNG Suite
   │
   ▼
Generate Reports
   │
   ▼
Archive Reports
```

---

# ▶ How to Execute

Clone Repository

```bash
git clone https://github.com/<YOUR_USERNAME>/OpenCart_Ecomm_V2.0_Hybrid-Driven-Test-Automation-Framework.git
```

Import as

```
Existing Maven Project
```

Update Maven

```bash
mvn clean install
```

Run TestNG

```
master.xml
```

or

```
crossBrowserAndParallelTesting.xml
```

---

# 📈 Features Covered

* Login
* Registration
* Product Search
* Add to Cart
* Checkout Validation
* Logout

---

# 📸 Sample Reports

```
reports/
 ├── ExtentReport.html
 ├── Screenshots
 └── Logs
```

---

# 🔮 Future Enhancements

* GitHub Actions

* Allure Reports

* REST Assured Integration

* Database Testing

* Performance Testing

---

# 👨‍💻 Author

**Amrutansu Panda**

QA Automation Engineer

GitHub:

https://github.com/Amrutansu24

---

# ⭐ If you found this project useful

Please consider giving it a ⭐ on GitHub.
