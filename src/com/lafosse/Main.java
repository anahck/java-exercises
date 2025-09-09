// ! Primitve Data Types
// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//         // System.out.println(args[1]);
//         byte age = 33;
//         long salesCount = 9_123_456_789L;
//         float price = 10.99F;
//         char letter = 'A';
//         boolean lotrBestFilm = true;
//         System.out.println(age);
//     }
// }

// ! REFERENCE DATA TYPES
// package com.lafosse;

// import java.util.Date;

// public class Main {
//     public static void main(String[] args) {
//         byte age =33; 
//         Date now = new Date();
//         System.out.println(now);
//     }
// }

// // ! PRIMITIVE VS REFERENCE
// package com.lafosse;

// import java.awt.Point;

// public class Main {
//     public static void main(String[] args) {
//         Point point1 = new Point(1, 1);
//         Point point2 = point1;
//         point2.x = 2;
//         System.out.println(point1);
//     }

// }

// ! STRINGS
// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//         String name = "Emile";
//         String film = "LOTR";
//         int timesWatched = 999;
//         String result = String.format("%s's favourite film is %s hes seen it %d times", name, film, timesWatched);
//         System.out.println(result);

//     }
// }

// ! ESCAPE SEQUENCES
// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//         String message = "Hello \"Emile\"";
//         System.out.println(message);
        
//     }
// }

// ! ARRAYS
// package com.lafosse;

// import java.util.Arrays;

// public class Main {
//     public static void main(String[] args) {
//         int[][] numbers = {{1,2,3}, {4,5,6}};
//         System.out.println(Arrays.deepToString(numbers));
//     }
// }

// ! CONSTANTS

// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//         final float PI = 3.14F;
//     }
// }

// ! ARITHMETIC EXPRESSIONS
// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//         int x = 1;
//         x += 2;
//         System.out.println(x);
        
        // int intOne = 10;
        // int intTwo = 4;
        // double result = (double)intOne / (double)intTwo;
        // System.out.println(result);
//     }
// }

// ! CASTING
// package com.lafosse;

// public class Main {
//     public static void main(String[]args) {
//        String x = "1";
//        int y = Integer.parseInt(x) + 2;
//        System.out.println(y);
//         // short x = 1;
//         // int y = x + 2;
//         // System.out.println(y);
//     }
// }

// ! MATH
// package com.lafosse;

// import java.text.NumberFormat;

// public class Main {
//     public static void main(String[] args) {
//         // NumberFormat currency = NumberFormat.getCurrencyInstance();
//         // String result = currency.format(12345);
//         // System.out.println(result);
//         String result = NumberFormat.getCurrencyInstance().format(12345);
//         System.out.println(result);
//         };
        
//         // int result = (int)Math.round(Math.random()*100);
//         // int result = Math.max(1, 2);
//         // math.random() -> 0 - 1;
//         // int result = Math.round(1.1F);
//         // int result = (int)Math.ceil(1.1F);
//         // System.out.println(result);
        
// }

// ! READIN INPUT
// package com.lafosse;

// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.print("Name:");
//         String name = scanner.nextLine().strip().toLowerCase();
//         name = name.replaceAll("\\s+", " ");
//         System.out.println("You are called " + name);

//     }
// }

// ! MORTGAGE CALCULATOR
// package com.lafosse;

// import java.text.NumberFormat;
// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
       
//         System.out.print("Loan amount (£): ");
//         double principal = scanner.nextDouble();

//         System.out.print("Annual interest rate (%): ");
//         double annualRate = scanner.nextDouble();

//         System.out.print("Loan term (years): ");
//         int years = scanner.nextInt();

//         double monthlyRate = (annualRate / 100.0) / 12.0;

//         int totalPayments = years * 12;

//         double monthlyPayment;

//         // Apply formula: M = P * [r(1+r)^n] / [(1+r)^n - 1]
//         double numerator = monthlyRate * Math.pow(1 + monthlyRate, totalPayments);
//         double denominator = Math.pow(1 + monthlyRate, totalPayments) - 1;
//         monthlyPayment = principal * (numerator / denominator);

//         String formattedPayment = NumberFormat.getCurrencyInstance().format(monthlyPayment);

//         System.out.println("Your monthly payment is: " + formattedPayment);
//     }
// }

// package com.lafosse;

// import java.text.NumberFormat;
// import java.util.Scanner;

