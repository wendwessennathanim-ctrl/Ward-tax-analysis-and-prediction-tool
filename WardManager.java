package assignment;
import java.util.Scanner;
/**
 * Student Name: Nathanim Wubete
 * Student Number: 041193664
 * Course: CST8132 Object Oriented Programming
 * Program: CET-CS-Level 2
 * Lab Professor: Fedor Llitchev
 * Date: Mar 24, 2026
 */

public class WardManager {
	
	 private Analysis analysis = null;
	 public void menu() {
		    Scanner scanner = new Scanner(System.in);
		    String choice = "";
		    
		    while (!choice.equalsIgnoreCase("Q")) {
		        System.out.println("\nMain menu");
		        System.out.println("(R)ead file");
		        System.out.println("(C)hange analysis type");
		        System.out.println("(A)nalyse");
		        System.out.println("(Q)uit");
		        System.out.print("Select action: ");
		        
		        choice = scanner.nextLine().trim();
		        
		        switch (choice.toUpperCase()) {
		            case "R":
		                Analysis.read("C:\\Users\\Nati\\Downloads\\");
		               
		                break;
		            case "C":
		                change(scanner);
		                break;
		            case "A":
		                analyses(scanner);
		                break;
		            case "Q":
		                break;
		            default:
		                System.out.println("Invalid option");
		        }
		    }
		    scanner.close();
		}
	 private boolean change(Scanner scanner) {
		 System.out.println("Analysis type:");
		    System.out.println("1: Forecast existing ward data");
		    System.out.println("2: Predict new ward municipal taxes");
		    System.out.println("0: Do not change analysis type");
		    System.out.print("Please select analysis type: ");
		    
		    String input = scanner.nextLine().trim();
		    
		    switch (input) {
		        case "1":
		            analysis = new ExistingWardAnalysis();
		            return true;
		        case "2":
		            analysis = new NewWardAnalysis();
		            return true;
		        case "0":
		            return false;
		        default:
		            System.out.println("Invalid option");
		            return change(scanner); // ask again
		    }
		}

		private void analyses(Scanner scanner) {
		    if (analysis == null) {
		        System.out.println("No analysis type selected");
		        return;
		    }
		    if (Analysis.wards.isEmpty()) {
		        System.out.println("No data has been read");
		        return;
		    }
		    analysis.runAnalysis(scanner);
		}
}
