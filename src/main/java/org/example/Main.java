package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[]args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int number;
        do {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Borrow Item");
            System.out.println("3. Return Item");
            System.out.println("4. List Catalog");
            System.out.println("5. Print Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");


            System.out.print("Enter your choice: ");
            number = sc.nextInt();
            sc.nextLine();

            switch (number) {
                case 1:
                    System.out.println("Choose Item Type:");
                    System.out.println("1. Book");
                    System.out.println("2. Magazine");
                    System.out.println("3. DVD");

                    int type = sc.nextInt();
                    sc.nextLine();
                    break;
                case 2:
                    System.out.print("Enter Member ID: ");
                    String memberId = sc.nextLine();

                    System.out.print("Enter Item ID: ");
                    String itemId = sc.nextLine();

                    try {
                        library.borrowItem(memberId, itemId);
                        System.out.println("Item borrowed successfully!");
                    } catch (LibraryException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.print("Enter Member ID: ");
                    String returnMemberId = sc.nextLine();

                    System.out.print("Enter Item ID: ");
                    String returnItemId = sc.nextLine();

                    try {
                        library.returnItem(returnMemberId, returnItemId);
                        System.out.println("Item returned successfully!");
                    } catch (LibraryException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    library.listCatalog();
                    break;
                case 5:
                    library.printReport();
                    break;
                case 6:
                    System.out.println("Thanks for using our system!");
                default:
                    System.out.println("Invalid input1");


            }
        }
            while (number != 6) ;
            sc.close();



    }}

