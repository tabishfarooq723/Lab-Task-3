import java.util.Scanner;

public class Split_Bill {
    
    private double totalAmount;
    private int people;

    public double enterBill(double billAmount) {
        this.totalAmount = billAmount;
        return this.totalAmount;
    }

    public void splitBill() {
        double amountPerPerson = totalAmount / people;
        System.out.println("Total Bill = " + totalAmount);
        System.out.println("Each person pays = " + amountPerPerson);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Split_Bill calculator = new Split_Bill();

        System.out.print("Enter the total bill amount: ");
        double billAmount = scanner.nextDouble();
        calculator.enterBill(billAmount);

        System.out.print("Enter the number of people: ");
        calculator.people = scanner.nextInt();

        calculator.splitBill();
        scanner.close();
    }
}
