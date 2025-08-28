fun main() {
    var languages = arrayOf("Kotlin", "Dart", "Python")

    languages[2] = "PHP" //changing/reassigning variables
    println(languages)
    for (x in languages){
        println(x)
    }

    //Determining/returning the array size

    println(languages.size)


}