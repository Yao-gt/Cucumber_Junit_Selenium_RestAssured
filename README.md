# Cucumber_Junit_Selenium_RestAssured

A **hybrid test automation framework** that combines **BDD (Behavior-Driven Development)**, **UI automation (Selenium)**, and **API testing (RestAssured)** in a single integrated solution.

## 📋 Project Overview

This framework automates the complete CRUD lifecycle testing of a patient management system. It validates both:
- **REST API endpoints** (POST, GET, PUT, DELETE)
- **Web UI interactions** (Login, Registration, Logout)

### Key Features

✅ **Behavior-Driven Development** - Write tests in natural Gherkin language (Spanish)  
✅ **API Testing** - Comprehensive REST API validation with RestAssured  
✅ **UI Automation** - Browser automation with Selenium WebDriver  
✅ **Integrated Testing** - Test complete user journeys across API and UI layers  
✅ **Configuration Management** - Externalized properties for easy environment switching  
✅ **Automatic Logging** - Request/Response logging to `logging.txt`  
✅ **Data-Driven Testing** - Scenario Outlines with multiple test data sets  

---

## 🏗️ Architecture & Design Patterns

### Design Patterns Used

1. **Behavior-Driven Development (BDD)**
   - Gherkin feature files with human-readable scenarios
   - Step definitions mapped to Java implementation

2. **Page Object Model (POM) / Step Definition Pattern**
   - Separation of concerns between test logic and page interactions
   - Base classes for code reusability

3. **Inheritance Hierarchy**
   ```
   ParentStepDefinition (UI Base)
   └── StepDefinition (UI Implementation)
   
   ParentStepDefinition_Apis (API Base)
   └── StepDefinitionBeMicec_Apis (API Implementation)
   ```

4. **Singleton Pattern**
   - Single instance of RequestSpecification for API configuration

5. **Builder Pattern**
   - RequestSpecBuilder and ResponseSpecBuilder for fluent API configuration

6. **Enum Pattern**
   - UrlApis enum for centralized API endpoint mapping

---

## 🛠️ Technology Stack

| Tool | Version | Purpose |
|------|---------|---------|
| **Java** | 8+ | Programming Language |
| **Selenium WebDriver** | 4.1.3 | Browser Automation |
| **Cucumber** | 7.34.3 | BDD Framework & Test Runner |
| **JUnit** | 4.x | Test Assertions |
| **RestAssured** | 6.0.0 | REST API Testing |
| **Jackson** | 2.21.1 | JSON Processing |
| **Maven** | Latest | Build & Dependency Management |

---

## 📁 Project Structure

```
cucumber-junit-selenium-restassured/
│
├── src/
│   ├── main/
│   │   └── resources/
│   │       ├── config.properties          # Configuration (URLs, paths)
│   │       └── chromedriver.exe           # Chrome WebDriver
│   │
│   └── test/
│       └── java/
│           ├── common/
│           │   ├── SeleniumUtils.java     # Selenium helper methods
│           │   └── Utilities.java         # RestAssured helper methods
│           │
│           ├── stepDefinitions/
│           │   ├── ParentStepDefinition.java
│           │   ├── StepDefinition.java
│           │   ├── ParentStepDefinition_Apis.java
│           │   └── StepDefinitionBeMicec_Apis.java
│           │
│           ├── cucumber/                  # Test runners
│           │
│           └── features/
│               └── be_micec/
│                   └── pacienteValidations.feature
│
├── pom.xml                                # Maven configuration
├── logging.txt                            # Auto-generated request/response logs
└── README.md                              # This file

```

---

## 🔧 Core Components

### 1. **SeleniumUtils.java** - UI Automation Utilities

Provides helper methods for common Selenium operations:

```java
click(String xpath)              // Click on element with explicit wait
setText(String xpath, String)    // Enter text into input field
mouseOver(String xpath)          // Hover over element
getElements(String xpath)        // Get multiple elements
assertXpath(String xpath, type)  // Assert element visibility
```

**Features:**
- Built-in WebDriverWait with 10-second timeout
- XPath-based element location
- Implicit wait handling with ExpectedConditions

