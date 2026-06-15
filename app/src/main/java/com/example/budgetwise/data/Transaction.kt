package com.example.budgetwise.data

import java.util.Date

data class Transaction(
    val type: String,        // Income or Expense
    val amount: Double,      // money value
    val category: String,    // FOOD, TRANSPORT, etc.
    val date: Date = Date()  // used for monthly filtering
)