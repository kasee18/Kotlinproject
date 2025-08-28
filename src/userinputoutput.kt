import java.util.* //import all

fun main() {

    var read = Scanner(System.`in`)

    println("Enter your firstname")
    var firstname = readln() //text
    println("My fistname is $firstname")

    println("How old are you ?(in years)")
    var age = read.nextInt() //Intenger
    println("Age : $age years old")

    println("enter weight in kg ")
    var weight = read.nextDouble() //decimal
    println("Weight : $weight kg")

    println("My name is $firstname. I am $age years old. I weigh $weight kg") //Ending line


}