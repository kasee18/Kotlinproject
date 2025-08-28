import java.util.Scanner

fun main() {
    var y = Scanner(System.`in`)

    println("Enter marks : ")
    var marks = y.nextInt()

    var grade = when(marks){
       in 80..100 -> println("Grade is A")
       in 70..80 -> println("Grade is B")
       in 60..70 -> println("Grade is C")
       in 50..60 -> println("Grade is D")
       in 40..50 -> println("Grade is E")


        else -> {
            println("Block head with zero brains")

        }
    }


}