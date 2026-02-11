

import java.text.NumberFormat;
import java.util.Scanner;

public class AdvancedMorgageCalculator {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final byte MONTS_IN_YEAR =12;
        final byte PERCENT=100;
        double numberOfPayment = 0;
        double principal = 0;
        double Rate =0;
        double monthlyInterest =0;

        System.out.println("This is Morgage Calculator");
        System.out.println("---------------------------");

        while (true) {
            System.out.print("Enter the Princupal between 100000-1000000: ");
            principal = scanner.nextDouble();
            if (principal >= 100000 && principal <= 1000000) {
                break;
            }
            System.out.println("Enter the principal between 100000-1000000.");
        }

        while (true) {
            System.out.print("Enter Interest Rate between 1-30 in percent: ");
            Rate = scanner.nextDouble();
            if (Rate >= 1 && Rate <= 30) {
                monthlyInterest = Rate /PERCENT / MONTS_IN_YEAR;
                break;
            }
            System.out.println("Enter the Monthly Interest Rate between 1-20.");
        }

        while (true) {
            System.out.print("Enter Year between 1-30): ");
            int year= scanner.nextInt();

            if (year >= 1 && year <= 30){
                numberOfPayment = year *MONTS_IN_YEAR;
                break;
            }
            System.out.println("Enter Year between 1-30");
        }

        double numerator  = monthlyInterest * Math.pow( 1 + monthlyInterest, numberOfPayment );
        double denominator = Math.pow( 1 + monthlyInterest, numberOfPayment );
        double Morgage = principal *(numerator / denominator);



        String morgageFormatted = NumberFormat.getCurrencyInstance().format(Morgage);
        System.out.print("Morgage's Amount = " +morgageFormatted);





    }
}








