import java.util.Scanner;

public class InterestLoan {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the amount of money for lending: ");
        double lendingMoney = scanner.nextDouble();

        System.out.println("Enter monthly interest rate: ");
        double monthlyInterest = scanner.nextDouble();

        System.out.println("Enter number of months for borrowing: ");
        int number = scanner.nextInt();

        double loanMoney = 0;

        for (int i = 0; i < monthlyInterest; i++) {
            loanMoney += lendingMoney * (monthlyInterest/100)/12 * number;
        }

        System.out.println("Your loan money is: " + loanMoney);
    }
}
