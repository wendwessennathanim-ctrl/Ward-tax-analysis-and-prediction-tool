package assignment;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/**
 * Student Name: Nathanim Wubete
 * Student Number: 041193664
 * Course: CST8132 Object Oriented Programming
 * Program: CET-CS-Level 2
 * Lab Professor: Fedor Llitchev
 * Date: Mar 24, 2026
 */
public abstract class Analysis {

    /** A list of all the ward data */
    protected static List<Ward> wards = new ArrayList<>();
    /** Abstract method to run the given ward analysis*/
    protected abstract void runAnalysis(Scanner scanner);
/** Given the path of the directory containing that ward data, read and populate the wards list*/
    public static boolean read(String path) {
        wards.clear();

        try {
            Scanner wardScanner = new Scanner(new File(path + "Wards.csv"));
            wardScanner.nextLine();

            while (wardScanner.hasNextLine()) {
                String line = wardScanner.nextLine();
                String[] parts = line.split(",");
                Ward ward = new Ward(parts[1], parts[2], parts[3], parts[4]);
                wards.add(ward);
            }
            wardScanner.close();
            System.out.println(path + "Wards.csv successfully read");

        } catch (FileNotFoundException e) {
            System.out.println(path + "Wards.csv failed to read");
            return false;
        }

        try {
            Scanner taxScanner = new Scanner(new File(path + "Taxes.csv"));
            taxScanner.nextLine();

            while (taxScanner.hasNextLine()) {
                String line = taxScanner.nextLine();
                String[] parts = line.split(",");
                int wardNum = Integer.parseInt(parts[0]) - 1;
                int year = Integer.parseInt(parts[1]);
                double cva = Double.parseDouble(parts[2]);
                double munTax = Double.parseDouble(parts[3]);
                float percent = Float.parseFloat(parts[4]);

                Tax tax = new Tax(year, cva, munTax, percent);
                wards.get(wardNum).getTaxes().add(tax);
            }
            taxScanner.close();
            System.out.println(path + "Taxes.csv successfully read");
            return true;

        } catch (FileNotFoundException e) {
            System.out.println(path + "Taxes.csv failed to read");
            return false;
        }
    }
}