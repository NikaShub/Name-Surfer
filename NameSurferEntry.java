/*
 * File: NameSurferEntry.java
 * --------------------------
 * This class represents a single entry in the database.  Each
 * NameSurferEntry contains a name and a list giving the popularity
 * of that name for each decade stretching back to 1900.
 */

import acm.util.*;
import java.util.*;

public class NameSurferEntry implements NameSurferConstants {
	
	private String name = ""; // This saves the name which is entered in NameSurferEntry
	private int[] decades = new int[NDECADES]; // This saves rankings in each decades
	
/* Constructor: NameSurferEntry(line) */
/**
 * Creates a new NameSurferEntry from a data line as it appears
 * in the data file.  Each line begins with the name, which is
 * followed by integers giving the rank of that name for each
 * decade.
 */
	public NameSurferEntry(String line) {
		String s = ""; // This saves int which is in string before parsing
		boolean bl = false; // This indicates when to parse int
		int j = 0; // This indicates where to put parsed int
		for (int i = 0; i < line.length(); i++) {
			char ch = line.charAt(i);
			if (Character.isLetter(ch)) {
				name += ch;
			} else if (Character.isDigit(ch)) {
				s += ch;
				bl = true;
			} else if (bl){
				decades[j] = Integer.parseInt(s);
				s = "";
				j++; 
				bl = false;
			} 
		}
		if (!(s.equals(""))) {
			decades[j] = Integer.parseInt(s);
		}
	}

/* Method: getName() */
/**
 * Returns the name associated with this entry.
 */
	public String getName() {
		return name;
	}

/* Method: getRank(decade) */
/**
 * Returns the rank associated with an entry for a particular
 * decade.  The decade value is an integer indicating how many
 * decades have passed since the first year in the database,
 * which is given by the constant START_DECADE.  If a name does
 * not appear in a decade, the rank value is 0.
 */
	public int getRank(int decade) {
		return decades[decade];
	}

/* Method: toString() */
/**
 * Returns a string that makes it easy to see the value of a
 * NameSurferEntry.
 */
	public String toString() {
		String fullS = name + " [";
		for (int i = 0; i < NDECADES; i++) {
			fullS += decades[i] + " "; 
		}
		fullS += "]";
		return fullS;
	}
}