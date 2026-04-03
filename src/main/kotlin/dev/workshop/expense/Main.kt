package dev.workshop.expense

fun main() {
    println("=== Step 4: ExpenseService — SOLUTION ===")
    println()

    val service = ExpenseService()
    service.add("Lunch", 150)
    service.add("Coffee", 50)
    service.add("Taxi", 320)

    println("All: ${service.getAll()}")
    println("Total: ${service.total()} CZK")
    println("Count: ${service.count()}")
    println()

    // getAbove — only expenses over 100 CZK
    val expensive = service.getAbove(100)
    println("Above 100 CZK: $expensive")   // Lunch + Taxi

    // findById
    val found = service.findById(2)
    println("ID 2: ${found?.description}") // Coffee

    // delete single
    service.delete(2)
    println("After deleting ID 2: count = ${service.count()}")  // 2

    // deleteAll
    service.deleteAll()
    println("After deleteAll: count = ${service.count()}")  // 0
}
