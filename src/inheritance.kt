open class Animal{

    fun sound(){
        println("Animal is making sound")
    }

}

open class Horse:Animal(){
    var isWild = true


    fun movement(){
        println("The Horse is galloping")
    }
}

class Duck:Horse(){
    fun swim(){
        println("Duck is swimming")
    }

}

fun main() {
    var a = Animal()
    var h = Horse()
    var d = Duck()

}

