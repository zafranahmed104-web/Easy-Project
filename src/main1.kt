fun main() {
    val lib = Library()
    val b1 = Book("Kotlin Basics", "John Doe", "111")
    val b2 = Book("Advanced Kotlin", "Jane Roe", "222")

    lib.addBook(b1)
    lib.addBook(b2)

    lib.listAvailableBooks()
    lib.borrowBook("111")
    lib.listAvailableBooks()
    lib.returnBook("111")
    lib.listAvailableBooks()
}