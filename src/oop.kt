class Person{

    var name = "Mike"
    var age = 34


    fun movement(){
        println("The doctor is walking")
    }

    fun eat(){
        println("Docteor is eating")
    }


}

fun main() {

    var doctor = Person()
    println(doctor.name)

    doctor.movement()
    doctor.eat()


    var teacher = Person()


}