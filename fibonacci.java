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

// ! FIBONACCI 

// package com.lafosse;

// import java.util.Arrays;
// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.print("Enter number of Fibonacci numbers: ");
//         int n = scanner.nextInt();

//         int[] fibArray = new int[n];
//         fibArray[0] = 0;
//         if (n > 1) {
//             fibArray[1] = 1;
//             for (int i = 2; i < n; i++) {
//                 fibArray[i] = fibArray[i - 1] + fibArray[i - 2];
//             }
//         }

//         System.out.println("Fibonacci sequence: " + Arrays.toString(fibArray));
//     }
// }