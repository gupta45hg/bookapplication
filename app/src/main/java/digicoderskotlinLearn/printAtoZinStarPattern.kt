package digicoderskotlinLearn

import androidx.compose.ui.util.unpackInt1

fun main() {

    // print A

//    val col = 7   // rows & cols
//
//    for (i in 0 until col) {          // row loop
//        for (j in 0..col) {           // column loop
//
//            // Top row (without corners)
//            if (i == 0 && j != 0 && j != col) {
//                print("*")
//            }
//            // Middle row (cross bar of A)
//            else if (i == col / 2) {
//                print("*")
//            }
//            // First and Last column (except top row)
//            else if ((j == 0 || j == col) && i != 0) {
//                print("*")
//            }
//            else {
//                print(" ")
//            }
//        }
//        println()
//    }


    // Print B

//    val col = 7
//
//    for (i in 0 until col){
//        for (j in 0 ..col){
//            if (i == 0 && j in 0 until col){
//                print("* ")
//            }
//            else if (i == col/2 && j in 1 until col){
//                print("* ")
//            }
//            else if (j == 0 && i !=0 || j == col && i != col/2){
//                print("* ")
//            }
//            else if (i == col-1 && j in 0 until col-1 ){
//                print(" *")
//            }
//            else{
//                print(" ")
//            }
//        }
//        println()
//    }


//     print C

//    val col = 7
//
//    for (i in 0 until col){
//        for (j in 0 .. col){
//            if (i == 0 && j in 0 until col){
//
//                print("* ")
//            }
//
//            else if ( j == 0 && i != 0 || j==0 && i !=0){
//                print("* ")
//            }else if (i==col-1 && j in 0 until col-1){
//                print(" *")
//            }
//            else{
//                print(" ")
//            }
//            println()
//
//        }
//    }


    // print D

//    val col = 7
//
//    for (i in  0 until col){
//        for (j in 0 until col){
//            if (i == 0 && j < col-1){
//                print(" *")
//            }else if (j == 0){
//                print(" *")
//            }else if ( i == 6 && j<col-1){
//                print(" *")
//            }else if (j==6 && i!=0 && i!=6){
//                print(" *")
//            }else{
//                print("  ")
//            }
//        }
//        println()
//    }

    //PRINT E

//    val col = 7
//
//    for (i in 0 until col){
//        for (j in 0 until col){
//            if (i == 0){
//                print(" *")
//            }else if (j == 0 ){
//                print(" *")
//            }else if (i == 6 ){
//                print(" *")
//            }else if ( i == col/2){
//                print(" *")
//            }else{
//                print(" ")
//            }
//        }
//        println()
//    }

//   val col = 7
//    for(i in 0 until col){
//        for (j in 0 until col){
//            if (i==0){
//                print(" *")
//            }else if (j == 0 ){
//                print(" *")
//            }
//            else if (i==col/2){
//                print(" *")
//            }else{
//                print(" ")
//            }
//        }
//        println()
//    }

    //Print G

//    val col = 9
//
//    for (i in 0 until col){
//        for (j in 0 until col){
//            if (i == 0 && j<col-1){
//                print(" *")
//            }else if (j == 0){
//                print(" *")
//            }else if (i == 8 && j!= 8){
//                print(" *")
//            }else if (j==8 && i!=0 && i!=1 && i!=2 && i!=3 && i!==8){
//                print(" *")
//            }else if (i==4 && j!=1 && j!==2 && j!=3){
//                print(" *")
//            }else if (j==4 && i!=1 && i!=2 && i!= 3 && i!= 4 && i!= 7){
//                print(" *")
//            }else if (i==6 && j!=1 && j!=2 && j!=6 && j!=7){
//                print(" *")
//            }else{
//                print(" ")
//            }
//            println()
//        }
//    }


    // PRINT H

//    val n = 7
//    for (i in 0 until n){
//        for (j in 0 until n){
//            if (i==0 && j==0){
//                print(" *")
//            }else if (j==0){
//                print(" *")
//            }else if (i==n/2&&j!=0){
//                print(" *")
//            }else if (j==n-1){
//                print(" *")
//            }else{
//                print("  ")
//            }
//        }
//        println()
//    }

//    PRINT I

//    val n = 7
//
//    for (i in 0 until n){
//        for (j in 0 until n){
//            if (i==0 && j == 0){
//                print(" *")
//            }else if (i==0){
//                print(" *")
//            }else if(i==6){
//                print(" *")
//            }else if (j==3){
//                print(" *")
//            }else{
//                print("  ")
//            }
//        }
//        println()
//    }

    //print J

//    val n = 7
//
//    for (i in 0 until n){
//        for (j in 0 until n){
//            if (i==0 && j==0){
//                print(" *")
//            }else if (i==0){
//                print(" *")
//            }else if (i==6 &&j!=4 &&j!=5 &&j!=6 && j!=3){
//                print(" *")
//            }else if(j==3 && i!=6){
//                print(" *")
//            }
//            else if(j==0 && i!=1&& i!=2 && i!=3 && i!=4){
//                print(" *")
//            }else{
//                print("  ")
//            }
//        }
//        println()
//    }

//    Print k

//    val col = 7
//
//    for (i in 0 until col){
//        for (j in 0 until col){
//            if (j==0){
//                print(" *")
//            }else if (j ==1 && i!= 0 &&i!=1 && i!=2 && i!=4 && i!=6 && i!=5 ){
//                print(" *")
//            }else if (j==3 && i!= 0 && i!=1 && i!=3 && i!=5 && i!=6){
//                print(" *")
//            }else if (j==4 && i!=0 && i!=2 && i!=3 && i!=6 && i!=4){
//                print(" *")
//            }else if (j==5 && i!=1 &&i!=2 && i!=3 && i!=4 &&i!=5){
//                print(" *")
//            }else{
//                print(" ")
//            }
//        }
//println()
//    }

//    val n=7
//     for(i in 0 until n)
//     {
//         for (j in 0 until n){
//             if (j==0){
//                 print(" *")
//             }else if (i==0) {
//                 print(" *")
//             }else if (j == 6 &&i!=3){
//                 print(" *")
//
//             }else if (i ==3  && j!=6){
//                 print(" *")
//             }else if (i ==6){
//                 print(" *" )
//             }else
//             {
//                 print("  ")
//             }
//         }
//         println()
//     }

    //Print V

//    var row = 5
//
//    var col = 9
//    for (i in 0 until row){
//        for (j in 0 until col){
//
//            if (j==i || j==col-1-i){
//                print("*")
//            }else{
//
//            }
//
//        }
//    }


//
//    println("High Order Function")

//    var sum = add(5,10){x,y ->x+y}
//
//    var multiply = add(5,10){x,y ->x*y}
//
//    println(sum)
//
//    println(multiply)



    // Print A

//    var col = 7
//
//    for (i in 0 until col) {          // Rows
//        for (j in 0 until col) {      // Columns
//            if (i == 0) {                      // Top row
//                print(" *")
//            } else if (i == col/2) {           // Middle bar
//                print(" *")
//            } else if (j == 0 || j == col-1) { // Left & Right column
//                print(" *")
//            } else {
//                print("  ")                    // Spaces
//            }
//        }
//        println()
//    }



    // print B
// Print B
//    var col = 7
//
//    for (i in 0 until col) {
//        for (j in 0 until col) {
//            if (j == 0) {                           // Left vertical line
//                print(" *")
//            } else if (i == 0 || i == col/2 || i == col-1) {  // Top, Middle, Bottom rows
//                if (j != col-1 || i == col-1) {
//                    print(" *")
//                }
//            } else if (j == col-1) {                // Right vertical line
//                print(" *")
//            } else {
//                print("  ")                         // Spaces
//            }
//        }
//        println()
//    }

    // print c
//
//    var col = 8
//
//    for (i in 0 until col){
//        for (j in 0 until col){
//            if (j==0 || i==0 || i==col-1){
//                print(" *")
//            }
//        }
//        println()
//    }

    // print D
//    var col = 7
//
//    for (i in 0 until col) {
//        for (j in 0 until col) {
//            if (j == 0) {
//                print(" *")
//            } else if (i == 0 && j < col-1) {
//                print(" *")
//            } else if (i == col-1 && j < col-1) {
//                print(" *")
//            } else if (j == col-1 && i != 0 && i != col-1) {
//                print(" *")
//            } else {
//                print("  ")
//            }
//        }
//        println()
//    }

    //Print F

//    val col = 7
//
//    for (i in 0 until col){
//        for (j in 0 until col){
//            if (j==0){
//                print(" *")
//            }else if ( i ==0 || i == col/2){
//                print(" *")
//            }else{
//                print(" ")
//            }
//        }
//        println()
//    }
//
//

// Print G

//    val col = 9
//
//    for (i in 0 until col){
//        for (j in 0 until col){
//            if (i == 0 && j<col-1){
//                print(" *")
//            }else if (j == 0){
//                print(" *")
//            }else if (i == 8 && j!= 8){
//                print(" *")
//            }else if (j==8 && i!=0 && i!=1 && i!=2 && i!=3 && i!==8){
//                print(" *")
//            }else if (i==4 && j!=1 && j!==2 && j!=3){
//                print(" *")
//            }else if (j==4 && i!=1 && i!=2 && i!= 3 && i!= 4 && i!= 7){
//                print(" *")
//            }else if (i==6 && j!=1 && j!=2 && j!=6 && j!=7){
//                print(" *")
//            }else{
//                print(" ")
//            }
//            println()
//        }
//    }

    // Print H

//    val col  = 8
//
//    for ( i in 0 until col){
//        for(j in 0 until col){
//            if (j == 0 || i == col/2){
//                print(" *")
//            }
//            else if (j == col-1){
//                print(" *")
//            }else{
//                print("  ")
//            }
//        }
//        println()
//    }


//    val col = 7
//    for (i in 0 until col) {
//        for (j in 0 until col) {
//
//            if (i == 0 || i == col - 1) {
//                print("* ")
//            }
//            // Middle vertical line
//            else if (j == col / 2) {
//                print("* ")
//            }
//            else {
//                print("  ")
//            }
//        }
//        println()
//    }

    // print j

//        val col = 7
//        for (i in 0 until col) {
//            for (j in 0 until col) {
//                // Top horizontal line
//                if (i == 0 && j in 1 until col-1) {
//                    print("*")
//                }
//                // Middle vertical line (right side)
//                else if (j == col-2 && i != col-1 && i != 0) {
//                    print("*")
//                }
//                // Bottom left vertical curve
//                else if (j == 0 && i >= col-2) {
//                    print("*")
//                }
//                // Bottom horizontal line
//                else if (i == col-1 && j in 1 until col-1) {
//                    print("*")
//                }
//                else {
//                    print(" ")
//                }
//            }
//            println()
//        }
//

    // print K

//
//        val col = 7
//        val mid = col / 2
//        for (i in 0 until col) {
//            for (j in 0 until col) {
//                // Left vertical line
//                if (j == 0) {
//                    print("*")
//                }
//                // Upper diagonal
//                else if (i + j == mid) {
//                    print(" *")
//                }
//                // Lower diagonal
//                else if (i - j == mid) {
//                    print(" *")
//                }
//                else {
//                    print(" ")
//                }
//            }
//            println()
//        }

  // Print L
//
//    val col = 7
//
//    for(i in 0 until col){
//        for (j in 0 until col){
//            if (i==col-1 || j==0){
//                print(" *")
//            }else{
//                print(" ")
//            }
//        }
//        println()
//    }

    //Print M

//        val col = 7
//        for (i in 0 until col) {
//            for (j in 0 until col) {
//
//                if (j == 0) {
//                    print("*")
//                }
//
//                else if (j == col - 1) {
//                    print("*")
//                }
//
//                else if (i == j && j <= col / 2) {
//                    print(" *")
//                }
//                else if (i + j == col - 1 && j >= col / 2) {
//                    print(" *")
//                }
//                else {
//                    print("  ")
//                }
//            }
//            println()
//        }
//
//

//val col =7
//    for (i in 0 until col){
//        for (j in 0 until col){
//
//            if (j==0 || j==col-1){
//                print(" *")
//            }else if (i==j){
//                print(" *")
//            }
//            else{
//                print("  ")
//            }
//
//        }
//        println()
//    }
//


    // print O
//    val col=7
//    for (i in 0 until col){
//        for (j in 0 until col){
//            if (i==0 || i==col-1 || j == 0 ) {
//                print(" *")
//            }else if (j==col-1){
//                print(" *")
//            }
//            else{
//               print ("  ")
//            }
//        }
//        println()
//    }
////
//    val height = 7
//
//    val row = 7
//    val column = 5
//
//    for (i in 0 until row) {
//        for (j in 0 until column) {
//            if (j == 0 ||
//                (i == 0 && j < column - 1) ||
//                (i == row / 2 && j < column - 1) ||
//                (j == column - 1 && i < row / 2 && i != 0) ||
//                (i > row / 2 && j == i - (row / 2) +1 && i-(row/2) <column-1)
//            ) {
//                print("*")
//            } else {
//                print(" ")
//            }
//        }
//        println()
//    }

    //print S
//
//    val col = 7
//    for (i in 0 until col) {
//        for (j in 0 until col) {
//            // Left vertical line
//            if (j == 0 && i != col - 1) {
//                print("*")
//            }
//            // Right vertical line
//            else if (j == col - 1 && i != col - 1) {
//                print("*")
//            }
//            // Bottom horizontal line
//            else if (i == col - 1 && j in 1 until col - 1) {
//                print("*")
//            }
//            else {
//                print(" ")
//            }
//        }
//        println()
//    }



////
//    val n = 7
//    println("X:")
//    for (i in 0 until n) {
//        for (j in 0 until n) {
//            // left-to-right diagonal
//            if (i == j) {
//                print(" *")
//            }
//            // right-to-left diagonal
//            else if (i + j == n - 1) {
//                print(" *")
//            }
//            else {
//                print("  ")
//            }
//        }
//        println()
//    }
//
//    val n = 7
//    println("Z:")
//    for (i in 0 until n) {
//        for (j in 0 until n) {
//            // Top horizontal line
//            if (i == 0) {
//                print(" *")
//            }
//            // Bottom horizontal line
//            else if (i == n - 1) {
//                print(" *")
//            }
//            // Diagonal from top-right to bottom-left
//            else if (i + j == n - 1) {
//                print(" *")
//            }
//            else {
//                print("  ")
//            }
//        }
//        println()

    val n = 7
    println("G:")
    for (i in 0 until n) {
        for (j in 0 until n) {
            // Top horizontal line
            if (i == 0 && j in 1 until n - 1) {
                print(" *")
            }
            // Bottom horizontal line
            else if (i == n - 1 && j in 0 until n - 1) {
                print(" *")
            }
            // Left vertical line
            else if (j == 0 && i in 1 until n - 1) {
                print(" *")
            }
            // Right vertical line (bottom half)
            else if (j == n - 1 && i >= n/2 && i < n - 1) {
                print(" *")
            }
            // Middle horizontal line (forming G opening)
            else if (i == n / 2 && j >= n / 2) {
                print(" *")
            }
            else {
                print("  ")
            }
        }
        println()
    }

}







//fun add(num1 : Int , num2: Int , calculation:(Int , Int )->Int):Int{
//    return calculation(num1,num2)
//}