//// Part 1 : Created Required Functions
//
//// 1. Calculate average of grades
//fun calculateAverage(grades: List<Int>): Double {
//    if (grades.isEmpty()) return 0.0
//    var sum = 0
//    for (g in grades) {                 // loop to sum grades
//        sum += g
//    }
//    return sum.toDouble() / grades.size // convert to Double to avoid truncation
//}
//
//// 2. Determine letter grade from numeric grade (if-else)
//fun getLetterGrade(grade: Int): String {
//    return if (grade in 90..100) {
//        "A"
//    } else if (grade in 80..89) {
//        "B"
//    } else if (grade in 70..79) {
//        "C"
//    } else if (grade in 60..69) {
//        "D"
//    } else {
//        "F"
//    }
//}
//
//// 3. Check if a grade is passing (60 or above)
//fun isPassing(grade: Int): Boolean {
//    return grade >= 60
//}
//
//// 4. Count how many grades are above a threshold
//fun countGradesAbove(grades: List<Int>, threshold: Int): Int {
//    var count = 0
//    for (g in grades) {                 // loop to count
//        if (g > threshold) count++
//    }
//    return count
//}
//
//// Extra helper: find the most common letter grade
//fun mostCommonLetterGrade(grades: List<Int>): String {
//    val counts = mutableMapOf<String, Int>()
//    for (g in grades) {
//        val letter = getLetterGrade(g)
//        counts[letter] = counts.getOrDefault(letter, 0) + 1
//    }
//    return counts.maxByOrNull { it.value }?.key ?: "None"
//}
//
//// Part 2 & 3 : Main Program
//
//fun main() {
//    // Predefined list of grades (Collections demo)
//    val studentGrades = mutableListOf(85, 92, 78, 65, 88, 95, 72, 45, 90, 83)
//
//    // Demonstrate adding a grade to a mutable list
//    studentGrades.add(79)  // now 11 students
//
//    println("=== Student Grade Report ===\n")
//
//    println("Individual Grades :")
//    // Loop to display each grade with its letter grade and pass/fail status
//    for (g in studentGrades) {
//        val letter = getLetterGrade(g)
//        val status = if (isPassing(g)) "Passing" else "Failing"   // if-else usage
//        println("Grade : $g ( $letter ) - $status")
//    }
//
//    println("\n=== Class Statistics ===")
//    println("Total Students : ${studentGrades.size}")
//    val avg = calculateAverage(studentGrades)
//    println("Class Average : %.1f".format(avg))
//
//    // Loop to find highest and lowest grades
//    var highest = Int.MIN_VALUE
//    var lowest = Int.MAX_VALUE
//    for (g in studentGrades) {
//        if (g > highest) highest = g
//        if (g < lowest) lowest = g
//    }
//    println("Highest Grade : $highest")
//    println("Lowest Grade : $lowest")
//
//    // Count passing and failing students
//    var passingCount = 0
//    var failingCount = 0
//    for (g in studentGrades) {
//        if (isPassing(g)) passingCount++ else failingCount++
//    }
//    println("\nPassing Students : $passingCount")
//    println("Failing Students : $failingCount")
//
//    // Count students with A grades and grades above 80
//    val aCount = studentGrades.count { getLetterGrade(it) == "A" }
//    println("Students with A grades : $aCount")
//    println("Students with grades above 80 : ${countGradesAbove(studentGrades, 80)}")
//
//    // Filtering example: list of failing grades
//    val failingGrades = studentGrades.filter { !isPassing(it) }
//    println("Failing Grades : $failingGrades")
//
//    // Extra helper usage
//    println("Most Common Letter Grade : ${mostCommonLetterGrade(studentGrades)}")
//
//    // If-else to display class performance
//    println("\n=== Class Performance ===")
//    if (avg >= 85 && passingCount == studentGrades.size) {
//        println("Excellent! Everyone is passing.")
//    } else if (avg >= 75) {
//        println("Great job! Most students are passing.")
//    } else if (avg >= 60) {
//        println("Average performance. Improvement needed.")
//    } else {
//        println("Needs serious improvement. Many students are failing.")
//    }
//}

