package dev.workshop.expense

fun main() {
    println("=== Step 4: ExpenseService ===")
    println()

    val service = ExpenseService()
    service.add("Lunch", 150)
    service.add("Coffee", 50)
    service.add("Taxi", 320)

    println("All: ${service.getAll()}")
    println("Total: ${service.total()} CZK")

    // TODO: Test getAbove(100) — should return Lunch and Taxi
    // TODO: Test count() — should return 3
    // TODO: Call deleteAll() and verify count() == 0
}
