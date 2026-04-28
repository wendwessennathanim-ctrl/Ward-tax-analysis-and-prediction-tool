package assignment;

import java.util.List;
import java.util.ArrayList;
/**
 * Student Name: Nathanim Wubete
 * Student Number: 041193664
 * Course: CST8132 Object Oriented Programming
 * Program: CET-CS-Level 2
 * Lab Professor: Fedor Llitchev
 * Date: Mar 24, 2026
 */
/** Class containing the ward file data */
public class Ward {
	/**  The English name of the ward */
	private final String nameEnglish;
	/** The French name of the ward */
	private final String nameFrench;
	/** The English name of the ward type */
	private final String sectorEnglish;
	/** The French name of the ward type */
	private final String sectorFrench;
	/** The list of the tax information of the ward */
	private final List<Tax> taxes;
	

	/** Constructor to populate the instance variables */
	public Ward(String nameEnglish, String nameFrench, String sectorEnglish, String sectorFrench) {
	
	this.nameEnglish = nameEnglish;
	this.nameFrench = nameFrench;
	this.sectorEnglish = sectorEnglish;
	this.sectorFrench = sectorFrench;
	this.taxes = new ArrayList<>();
	}

	/**  The English ward name getter */
	public String getNameEnglish() {
		return nameEnglish;
	}

	/** The French ward name getter */
	public String getNameFrench() {
		return nameFrench;
	}

	/** The English ward type getter */
	public String getSectorEnglish() {
		return sectorEnglish;
	}

	/** The French ward type getter */
	public String getSectorFrench() {
		return sectorFrench;
	}

	/** The tax list getter */
	public List<Tax> getTaxes() {
		return taxes;
	}
	
}
	
	
