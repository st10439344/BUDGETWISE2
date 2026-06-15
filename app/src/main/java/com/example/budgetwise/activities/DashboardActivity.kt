package com.example.budgetwise.activities

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.budgetwise.R
import com.example.budgetwise.adapter.TransactionAdapter
import com.example.budgetwise.data.Transaction
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.data.*
import java.util.Calendar

class DashboardActivity : AppCompatActivity() {

    // ---------------- UI COMPONENTS ----------------
    private lateinit var tvWelcome: TextView
    private lateinit var tvBudget: TextView
    private lateinit var tvSpent: TextView
    private lateinit var tvRemaining: TextView
    private lateinit var tvBadge: TextView
    private lateinit var barChart: BarChart
    private lateinit var recyclerTransactions: RecyclerView

    // ---------------- FINANCIAL DATA ----------------
    private var budget = 0.0
    private var spent = 0.0

    // ---------------- TRANSACTION LIST ----------------
    private val transactionList = mutableListOf<Transaction>()
    private lateinit var adapter: TransactionAdapter

    // ---------------- GAMIFICATION ----------------
    private var incomeCount = 0
    private var expenseCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Link activity to layout
        setContentView(R.layout.activity_dashboard)

        // Bind UI elements
        tvWelcome = findViewById(R.id.tvWelcome)
        tvBudget = findViewById(R.id.tvBudget)
        tvSpent = findViewById(R.id.tvSpent)
        tvRemaining = findViewById(R.id.tvRemaining)
        tvBadge = findViewById(R.id.tvBadge)
        barChart = findViewById(R.id.barChart)
        recyclerTransactions = findViewById(R.id.recyclerTransactions)

        // Get username from login screen
        val username = intent.getStringExtra("username") ?: "User"
        tvWelcome.text = "Welcome, $username"

        // Setup RecyclerView
        adapter = TransactionAdapter(transactionList)
        recyclerTransactions.layoutManager = LinearLayoutManager(this)
        recyclerTransactions.adapter = adapter

        // Initial UI + Graph + Gamification
        updateUI()
        updateCategoryChart()
        updateGamification()
    }

    // ---------------- MONTHLY FILTER ----------------
    // Filters transactions for current month only (POE requirement)
    private fun getCurrentMonthTransactions(): List<Transaction> {

        val currentMonth = Calendar.getInstance().get(Calendar.MONTH)

        return transactionList.filter {

            val cal = Calendar.getInstance()
            cal.time = it.date

            cal.get(Calendar.MONTH) == currentMonth
        }
    }

    // ---------------- INCOME ----------------
    private fun addIncome(amount: Double) {
        budget += amount
        incomeCount++

        // FIXED: required category field included
        transactionList.add(Transaction("Income", amount, "INCOME"))
        adapter.notifyDataSetChanged()

        Toast.makeText(this, "Income added", Toast.LENGTH_SHORT).show()

        updateUI()
        updateCategoryChart()
        updateGamification()
    }

    // ---------------- EXPENSE ----------------
    private fun addExpense(amount: Double) {
        spent += amount
        expenseCount++

        // FIXED: required category field included
        transactionList.add(Transaction("Expense", amount, "GENERAL"))
        adapter.notifyDataSetChanged()

        Toast.makeText(this, "Expense added", Toast.LENGTH_SHORT).show()

        updateUI()
        updateCategoryChart()
        updateGamification()
    }

    // ---------------- UI UPDATE ----------------
    private fun updateUI() {
        val remaining = budget - spent

        tvBudget.text = "Budget: R %.2f".format(budget)
        tvSpent.text = "Spent: R %.2f".format(spent)
        tvRemaining.text = "Remaining: R %.2f".format(remaining)
    }

    // ---------------- GAMIFICATION SYSTEM ----------------
    private fun updateGamification() {

        val remaining = budget - spent

        when {
            remaining > budget * 0.5 -> {
                tvBadge.text = "🏆 Saver Badge Unlocked!"
            }
            remaining > 0 -> {
                tvBadge.text = "👍 Good Budget Control"
            }
            else -> {
                tvBadge.text = "⚠️ Overspending Warning!"
            }
        }
    }

    // ---------------- CATEGORY GRAPH (FINAL POE REQUIREMENT) ----------------
    private fun updateCategoryChart() {

        // Only use current month data (POE requirement)
        val monthlyTransactions = getCurrentMonthTransactions()

        // Group transactions by category
        val categoryMap = monthlyTransactions.groupBy { it.category }

        val entries = ArrayList<BarEntry>()
        val labels = ArrayList<String>()

        var index = 0f

        // Convert category totals into graph entries
        for ((category, transactions) in categoryMap) {

            val total = transactions.sumOf { it.amount }.toFloat()

            entries.add(BarEntry(index, total))
            labels.add(category)

            index++
        }

        val dataSet = BarDataSet(entries, "Spending by Category")
        val barData = BarData(dataSet)

        barChart.data = barData

        barChart.xAxis.valueFormatter =
            com.github.mikephil.charting.formatter.IndexAxisValueFormatter(labels)

        barChart.xAxis.position =
            com.github.mikephil.charting.components.XAxis.XAxisPosition.BOTTOM

        barChart.description.isEnabled = false
        barChart.animateY(1000)
        barChart.invalidate()
    }

    // ---------------- BUTTON HANDLERS ----------------
    fun onAddIncomeClick(view: android.view.View) {
        showInputDialog("Income") { amount -> addIncome(amount) }
    }

    fun onAddExpenseClick(view: android.view.View) {
        showInputDialog("Expense") { amount -> addExpense(amount) }
    }

    // ---------------- INPUT DIALOG ----------------
    private fun showInputDialog(type: String, onSubmit: (Double) -> Unit) {

        val input = EditText(this)
        input.hint = "Enter $type amount"

        AlertDialog.Builder(this)
            .setTitle("Add $type")
            .setView(input)
            .setPositiveButton("Add") { _, _ ->

                val value = input.text.toString().toDoubleOrNull()

                if (value != null && value > 0) {
                    onSubmit(value)
                } else {
                    Toast.makeText(this, "Invalid amount", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}