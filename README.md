# Smart Banking Assistant Application

## Overview
Smart Banking Assistant is a banking web application that allows customers to manage their accounts digitally. Users can register, log in securely, transfer money, check balances, view transaction history, edit profiles, and receive AI-powered financial suggestions.

The project is designed to provide a modern banking experience with intelligent recommendations for better money management.

---

## Features

### User Management
- Customer Registration
- Secure Login with Username and Password
- Logout Functionality
- Edit Profile

### Banking Operations
- Money Transfer
- Balance Checking
- Transaction History

### AI Suggestions
- Best card usage recommendation for money transfer
- Loan eligibility estimation
- Manageable EMI suggestions based on income and expenses
- Smart savings recommendations

---

## Project Flow

1. Customer creates account
2. Login credentials are created
3. User logs in
4. Dashboard opens
5. User can perform:
   - Money Transfer
   - Check Balance
   - View Transaction History
   - Edit Profile
6. AI Suggestions section provides:
   - Card recommendations
   - Loan advice
   - EMI planning
7. User logs out

---

## Technologies Used

### Backend
- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate

### Frontend
- JSP
- HTML
- CSS
- Bootstrap

### Database
- MySQL

### AI Integration
- External AI API (Groq / OpenAI / Gemini)

---

## Database Entities

### Customer
- customerId
- fullName
- email
- phone
- address
- username
- password
- accountNumber
- balance

### TransactionRecord
- transactionId
- fromCustomerId
- toCustomerId
- amount
- transactionType
- paymentMode
- description
- transactionDate



---

## Modules

### Authentication Module
Handles registration, login, and logout.

### Customer Module
Handles profile management.

### Transaction Module
Handles money transfer and history.

### AI Recommendation Module
Analyzes financial data and gives suggestions.

---

## Future Enhancements

- UPI Integration
- Credit Score Analysis
- Fraud Detection using AI
- Investment Suggestions
- Mobile App Version
- OTP Verification
- Email Notifications

---

