/*
 * File: NameSurfer.java
 * ---------------------
 * When it is finished, this program will implements the viewer for
 * the baby-name database described in the assignment handout.
 */

import acm.program.*;
import java.awt.event.*;
import javax.swing.*;

public class NameSurfer extends Program implements NameSurferConstants {
	
	private NameSurferGraph gr; // This is the graph to create graphic side of out project
	
	public NameSurferDataBase base; // This is a data base where we read a file and save all the information
	
	private JButton button; // This is a graph button
	
	private JButton bt; // This is a clear button
	
	private JTextField tx; // This is a text field

/* Method: init() */
/**
 * This method has the responsibility for reading in the data base
 * and initializing the interactors at the bottom of the window.
 */
	
	public void init() {
		base = new NameSurferDataBase(NAMES_DATA_FILE);
		gr = new NameSurferGraph();
		add(gr);
		createActionBar();
	    addActionListeners();
	}
    
	// This creates everything buttons, textField and label.
    private void createActionBar() {
    	JLabel label = new JLabel("Name");
		add(label, SOUTH);
		tx = new JTextField(20);
		tx.addActionListener(this);
		add(tx, SOUTH);
	    button = new JButton("Graph");
	    add(button, SOUTH);
	    bt = new JButton("Clear");
	    add(bt, SOUTH);
    }

/* Method: actionPerformed(e) */
/**
 * This class is responsible for detecting when the buttons are
 * clicked, so you will have to define a method to respond to
 * button actions.
 */
	public void actionPerformed(ActionEvent e) {
		boolean bl = checkIfItHasNonLetters(); 
		if ((e.getActionCommand().equals("Graph") || e.getSource() == tx ) && tx.getText().length() != 0 && bl) {
			String name = convertName();
			NameSurferEntry k = base.findEntry(name);
			gr.addEntry(k);
		} else if (e.getActionCommand().equals("Clear")){
			gr.clear();
		}
		gr.update();
	}
	
	/* 
	 * This checks if in our input we have things other than letters, and if we have
	 * did not draw the graph, because we know no name has 2,3 or % in it
	*/
	private boolean checkIfItHasNonLetters() {
		String s = tx.getText();
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (!(Character.isLetter(ch))) return false;
		}
		return true;
	}
	
	// If we put any string this will chance first letter to upper case and every else into lower one
	private String convertName() {
		String name = tx.getText().toLowerCase();
		String str = name.substring(0, 1);
    	str = str.toUpperCase();
    	String st = name.substring(1, name.length());
    	st = st.toLowerCase();
    	name = str + st;
    	return name;
	}
}