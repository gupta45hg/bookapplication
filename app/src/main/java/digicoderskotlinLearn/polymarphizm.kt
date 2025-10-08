package digicoderskotlinLearn

open class Calculator{
    open fun calculate(a:Int, b:Int){
        println("Parent Calculator : Sum = ${a+b}")
    }
}

class AdvanceCalculator : Calculator(){
   override fun  calculate(a:Int, b: Int){
        println("child calculate : mul = ${a*b}")
    }
}

fun main() {
    var cal = Calculator()
    cal.calculate(4,5)

    var Advancal = AdvanceCalculator()
    Advancal.calculate(4,5)
    Advancal.calculate(4,8)
}