//fun main(){
//
//    val p1 = Person("Zafran")
//    print("Enter your name: ")
//        p1.name = readln()
//    print("Enter your age: ")
//        p1.age = readln().toInt()
//        p1.introduce()
//
//    val p2 = Person("Ahmed")
//    print("Enter your name: ")
//        p2.name = readln()
//    print("Enter your age: ")
//        p2.age = readln().toInt()
//        p2.introduce()
//
//    val p3 = Person("Ali")
//    print("Enter your name: ")
//        p3.name = readln()
//    print("Enter your age: ")
//        p3.age = readln().toInt()
//        p3.introduce()
//
//    val p4 = Person("Babar")
//    print("Enter your name: ")
//        p4.name = readln()
//    print("Enter your age: ")
//        p4.age = readln().toInt()
//        p4.introduce()
//    }
//fun main(){
//    val p1 = Person(name = "Ali")
//    val p2 = Person(name = "Ali", age = 18)
//    val p3 = Person(name = "Ali", age = 18, email = "abc@gmail.com")
////    print("Enter your age: ")
////    p1.age = readln().toInt()
////    print("Enter your email: ")
////    p1.email = readln().toString()
//    p1.name
//    p1.age
//    p1.email
//    p2.name
//    p2.age
//    p2.email
//    p3.name
//    p3.age
//    p3.email
//
//}
//class Person(val name: String){
//    var age: Int = 0
//    var email: String = ""
//    constructor(name: String, age: Int): this (name){
//        this.age = age
//    }
//    constructor(name: String, age: Int, email: String) : this (name, age){
//        this.email = email
//    }
//    fun name() {
//        println("Hi, I'm $name, my age is $age and email address is $email")
//    }
//}
//class Student(val name: String){
//    init {
//        println("Student name: $name")
//    }
//}
//fun main(){
//    val s = Student("Zafran")
//}
//fun main(){
//    lateinit var myName: String
////    print(myName)
//    myName = "Sarmad"
//    print(myName)
//}
//fun main(){
//
//}
//class Person(){
//    constructor(name: String): this(){
//
//    }
//}
//fun main(){
//    val d = Dog("Tony", "Bulldog")
//    d.makeSound()
//    d.sleep()
////    println()
//}
//open class Animal(val name: String){
//    open fun makeSound(){
//        println("$name makes a sound")
//    }
//    fun sleep(){
//        println("$name is sleeping")
//
//    }
//}
//class Dog(name: String, val breed: String) : Animal(name){
//    override fun makeSound() {
//        println("$name barks: Woof!")
//    }
//    fun wagTail(){
//        println("$name is wagging tail")
//    }
//}
//abstract class Animal{
//    //Concrete property
//    val name: String = "Tony"
//
//    //Abstract property (must be overridden)
//    abstract val species: String
//
//    //Concrete method
//    fun sleep(){
//        println("$name is sleeping")
//    }
//
//    //Abstract method (must be implemented)
//    abstract fun makeSound()
//
//    //Method with default implementation that can be overridden
//    open fun mov(){
//        println("$name is moving")
//    }
//}
//
//class Dog(override val species: toString = "Canine") : Animal(){
//    override fun makeSound() {
//        println("Woof!")
//    }
//
//    override fun mov() {
//        println("$name is running")
//    }
//}
//fun main(){
//    val d = Dog("Canine")
//    d.makeSound()
//    d.mov()
//    d.sleep()
//    d.name
//    d.species
//}
//class BankAccount(private val accountNumber: String){
//
//}

//class savingAccount{
//    override val Balance = 10
//    override fun getBalance() : String{
//        return "Rs. $Balance"
//    }
//}

//class Account(private val accountNumber : String){
//    private val Balance = 1000.0
//    fun getBalance() : Double{
//        return Balance
//    }
//    fun getaccountNumber() : String{
//        return accountNumber
//    }
//}
//
//fun main(){
//    val b1 : Account = Account("12345")
//    println(b1.getBalance())
//    println(b1.getaccountNumber())
//    print(b1)
//}
//class Account(private val accountNumber : String){
//    private val Balance = 1000.0
//    fun getBalance() : Double{
//        return Balance
//    }
//    fun getaccountNumber() : String{
//        return accountNumber
//    }
//    override fun toString() : String{
//        return "Account (Balance : $Balance, accountNumber: $accountNumber)"
//    }
//}
//fun main(){
//    val b1 : Account = Account("12345")
//    println(b1.getBalance())
//    println(b1.getaccountNumber())
//    print(b1)
//}
//data class User(val id: Int, val name: String, val isActive: Boolean)
//
//fun main() {
//    val user1 = User(1, "Zafran", true)
//    val user2 = User(1, "Zafran", true)
//    val user3 = User(2, "Taha", false)
//
//    //equals() comparison
//    println(user1 == user2) // true
//    println(user1 == user3) // false
//
//    //hashCode() comparison
//    println(user1.hashCode())
//
//    //toString() auto generated
//    println(user1)
//
//    //copy() with modification
//    val updatedUser = user1.copy(id = 4)
//    println(updatedUser)
//
//    //Destructuring
////    val (id, name, Active) = user1
////    val (id, name, Active) = user2
//    val (id, name, Active) = user3
//    println("ID: $id, Name: $name, Active: $Active")
//}

// Library class
class Library {
    private val books = mutableListOf<Book>()

    fun addBook(book: Book) {
        books.add(book)
        println("Added: ${book.title}")
    }

    fun borrowBook(isbn: String): Boolean {
        val book = books.find { it.isbn == isbn && it.isAvailable }
        return if (book != null) {
            book.isAvailable = false
            println("Borrowed: ${book.title}")
            true
        } else {
            println("Book not available")
            false
        }
    }

    fun returnBook(isbn: String): Boolean {
        val book = books.find { it.isbn == isbn && !it.isAvailable }
        return if (book != null) {
            book.isAvailable = true
            println("Returned: ${book.title}")
            true
        } else {
            println("Book not found in borrowed list")
            false
        }
    }

    fun listAvailableBooks() {
        val available = books.filter { it.isAvailable }
        println("Available books:")
        available.forEach { println("- ${it.title} by ${it.author}") }
    }
}