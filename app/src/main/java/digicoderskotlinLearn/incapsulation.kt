package digicoderskotlinLearn



class Encapsulation{
    private var balance : Int =200

    fun deposite(amount:Int){
        if(balance>=0){
            balance +=amount
        }
        println(balance)
    }

    fun withdrawal(amount:Int) {
        if (amount <= balance) {
            balance -= amount
            println(balance)
        } else {
            println("paisa nhi hai")
        }
    }

    fun getbalance(): Int {
        return balance
    }

}




fun main() {

    var myobj = Encapsulation()
    var bankbalance = myobj.withdrawal(20)
    myobj.deposite(100)
    println(bankbalance)

}