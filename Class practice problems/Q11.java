/*
     * Write a program for a service center by following given Rules and Guide
     * lines.
     * 
     * -> This service center only accepts 2 wheeler ,3 wheeler & 4 wheeler . If any
     * other vehicle
     * came to you , you have to show a message that "this service center is not
     * accepting
     * other than 2 wheeler, 3 wheeler and 4 wheeler".
     * 
     * -> If the vehicle is 2 ,3 & 4 only then you have to ask the user what is the
     * age of the vehicle.
     * -> If the age your vehicle is above 8 months then only accept the service
     * center
     * otherwise you have to show a message that
     * "your vehicle servie will done after a while".
     * -> If the vehicle age is greater than 8 months then show options to the user
     * on the console.
     * 
     * Options:
     * --------
     * 
     * 1)Enter 1 for tyre problem
     * 
     * 2)Enter 2 for fuel problem
     * 
     * 3)Enter 3 for engine issue
     * 
     * 4)Enter 4 for general services
     * 
     * -> If the user enter 1 as input so it is tyre problem statement so you have
     * to show a message "how many tyres you are facing the issue ?", based on the
     * issue on the no of tyres,
     * generate the bill.
     * 
     * -> For example tyre cost Rs. 400 , if the user providing 3 tyre then the bill
     * should be
     * 
     * generated as Rs. 1200 in below format.
     * 
     * Name of the owener
     * Name of the vehicle
     * Issue
     * Bill
     * 
     * -> For fuels problem cost is Rs.1500
     * -> For engine issue cost is Rs.5000
     * -> For general servicing cost is Rs.1000
     * And generate the bill in the above format.
     
     */
	 
	 
	 
