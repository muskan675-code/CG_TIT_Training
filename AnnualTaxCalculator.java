import java.util.Scanner;
public class AnnualTaxCalculator{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Annual Taxable Income: Rs");
        double income = sc.nextDouble();
        double tax;
        if(income <= 300000){
            tax =0;
        }
        else if (income <= 700000){
            tax = (income - 300000) * 0.05;
        }
        else if (income <= 1200000){
            tax = 20000 + (income- 700000) * 0.10;
        }
        else{
            tax = 70000 + (income - 1200000) * 0.15;
        }

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double netIncome = income - totalTax;

        System.out.println("Base Tax : Rs" + tax);
        System.out.println("Cess : Rs" + cess);
        System.out.println("Total Tax : Rs" + totalTax);
        System.out.println("Net Take-Home : Rs" + netIncome);

    }
}