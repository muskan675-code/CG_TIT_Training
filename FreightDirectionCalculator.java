import java.util.Scanner;
public class FreightDirectionCalculator{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter zone");
        char zone = sc.next().charAt(0);
        System.out.print("Enter Weight in kg");
        double weight = sc.nextDouble();
        System.out.println("Hazardous");
        String hazardous = sc.next();
        System.out.print("priority ");
        String Priority = sc.next();
        double rate;

        if(zone=='N'){
            rate= 12;
        }
         else if(zone=='S'){
            rate=15;
        }
         else if(zone=='E'){
            rate= 18;
        }
        else if(zone=='W'){
            rate= 12;
        }
        else{
            System.out.println("Invalid Zone :");
            sc.close();
            return;
        }
        double baseCharge = weight * rate;
        double heavyFee=0;
        if(weight >50){
            heavyFee = baseCharge * 0.10;
        }
        double hazardFee =0;
        if( hazardous.equalsIgnoreCase("Yes")){
            hazardFee =500;
        }
        double total = baseCharge + heavyFee + hazardFee;
        if(Priority.equalsIgnoreCase("Yes")){
            total = total * 1.25;
        }
        System.out.println("Zone Base Charge" + baseCharge);
        System.out.println("Heavy Fee" + heavyFee);
        System.out.println("Hazard Escort" + hazardFee);
        System.out.println("Priority Total" + total);
    }
}
