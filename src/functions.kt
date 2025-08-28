//Standard-Library Functions/Inbuilt Functions

fun main() {
    var number = Math.sqrt(81.0)
    println("The squareroot is $number")

    //Calling user defined functions
    Student()
    device(x = "Laptop")
    device(x = "Mobile")
    employee(firstname = "Katuku", age = 34, salary = 80000.0)
    employee(firstname = "Mutisya", age = 24, salary = 60000.0)
    employee(firstname = "Malului", age = 54, salary = 88000.0)
    employee(firstname = "Konza", age = 56, salary = 86000.0)
}

//User defined Functions
fun Student(){
    println("Triple7")
}

//Parameters and Arguments
fun device(x:String){
    println(x)                     //designing a variable to store several arguements

}

fun employee(firstname : String, age : Int, salary : Double){
    println(" $firstname $age $salary")
}