### 2. **Utilities.java** - API Testing Utilities

Handles REST API interactions and configuration:

```java
requestSpecification()            // Build base request config
getGlobalValue(String key)        // Load properties from config.properties
getJsonPath(Response, String)     // Extract JSON values from response
replaceText(String, String)       // Dynamic text replacement
```

**Features:**
- Centralized request configuration (BaseURI, ContentType, Logging)
- Automatic request/response logging to file
- JSON response parsing with JsonPath

### 3. **StepDefinitionBeMicec_Apis.java** - API Test Steps

Implements Cucumber steps for API testing:

```java
@Given("RegistrarPaciente Payload...")
registrar_paciente()              // Build registration payload

@When("user calls {string} with {string} http request")
user_calls_with_http_request()    // Execute POST/GET/PUT/DELETE

@Then("the API call got success...")
the_API_call_got_success()        // Validate HTTP status code

@Then("{string} in response body is {string}")
in_response_body_is()             // Assert JSON response values
```

---

## 📋 Configuration

### **config.properties** - Environment Configuration

```properties
# Base URL for API requests
baseUrl=http://161.97.65.64:8080

# Web application URL
applicationUrl=http://161.97.65.64:8080/fe_micec/#/index

# ChromeDriver path
chromePath=src/main/resources/chromedriver.exe

# Example URL for reference
baseUrlExample=https://rahulshettyacademy.com
```

**How to use:**
```java
String baseUrl = util.getGlobalValue("baseUrl");
```

---

## 🧪 Test Scenarios

### **pacienteValidations.feature** - Complete CRUD Workflow

The main feature file implements a complete lifecycle test:

```gherkin
Feature: Validate Patient User Creation

Scenario Outline: Verify user creation via API and UI
    Given I am on HomePage
    Given RegistrarPaciente Payload with "<nombre>", "<apeMaterno>", "<apePaterno>", "<email>", "<password>", "<telefonoMovil>"
    When user calls "registrarPacienteUsuario" with "POST" http request
    Then the API call got success with status code 200
    And "estado" in response body is "1"
    And "mensaje" in response body is "Se registro correctamente."
    Then verify id_usuario created maps to "<nombre>" using "obtenerPacientePorIdUsuario"
    Then I sign in with email "<email>" and password "<password>"
    And I log out from HomePage
    Then ActualizarPaciente after being created via api with new email "newEmailTestki@gmail.com"
    When user calls "actualizarPacienteUsuario" with "PUT" http request
    Then I sign in with email "newEmailTestki@gmail.com" and password "<password>"
    And I log out from HomePage
    Then EliminarPaciente after being created via api
    When user calls "eliminarPacienteUsuario" with "DELETE" http request
    Then the API call got success with status code 200
    And I close the window
    
    Examples:
      | nombre | apeMaterno | apePaterno | email            | password  | telefonoMovil |
      | Juan   | Torres     | Sanchez    | abhjbc@gmail.com | Axzbs12s  | 987654321     |
```

### **Test Flow**

1. **Create** - POST request to register new patient
2. **Retrieve** - GET request to verify patient data
3. **Authenticate** - Login via UI with created credentials
4. **Update** - PUT request to modify patient data
5. **Verify Update** - Login again with new credentials
6. **Delete** - DELETE request to remove patient
7. **Cleanup** - Close browser

---

## 🚀 Getting Started

### Prerequisites

