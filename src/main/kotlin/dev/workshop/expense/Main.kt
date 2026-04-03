package dev.workshop.expense

fun main() {
    println("=== Step 1: Variables and Functions — SOLUTION ===")
    println()

    // val = immutable (like a constant) — use as default
    val description = "Lunch"
    val amount = 150
    val paid = true

    // String template — $ inserts variable value into text
    println("Description: $description")
    println("Amount: $amount CZK")
    println("Paid: $paid")
    println()

    // fun = function, : String = return type
    fun greet(name: String): String {
        return "Hello $name, welcome to the workshop!"
    }
    println(greet("Jan"))
    println()

    // Short form with = instead of { return ... }
    fun withVat(amount: Int): Int = (amount * 1.21).toInt()
    println("100 CZK with VAT: ${withVat(100)} CZK")       // 121
    println("$amount CZK with VAT: ${withVat(amount)} CZK") // 181

    // Bonus: formatExpense
    fun formatExpense(desc: String, amt: Int): String = "$desc: $amt CZK"
    println(formatExpense("Lunch", 150))
}
