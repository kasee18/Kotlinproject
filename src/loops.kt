fun main() {

    //while loop
    //Incrementing

    var number = 20
    while (number <= 25){
        println("Number is $number")
        number ++


    }
    //decrementing
    var num = 105
    while (num >= 100){
        println("number is $num")
        num--}


//For loop

    for (x in 1 .. 5){
        if (x == 3){
            continue  //skip 3
        }
        println("number : $x")
    }

    for ( letter in 'a'..'d'){
        if (letter == 'c'){
            break
        }
        println(letter)
    }

}







