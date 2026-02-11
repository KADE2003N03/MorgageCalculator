import java.lang.management.MonitorInfo;

import java.util.Scanner;

public class MorgageCalculator {
    static void main(String[]args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("This is Morgage Calculator");
        System.out.println("---------------------------");

        System.out.print("Enter the Princupal: ");
        double principal = scanner.nextDouble();

        System.out.print("Enter the Montly Interest Rate: ");
        double mothlyInterestrate= scanner.nextDouble();

        System.out.print("Enter the number of Payment(year): ");
        int numberOfPayment= scanner.nextInt();

        double numerator = mothlyInterestrate*(Math.pow(1+mothlyInterestrate,numberOfPayment));
        double denominator = (Math.pow(1+mothlyInterestrate,numberOfPayment)) - 1;

        double Morgage = principal*(numerator/denominator);

        System.out.printf("The Amount of Morgage is : %.3f%n",Morgage );


    }
}
