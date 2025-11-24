# Restful Booker API Automation

A complete API automation framework for the RESTful Booker application using *Java, **TestNG, **RestAssured, **Maven, and **Allure Reports*.  
The project includes token creation, CRUD bookings testing, reusable POJOs, clean test packages, and detailed Allure reporting.

---

## 🚀 Tech Stack
- Java  
- RestAssured  
- TestNG  
- Maven  
- Allure Reports  
- JSON/Jackson  
- GitHub (Version Control)

---

## 📌 Features

### 🔐 Authentication
- Automated token generation  
- Token reused across all tests  

### 🧪 CRUD API Test Coverage
- Create Booking  
- Get Booking  
- Update Booking (PUT / PATCH)  
- Delete Booking  
- Negative test cases  
- Validation test cases  
- E2E flow (full scenario)

### 🛠 Utility & Infrastructure
- Reusable POJO models  
- Data provider for test inputs  
- JSON schema validation  
- Reusable methods & classes  
- Clean package separation  
- Allure properties configuration  

---

## 📂 Project Structure

src └── test ├── java │   ├── Data │   │   └── DataForTests.java │   │ │   ├── pojo │   │   ├── Bookingdates.java │   │   ├── PojoPost.java │   │   ├── PojoPatch.java │   │   └── PojoPut.java │   │ │   ├── RestfulbookerApis │   │   ├── E2E │   │   │   └── EndToEnd.java │   │   ├── InvalidTcs │   │   │   └── NegativeTCs.java │   │   ├── ValidTcs │   │       └── PositiveTCs.java │   │ └── resources ├── allure.properties └── schema.json

---

## ▶ How to Run Tests

### *Clean & Install*
```bash
mvn clean install

Run the Tests

mvn test


---

📊 Generate Allure Report

Step 1 — Run tests

mvn test

Step 2 — Serve Allure report

allure serve allure-results


---

📘 API Reference

Testing is performed on:
🔗 https://restful-booker.herokuapp.com/


---

🤝 Contributing

Contributions are welcome.


---

📄 License

Free to use and modify.


Just tell me *“Yes generate them”* and I’ll do it!
