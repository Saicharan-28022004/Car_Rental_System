package com.view;
import java.util.Scanner;

import com.controller.CarRentaSystem;
public class Test {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		CarRentaSystem rev=new CarRentaSystem();
		int choice=0;
		while(true) {
			 System.out.println("********************************************************************************************");
			 System.out.println("********************************************************************************************");
			 System.out.println("*******************            Welcome Car Rental System         ***************************");
			 System.out.println("********************************************************************************************");
			 System.out.println("********************************************************************************************");
			 System.out.println("**************************       1.View All Cars       *************************************");
			 System.out.println("**************************       2.Select car by Seating Capacity **************************");
			 System.out.println("**************************       3.Make Reservation    *************************************");
			 System.out.println("**************************       4.View All Reservation*************************************");
			 System.out.println("**************************       5.Cancel Reservation  *************************************");
			 System.out.println("**************************       6.Exit                *************************************");
			 System.out.println("**************************       Choose One Option     *************************************");
			 System.out.println("********************************************************************************************");
			 System.out.println("********************************************************************************************");
			 System.out.println("********************************************************************************************");
			 choice =sc.nextInt();
			 
			 switch(choice) {
			 case 1:rev.viewAll();
			 		break;
			 		
			 case 2:System.out.println("Choose 4/5/7 Seaters");
			 		int seat=sc.nextInt();
				 	rev.view(seat);
			 		break;
			 
			 case 3:System.out.println("Enter car id");
			 		String id=sc.next();
			 		System.out.println("Create Reservation id");
			 		int revid = sc.nextInt();
			 		rev.add(id,revid);
			 		break;
			 		
			 case 4:rev.viewRev();
			 		break;
			 		
			 case 5:System.out.println("Enter Reservation Id ");
			 		revid=sc.nextInt();
			 		System.out.println("Enter car Id ");
			 		String carid=sc.next();
			 		rev.cancelRev(revid,carid);
			 		break;
			 		
			 case 6:System.out.println("Exiting............");
             		sc.close();
             		System.exit(0);
             		break;
             		
			 default:
                 System.out.println("Invalid choice. Please try again.");
			 }
		}

	}

}