// public class Main {

//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.println("Welcome to the Mortgage Calculator");

//         System.out.print("Please enter the amount you wish to borrow: £");
//         int pV = scanner.nextInt();

//         System.out.print("Please enter the amount in years you wish to pay this back: ");
//         int years = scanner.nextInt();
//         int n = years * 12;

//         System.out.print("What's the interest rate you've been quoted? ");
//         float interestRate = scanner.nextFloat();
//         float i = ((interestRate / 100) / 12);

//         double pMT = pV * (i * Math.pow(1 + i, n)) / (Math.pow(1 + i, n) - 1);
//         String result = NumberFormat.getCurrencyInstance().format(pMT);
//         System.out.println("Your monthly Mortgage Payment Calculation is " + result);
//     }
// }

// ! COMPARISON OPERATIORS
// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//         int x =1;
//         int y =1;
//         System.out.println(x > y);
//     }
// }

// ! LOGICAL OPERATORS
// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//         boolean hasHighIncome = true;
//         boolean hasGoodCredit = true;
//         boolean hasPaidMortgage = false;
//         boolean isEligibleForLoan = hasHighIncome || hasGoodCredit || hasPaidMortgage;
//         System.out.println(isEligibleForLoan);
//     }
// }

// ! IF STATEMENTS
// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//         int temperature = 32;
//         if (temperature > 30); {
//             System.out.println("its a hot day");
//             System.out.println("Drink plenty of water");
//         } else if (temperature > 20); {
//             System.out.println("its warm outside");
//             System.out.println("maybe take a jacket");
//         } else {
//             System.out.println("its cold bring a jacket");
//         }

//     }
// }

// ! SCOPE
// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//         int income = 120_000;
//         boolean hasHighIncome = (income > 100_000);
//         System.out.println(hasHighIncome);
//     }
// }

// ! TURNEY OPERATOR
// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//         int gamesUndefeated = 49;
//         String footballClub = gamesUndefeated >= 49 ? "Arsenal" : "Anyone else";
//         System.out.println("The best team in the world is " + footballClub);
//     }
// }

// ! SWITCH STATEMNETS
// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//         String team = "Something else";

//         switch(team) {
//             case "Arsenal":
//                 System.out.println("Best team in north london");
//                 break;
//             case "Tottenham":
//                 System.out.println("The worst team in london");
//                 break;
//             case "Chelsea":
//                 System.out.println("Most successful team in London");
//                 break;
//             default:
//                 System.out.println("I dont think about you");
//                 break;
//         }
//     }

// }

// ! FOR LOOPS

// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//             String[] names = {"Emile", "Stephen", "Edward", "Sherrott"};
//             for(String name : names) {
//                 System.out.println(name.toLowerCase());
//             }  
//          } 
// }

// ! WHILE LOOPS
// package com.lafosse;

// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         String input = "";
//         while (!input.equals("quit")){
//             System.out.println("Input: ");
//             input = scanner.next().toLowerCase();
//             System.out.println(input);
//         }
//         System.out.println("Finished");
//     }

// }


// ! CLASS AND OBJECT THEORY
// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//         Calculator calc = new Calculator();
//         int result = calc.add(4, 5);
//         System.out.println(result);
//     }
// }

// class Calculator {
//     public int add(int num1, int num2) {
//         int r = num1 + num2;
//         System.out.println("Adding");
//         return r;
//     }
// }

// ! METHODS CONTINUED
// package com.lafosse;

// public class Main {
//     public static void main(String[] args) {
//         Computer comp = new Computer();
//         comp.playMusic();
//         String str = comp.getFood(10);
//         System.out.println(str);
//     }
// }

// class Computer {
//     public void playMusic() {
//         System.out.println("Playing Music");

//     }
//     public String getFood(int cost) {
//         if (cost >= 8){
//             return "Pizza";   
//         } else {
//             return "Nothing";
//         }
        
//     }
// }


// ! FIBONACCI 

package com.lafosse;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of Fibonacci numbers: ");
        int n = scanner.nextInt();

        int[] fibArray = new int[n];
        fibArray[0] = 0;
        if (n > 1) {
            fibArray[1] = 1;
            for (int i = 2; i < n; i++) {
                fibArray[i] = fibArray[i - 1] + fibArray[i - 2];
            }
        }

        System.out.println("Fibonacci sequence: " + Arrays.toString(fibArray));
    }
}
