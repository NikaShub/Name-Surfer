import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;



/*
 * File: NameSurferDataBase.java
 * -----------------------------
 * This class keeps track of the complete database of names.
 * The constructor reads in the database from a file, and
 * the only public method makes it possible to look up a
 * name and get back the corresponding NameSurferEntry.
 * Names are matched independent of case, so that "Eric"
 * and "ERIC" are the same names.
 */

public class NameSurferDataBase implements NameSurferConstants {
	// This map saves every information we get from the file
	private HashMap<String, NameSurferEntry> mp = new HashMap<String, NameSurferEntry>();
	
/* Constructor: NameSurferDataBase(filename) */
/**
 * Creates a new NameSurferDataBase and initializes it using the
 * data in the specified file.  The constructor throws an error
 * exception if the requested file does not exist or if an error
 * occurs as the file is being read.
 */
	public NameSurferDataBase(String filename) {
		try {
			BufferedReader bf = new BufferedReader(new FileReader(filename));
			while (true) {
				String s = bf.readLine();
				if (s == null) break;
				NameSurferEntry n = new NameSurferEntry(s);
				String nm = n.getName();
				mp.put(nm, n);
			}
			bf.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
/* Method: findEntry(name) */
/**
 * Returns the NameSurferEntry associated with this name, if one
 * exists.  If the name does not appear in the database, this
 * method returns null.
 */
	public NameSurferEntry findEntry(String name) {
		if ( mp.get(name) == null) {
			String s = name + " 0 0 0 0 0 0 0 0 0 0 0 ";
			NameSurferEntry n = new NameSurferEntry(s);
			return n;
		}
		return mp.get(name);
	}
}

