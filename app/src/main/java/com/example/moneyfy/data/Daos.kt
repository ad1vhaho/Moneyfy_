package com.example.moneyfy.data

import androidx.room.*

@Dao
interface UserDao {
    @Insert suspend fun insert(user: User): Long
    @Query("SELECT * FROM users WHERE username=:username LIMIT 1") suspend fun findByUsername(username: String): User?
    @Query("SELECT * FROM users WHERE username=:username AND password=:password LIMIT 1") suspend fun login(username: String, password: String): User?
}

@Dao
interface CategoryDao {
    @Insert suspend fun insert(category: Category)
    @Query("SELECT * FROM categories WHERE userId=:userId ORDER BY name") suspend fun getAll(userId: Int): List<Category>
    @Query("SELECT COUNT(*) FROM categories WHERE userId=:userId") suspend fun count(userId: Int): Int
}

@Dao
interface ExpenseDao {
    @Insert suspend fun insert(expense: Expense)
    @Query("SELECT * FROM expenses WHERE userId=:userId ORDER BY date DESC") suspend fun getAll(userId: Int): List<Expense>
    @Query("SELECT * FROM expenses WHERE userId=:userId AND date BETWEEN :s AND :e ORDER BY date DESC") suspend fun byDate(userId: Int, s: String, e: String): List<Expense>
    @Query("SELECT SUM(amount) FROM expenses WHERE userId=:userId") suspend fun total(userId: Int): Double?
    @Query("SELECT SUM(amount) FROM expenses WHERE userId=:userId AND categoryId=:id") suspend fun totalByCat(userId: Int, id: Int): Double?
}

@Dao
interface BudgetDao {
    @Insert suspend fun insert(goal: BudgetGoal)
    @Query("SELECT * FROM budget_goals WHERE userId=:userId ORDER BY id DESC LIMIT 1") suspend fun latest(userId: Int): BudgetGoal?
}
