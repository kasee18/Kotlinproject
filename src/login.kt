import java.util.Scanner

fun main() {
    var v = Scanner(System.`in`)

   println("Enter username")
    var username=readln()
    println("Enetr your password")
    var password=v.nextInt()


    if (username == "admin" && password == 1234) {
        println("Login successful!")
    } else {
        println("Invalid username or password.")
    }
}
