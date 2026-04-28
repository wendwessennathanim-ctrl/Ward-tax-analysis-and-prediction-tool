package assignment;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 * Student Name: Nathanim Wubete
 * Student Number: 041193664
 * Course: CST8132 Object Oriented Programming
 * Program: CET-CS-Level 2
 * Lab Professor: Fedor Llitchev
 * Date: Mar 24, 2026
 */
public class ExistingWardAnalysis extends Analysis {

		 @Override
		 public void runAnalysis(Scanner scanner) {
		     System.out.println("Existing ward analysis");
		     
		     // print all wards
		     for (int i = 0; i < wards.size(); i++) {
		         System.out.println((i + 1) + ": " + wards.get(i).getNameEnglish());
		     }
		     
		     /** user picks a ward */
		     System.out.print("Which ward are you analysing? ");
		     int wardNum = Integer.parseInt(scanner.nextLine().trim()) - 1;
		     Ward ward = wards.get(wardNum);
		     
		     /** user picks a year */
		     System.out.print("What year do you want to forecast? ");
		     int year = Integer.parseInt(scanner.nextLine().trim());
		     
		  /** Build 3 lists of points (year -> value) */
		     List<Point> cvaPoints = new ArrayList<>();
		     List<Point> taxPoints = new ArrayList<>();
		     List<Point> percentPoints = new ArrayList<>();

		     for (Tax t : ward.getTaxes()) {
		         cvaPoints.add(new Point(t.getYear(), t.getCurrentValueAssessment()));
		         taxPoints.add(new Point(t.getYear(), t.getMunicipalTaxes()));
		         percentPoints.add(new Point(t.getYear(), t.getPercentOfTotal()));
		     }

		     /** Create 3 regression objects */
		     Regression cvaReg = new Regression(cvaPoints);
		     Regression taxReg = new Regression(taxPoints);
		     Regression percentReg = new Regression(percentPoints);

		     /** Uses each regression's trend line to estimate the value at the target year. */
		     double predictedCVA = cvaReg.predict(year);
		     double predictedTax = taxReg.predict(year);
		     double predictedPercent = percentReg.predict(year);

		     /** Print results */
		     System.out.println("------------------------------------------------");
		     System.out.printf("For the year %d the predicted values of %s ward are:%n", year, ward.getNameEnglish());
		     System.out.printf("Value Assessment: $ %,.2f%n", predictedCVA);
		     System.out.printf("Municipal Tax: $ %,.2f%n", predictedTax);
		     System.out.printf("Percent of total: %.2f%%%n", predictedPercent);
		     System.out.println("------------------------------------------------");
		 }
}
