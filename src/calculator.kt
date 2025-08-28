import java.util.Scanner

fun main() {
     var v = Scanner(System.`in`)
    println("A calculator program")

    print("Enter a number: ")
    var num1 = v.nextDouble()

    print("Enter operator (-, +, *, /) ")
    var operator = v.next()

    print("enter a second number: ")
    var num2 = v.nextInt()

    var answer = when (operator){
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> num1 / num2
        else -> print("operator not valid")
    }
    println("answer $answer")

}