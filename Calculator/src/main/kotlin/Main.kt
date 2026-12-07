fun main(){
    while(true) {
    print("Enter first number: ")
    val a: Float = readln().toFloat()
    print("Enter second number: ")
    val b: Float = readln().toFloat()
    print("Enter operation number: 1-addition; 2-subtraction; 3-multiplication; 4-division")
    val operation = readln()
    when (operation) {
        "1" -> {println("Sum of two operations is ${addition(a,b)}")}
        "2" -> {println("Difference of the two numbers is ${subtraction(a,b)}")}
        "3" -> {println("Product of the two numbers is ${multiplication(a,b)}")}
        "4" -> {println("Quotient of the two numbers is ${quotient(a,b)}")}
        else -> {println("Not a valid operation")}
     }
    println("Want to exit: Yes or No")
    val exit: String= readln().lowercase()
    when(exit){
        "yes" -> break
        "no" -> continue
        else -> print("Wrong input. Continuing")
    }
    }

}

fun addition(a: Float,b: Float): Float{
    return (a+b)
}
fun subtraction(a: Float,b: Float) : Float{
    return (a-b)
}
fun multiplication(a: Float,b: Float) : Float{
    return (a*b)
}
fun quotient(a: Float,b: Float) : Float{
    return (a/b)
}