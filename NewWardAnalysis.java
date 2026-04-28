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
public class NewWardAnalysis extends Analysis {

    @Override
    public void runAnalysis(Scanner scanner) {
        System.out.println("New ward analysis");
        System.out.println("Rural");
        System.out.println("Suburban");
        System.out.println("Urban");
        System.out.print("What type of ward is this: ");
        String sectorType = scanner.nextLine().trim();

        /** collect all wards matching that sector */
        List<Point> taxPoints = new ArrayList<>();
        for (Ward w : wards) {
            if (w.getSectorEnglish().equalsIgnoreCase(sectorType)) {
            	/** For every tax record in that ward, it creates a new Point object.*/
                for (Tax t : w.getTaxes()) {
                    taxPoints.add(new Point(t.getCurrentValueAssessment(), t.getMunicipalTaxes()));
                }
            }
        }

        System.out.print("What is the estimated value assessment? ");
        double valueAssessment = Double.parseDouble(scanner.nextLine().trim());

        Regression taxReg = new Regression(taxPoints);
        double predicted = taxReg.predict(valueAssessment);
        /** returns how uncertain the trend line is, multiplied by the CVA to scale it.*/
        double stdErr = taxReg.slopeStdErr() * valueAssessment;

        System.out.println("------------------------------------------------");
        System.out.printf("The %s value assessment of $%,.2f, the municipal taxes would be between $%,.2f and $%,.2f%n",
            sectorType.toLowerCase(), valueAssessment, predicted - stdErr, predicted + stdErr);
        System.out.println("------------------------------------------------");
    }
}