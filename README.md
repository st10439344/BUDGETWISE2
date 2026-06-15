# 💰 BUDGETWISE2 – Personal Budget Tracking Application

## 📌 Project Overview
BUDGETWISE2 is a mobile Android application designed to help users manage their personal finances by tracking income, expenses, and remaining budget. The application provides real-time financial insights, visual data representation, and gamification elements to encourage better spending habits.

This project was developed as part of a final-year software development POE (Portfolio of Evidence).

---

## 🎯 Problem Statement
Many individuals struggle to manage their finances effectively due to lack of tracking tools and visual feedback. BUDGETWISE2 solves this by providing a simple, mobile-based budgeting system that helps users monitor spending behaviour and financial progress.

---

## ⚙️ Features

### 💵 Financial Tracking
- Add income and expense transactions
- Real-time budget calculation
- Remaining balance tracking

### 📊 Data Visualization
- Monthly filtering of transactions
- Category-based spending analysis
- Graphical representation using MPAndroidChart (Bar Chart)

### 🧠 Gamification System
- Badge system based on user financial behaviour:
  - 🏆 Saver Badge
  - 👍 Good Budget Control
  - ⚠️ Overspending Warning
- Encourages better financial discipline

### 📂 Transaction History
- RecyclerView implementation
- Displays all income and expense entries
- Stores transaction type, amount, category, and date

### 📅 Monthly Filtering
- Filters transactions based on the current month
- Improves financial analysis accuracy

---

## 🧰 Technologies Used
- Kotlin (Android Development)
- Android Studio
- MPAndroidChart (Graphing Library)
- RecyclerView
- AlertDialog
- Git & GitHub (Version Control)

---

## 🏗️ Architecture & Design
The application follows a simple MVC-style structure:

- **Activities** → Handle user interaction (DashboardActivity)
- **Data Models** → Transaction data class
- **Adapters** → RecyclerView data binding
- **UI Layer** → XML layouts for screens

---

## 📱 Application Screens (Description)

### 🏠 Dashboard Screen
Displays:
- Welcome message
- Total budget
- Total spent
- Remaining balance
- Transaction graph
- Transaction history list

### 📊 Graph View
Shows:
- Budget vs Expenses comparison
- Category-based spending breakdown
- Monthly filtered financial data

### 📜 Transaction History
Displays all user transactions with:
- Type (Income / Expense)
- Amount
- Category
- Date

---

## 🧪 Testing
Basic functional testing was performed by:
- Adding income transactions
- Adding expense transactions
- Validating budget calculations
- Checking graph updates
- Verifying monthly filtering logic

---

## 🔄 Version Control (GitHub)
- Project initialized using Git
- Regular commits made during development
- Final project pushed to GitHub repository:
  https://github.com/st10439344/BUDGETWISE2

---

## 🚀 Future Improvements
- Add user login authentication
- Cloud database integration (Firebase)
- Export financial reports (PDF)
- Dark mode UI support
- Advanced budgeting goals per category

---

## 👩‍💻 Developer
Final Year Software Development Student  
Project: BudgetWise2 POE Submission
