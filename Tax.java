package assignment;
/**
 * Student Name: Nathanim Wubete
 * Student Number: 041193664
 * Course: CST8132 Object Oriented Programming
 * Program: CET-CS-Level 2
 * Lab Professor: Fedor Llitchev
 * Date: Mar 24, 2026
 */

/**
 * Represents the tax information for a ward for a specific year.
 */

public class Tax {
	/** The year of the tax data */
	private final int year;
    /** The current value assessment of the ward */
	private final double currentValueAssessment;
	/** The municipal taxes of the ward */
	private final double municipalTaxes;
	/** The percentage of total taxes */
	private final float percentOfTotal;
	
	 /** Constructor to populate the instance variables */
	public Tax(int year, double currentValueAssessment, double municipalTaxes, float percentOfTotal) {
	    this.year = year;
	    this.currentValueAssessment = currentValueAssessment;
	    this.municipalTaxes = municipalTaxes;
	    this.percentOfTotal = percentOfTotal;
	}
	/** The year getter */
	public int getYear() {
		return year;
	}
	
	/** The value assessment getter */
	public double getCurrentValueAssessment() {
		return currentValueAssessment;
	}
	
	/** The municipal taxes getter */
	public double getMunicipalTaxes() {
		return municipalTaxes;
	}

	/** The percentage of total taxes getter */
	public float getPercentOfTotal() {
		return percentOfTotal;
	}
	
	
	

}
