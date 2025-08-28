//Arithmetic Operators
fun main() {
    val x = 10
    val y = 5

    println(x + y)
    println(x - y)
    println(x * y)
    println(x / y)
    println(x % y) //Modulus

    //Comparison Operators
    println(x < y)
    println(x > y)
    println(x <= y)
    println(x >= y)
    println(x == y) //equal to
    println(x != y) //Not equal to

    //Assignment Operators
    var number = 20

    number += 2

    println(number)

    //Logical Operators - and (&&), or(||), Not(!)

    println(10 > 2 && 80 < 25) //&& returns a true if all conditions are met
    println(10 > 2 || 80 < 25) //|| returns a true if at least one of the conditions are met/is true
    println(!(10 > 2 || 80 < 25)) // ! revereses a condition/gives the opposite
    
}