- Java 8 or higher
- Maven 3.6+
- Chrome browser installed
- Git

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/Yao-gt/Cucumber_Junit_Selenium_RestAssured.git
   cd Cucumber_Junit_Selenium_RestAssured
   ```

2. **Update configuration**
   Edit `src/main/resources/config.properties` with your environment details:
   ```properties
   baseUrl=YOUR_API_URL
   applicationUrl=YOUR_APP_URL
   chromePath=/path/to/chromedriver
   ```

3. **Run tests with Maven**
   ```bash
   mvn clean test
   ```

4. **Run specific feature**
   ```bash
   mvn test -Dfeature="src/test/java/features/be_micec/pacienteValidations.feature"
   ```

---

## 📊 Execution Flow

```
Test Execution
│
├─ Load config.properties
├─ Initialize Selenium WebDriver
├─ Initialize RestAssured RequestSpec
│
├─ For Each Scenario:
│   ├─ Step 1: Open application
│   ├─ Step 2: Build API payload
│   ├─ Step 3: Execute POST request
│   ├─ Step 4: Validate response (status, JSON fields)
│   ├─ Step 5: Execute GET request
│   ├─ Step 6: Verify response data
│   ├─ Step 7: UI login with created credentials
│   ├─ Step 8: Execute PUT request
│   ├─ Step 9: UI login with updated credentials
│   ├─ Step 10: Execute DELETE request
│   └─ Step 11: Close browser
│
└─ Generate Logs (logging.txt)
   ├─ All API requests
   ├─ All API responses
   └─ Timestamps
```

---

## 📝 Test Reports & Logs

### **logging.txt** - Automatic Request/Response Log

After each test execution, `logging.txt` contains:

```
Request:
POST /api/registrarPacienteUsuario HTTP/1.1
Content-Type: application/json
{
  "nombre": "Juan",
  "apeMaterno": "Torres",
  ...
}

Response:
HTTP/1.1 200 OK
Content-Type: application/json
{
  "estado": 1,
  "mensaje": "Se registro correctamente.",
  "token": {
    "idUsuario": "12345"
  }
}
```

---

## 🎯 Best Practices Implemented

✅ **DRY Principle** - Reusable utilities and base classes  
✅ **Separation of Concerns** - Page objects, step definitions, utilities  
✅ **Readable Tests** - Gherkin syntax for non-technical stakeholders  
✅ **Maintainable Code** - Clear naming conventions and documentation  
✅ **Explicit Waits** - Proper wait strategies instead of hard sleeps  
✅ **Configuration Management** - Externalized properties  
✅ **Comprehensive Logging** - Auto-generated request/response logs  
✅ **Data-Driven Testing** - Scenario Outlines with examples  

---

## 🔍 Key Methods Reference

### **SeleniumUtils**

| Method | Parameters | Description |
|--------|-----------|-------------|
| `click()` | xpath | Click element with wait |
| `setText()` | xpath, text | Enter text in field |
| `mouseOver()` | xpath | Hover over element |
| `getElements()` | xpath | Get list of elements |
| `assertXpath()` | xpath, type | Assert element visible |

### **Utilities**

| Method | Parameters | Description |
|--------|-----------|-------------|
| `requestSpecification()` | - | Get/create base request spec |
| `getGlobalValue()` | key | Load from config.properties |
| `getJsonPath()` | response, key | Extract JSON value |
| `replaceText()` | xpath, replacement | Replace placeholder text |

### **StepDefinitionBeMicec_Apis**

| Method | Gherkin | Description |
|--------|---------|-------------|
| `registrar_paciente()` | @Given | Build registration payload |
| `user_calls_with_http_request()` | @When | Execute HTTP method |
| `the_API_call_got_success()` | @Then | Validate status code |
| `in_response_body_is()` | @Then | Assert JSON fields |
| `verify_Id_usuario_created()` | @Then | Verify data persisted |

---

## 🐛 Troubleshooting

### Issue: "ChromeDriver not found"
**Solution:** Update `config.properties` with correct chromedriver path
```properties
chromePath=/usr/local/bin/chromedriver
```

### Issue: "Connection refused to API"
**Solution:** Verify `baseUrl` is accessible
```bash
curl http://161.97.65.64:8080
```

### Issue: "Tests timeout"
**Solution:** Increase WebDriverWait timeout in SeleniumUtils
```java
wait = new WebDriverWait(driver, Duration.ofSeconds(20, 1)); // Increase from 10
```

---

## 📚 Additional Resources

- [Cucumber Documentation](https://cucumber.io/docs/cucumber/)
- [Selenium WebDriver](https://www.selenium.dev/documentation/webdriver/)
- [RestAssured Guide](https://rest-assured.io/)
- [Maven Documentation](https://maven.apache.org/guides/)

---