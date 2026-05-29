# Rewards Program

## Overview

This is a Spring Boot REST API application that calculates reward points for customers based on their monthly transactions.

The application supports:

* Multiple customers
* Multiple transactions
* Dynamic monthly reward calculation
* Unit testing
* Integration testing
* Exception handling

---

# Reward Calculation Logic

The reward points are calculated using the following rules:

* 2 points for every dollar spent over $100
* 1 point for every dollar spent between $50 and $100

## Example

For a transaction amount of $120:

* Amount over $100 = 20 × 2 = 40 points
* Amount between $50 and $100 = 50 × 1 = 50 points

Total Reward Points = 90

---

# Technologies Used

* Java 17
* Spring Boot
* Maven
* JUnit 5
* MockMvc
* REST API

---

# Project Structure

```text
src/main/java/com/example/rewards
│
├── controller
├── service
├── repository
├── model
├── exception
└── RewardsApplication.java
```

---

# API Endpoint

## Get Reward Points

```http
GET /api/rewards
```

### Full URL

```text
http://localhost:8080/api/rewards
```

---

# Sample API Response

```json
[
  {
    "customerId": 101,
    "customerName": "Rahul",
    "monthlyRewards": {
      "APRIL": 90,
      "MARCH": 25
    },
    "totalRewards": 115
  },
  {
    "customerId": 102,
    "customerName": "Amit",
    "monthlyRewards": {
      "APRIL": 110
    },
    "totalRewards": 110
  }
]
```

---

# How to Run the Project

## Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

## Open Project

Import the project into:

* Spring Tool Suite (STS)
* IntelliJ IDEA

---

# Run Application

Run the main class:

```text
RewardsApplication.java
```

OR use:

```bash
mvn spring-boot:run
```

---

# Run Test Cases

```bash
mvn test
```

---

# Features Implemented

* REST API development
* Reward calculation service
* Dynamic month-wise rewards
* Multiple customer handling
* Exception handling
* Unit testing
* Integration testing

---

# Author

Minati Sahoo