import java.util.*;
public class Q11{
   public static void main(String x[]){
  
   static Scanner sc = new Scanner(System.in);

        // Take the input for the number wheels

        System.out.println("choose the type of vehical :");
        System.out.println("1. Two Wheeler \n  2. Three Wheeler \n 3. Four wheeler");
        int typeOfVehicle = sc.nextInt();
        if (!(typeOfVehicle >= 1 && typeOfVehicle <= 3)) {
            System.out.println("Sorry we cannot accept your vehicle");
            return;
        }

        System.out.println("Enter the age of your vehicle :");
        int age = sc.nextInt();

        if (age < 8) {
            System.out.println("your vehicle servie will done after a while");
            return;
        }

        System.out.println("Choose the type of service :");
        System.out.println(
                "1) Enter 1 for tyre problem \n 2) Enter 2 for fuel problem \n 3)Enter 3 for engine issue \n 4) Enter 4 for general services ");

        int option = sc.nextInt();
        if (!(option >= 1 && option <= 4)) {
            System.out.println("Sorry we are not providing the selected service ");
            return;
        }

        if (option == 1) {
            System.out.println("how many tyres you are facing the issue ?");
            int noOfTyres = sc.nextInt();

            boolean isValid = false;

            // if (!(typeOfVehicle == 1 && noOfTyres <= 2) || !(typeOfVehicle == 2 &&
            // noOfTyres <= 3)
            // || !(typeOfVehicle == 3 && noOfTyres <= 4)) {
            // System.out.println("Please select the valid no of tyres");
            // return;
            // }

            if (typeOfVehicle == 1 && noOfTyres <= 2) {
                System.out.println("Enter your name :");
                String name = sc.next();
                System.out.println("Enter the name of the vehicle");
                String vehicleName = sc.next();
                String issue = "Tyre Problem";
                double bill = 400 * noOfTyres;

                System.out.println("Name of the owner : " + name);
                System.out.println("Name of the vehicle : " + vehicleName);
                System.out.println("Issue : " + issue);
                System.out.println("Bill : " + bill);

                isValid = true;

            }
            if (typeOfVehicle == 2 && noOfTyres <= 3) {
                System.out.println("Enter your name :");
                String name = sc.next();
                System.out.println("Enter the name of the vehicle");
                String vehicleName = sc.next();
                String issue = "Tyre Problem";
                double bill = 400 * noOfTyres;

                System.out.println("Name of the owner : " + name);
                System.out.println("Name of the vehicle : " + vehicleName);
                System.out.println("Issue : " + issue);
                System.out.println("Bill : " + bill);

                isValid = true;
            }
            if (typeOfVehicle == 3 && noOfTyres <= 4) {
                System.out.println("Enter your name :");
                String name = sc.next();
                System.out.println("Enter the name of the vehicle");
                String vehicleName = sc.next();
                String issue = "Tyre Problem";
                double bill = 400 * noOfTyres;

                System.out.println("Name of the owner : " + name);
                System.out.println("Name of the vehicle : " + vehicleName);
                System.out.println("Issue : " + issue);
                System.out.println("Bill : " + bill);

                isValid = true;

            }

            if (!isValid) {
                System.out.println("Please select the valid no of tyres");
                return;
            }
        } else if (option == 2) {
            if (typeOfVehicle == 1) {
                System.out.println("Enter your name :");
                String name = sc.next();
                System.out.println("Enter the name of the vehicle");
                String vehicleName = sc.next();
                String issue = "Fuel Problem";
                double bill = 2000;

                System.out.println("Name of the owner : " + name);
                System.out.println("Name of the vehicle : " + vehicleName);
                System.out.println("Issue : " + issue);
                System.out.println("Bill : " + bill);

            }
            if (typeOfVehicle == 2) {
                System.out.println("Enter your name :");
                String name = sc.next();
                System.out.println("Enter the name of the vehicle");
                String vehicleName = sc.next();
                String issue = "Fuel Problem";
                double bill = 5000;

                System.out.println("Name of the owner : " + name);
                System.out.println("Name of the vehicle : " + vehicleName);
                System.out.println("Issue : " + issue);
                System.out.println("Bill : " + bill);

            }
            if (typeOfVehicle == 3) {
                System.out.println("Enter your name :");
                String name = sc.next();
                System.out.println("Enter the name of the vehicle");
                String vehicleName = sc.next();
                String issue = "Fuel Problem";
                double bill = 10000;

                System.out.println("Name of the owner : " + name);
                System.out.println("Name of the vehicle : " + vehicleName);
                System.out.println("Issue : " + issue);
                System.out.println("Bill : " + bill);

            }
        } else if (option == 3) {

            if (typeOfVehicle == 1) {
                System.out.println("Enter your name :");
                String name = sc.next();
                System.out.println("Enter the name of the vehicle");
                String vehicleName = sc.next();
                String issue = "Engine Problem";
                double bill = 5000;

                System.out.println("Name of the owner : " + name);
                System.out.println("Name of the vehicle : " + vehicleName);
                System.out.println("Issue : " + issue);
                System.out.println("Bill : " + bill);

            }
            if (typeOfVehicle == 2) {
                System.out.println("Enter your name :");
                String name = sc.next();
                System.out.println("Enter the name of the vehicle");
                String vehicleName = sc.next();
                String issue = "Engine Problem";
                double bill = 10000;

                System.out.println("Name of the owner : " + name);
                System.out.println("Name of the vehicle : " + vehicleName);
                System.out.println("Issue : " + issue);
                System.out.println("Bill : " + bill);

            }
            if (typeOfVehicle == 3) {
                System.out.println("Enter your name :");
                String name = sc.next();
                System.out.println("Enter the name of the vehicle");
                String vehicleName = sc.next();
                String issue = "Engine Problem";
                double bill = 20000;

                System.out.println("Name of the owner : " + name);
                System.out.println("Name of the vehicle : " + vehicleName);
                System.out.println("Issue : " + issue);
                System.out.println("Bill : " + bill);

            }

        } else if (option == 4) {
            System.out.println("Enter your name :");
            String name = sc.next();
            System.out.println("Enter the name of the vehicle");
            String vehicleName = sc.next();
            String issue = "General Service";
            double bill = 1000;

            System.out.println("Name of the owner : " + name);
            System.out.println("Name of the vehicle : " + vehicleName);
            System.out.println("Issue : " + issue);
            System.out.println("Bill : " + bill);
        }
    }

}