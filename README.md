# Step 4 — Service Class (solution)

## What we learned
- `class ExpenseService` — all logic in one place
- `private` = hidden implementation details (database, nextId)
- Public methods = the class API (add, getAll, delete, total, ...)
- Single Responsibility Principle — each class does one thing

## Architecture
```
fun main()
    │
    ▼
ExpenseService          ← logic here
+ add / getAll / delete
- database (hidden)
    │
    ▼
HashMap<Int, Expense>
```

## What's next?
This is the final step of the pure Kotlin version.
Want HTTP API? Check out: https://github.com/UnityInFlow/expense-tracker-spring
