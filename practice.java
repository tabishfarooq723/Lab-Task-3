import java.util.Scanner;

public class practice{
    private int people;
    private double totalAmount;
    
    public void splitbill ()
    {
        double AmountPerPerson = totalAmount/people;
        System.out.println("Total Bill = " + totalAmount);
        System.out.println("Each Person pays = " + AmountPerPerson);
    }
    
    
    public double enterBill(double BillAmount)
    {
        this.totalAmount = BillAmount;
        return this.totalAmount;
    }
    
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner (System.in);
        practice calculator = new practice();
            
        System.out.print("Enter The Total Bill Amount: ");
        double BillAmount  = scanner.nextDouble();
        calculator.enterBill(BillAmount);
            
        System.out.print("Enter Number Of Peoples: ");
        calculator.people = scanner.nextInt();
        
       
        
      
        calculator.splitbill();
        scanner.close();
        
    }
}