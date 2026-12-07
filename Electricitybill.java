package Com.Testdemolp;

import java.util.Scanner;


public class Electricitybill {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Select Connection Type:");
		System.out.println("a.Domestic");
		System.out.println("b.Commercial");
		System.out.println("Enter Connection Type:");
		char type=sc.next().charAt(0);
		System.out.println("Enter the Number of Units Consumed:");
	int units=sc.nextInt();
	int totalbill=0;
	int rate=0;


	String coonection="";
	switch (type){
	
	
	
	case 1:
		coonection = "Domestic";
		if(units<=100) {
			rate=2;
			
		}
		else if(units<=300) {
			rate=2;
		}
		else {
			rate=3;
		}
	case 2:
		coonection = "Commercial";
		if(units<=100) {
			rate=4;
			
		}
		else if(units<=300) {
			rate=6;
		}
		else {
			rate=8;
		}
		break;
	default:
        System.out.println("Invalid Connection Type");
        return;
	}


totalbill = (units * rate);

System.out.println("\n----- Electricity Bill -----");
System.out.println("Connection Type: " + "");
System.out.println("Units Consumed: " + units);
System.out.println("Rate Per Unit: " + rate);
System.out.println("Total Electricity Bill: Rs." + totalbill);

sc.close();
}
	}


		
			
	

	



