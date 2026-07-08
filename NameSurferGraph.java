/*
 * File: NameSurferGraph.java
 * ---------------------------
 * This class represents the canvas on which the graph of
 * names is drawn. This class is responsible for updating
 * (redrawing) the graphs whenever the list of entries changes or the window is resized.
 */

import acm.graphics.*;
import java.awt.event.*;
import java.util.*;
import java.awt.*;

public class NameSurferGraph extends GCanvas
	implements NameSurferConstants, ComponentListener {
	
	private ArrayList<NameSurferEntry> ar = new ArrayList<NameSurferEntry>(); // This creates a list where we put each graphs
	
	/**
	* Creates a new NameSurferGraph object that displays the data.
	*/
	public NameSurferGraph() {
		addComponentListener(this);
	}
	
	/**
	* Clears the list of name surfer entries stored inside this class.
	*/
	public void clear() {
		ar.clear();
	}
	
	/* Method: addEntry(entry) */
	/**
	* Adds a new NameSurferEntry to the list of entries on the display.
	* Note that this method does not actually draw the graph, but
	* simply stores the entry; the graph is drawn by calling update.
	*/
	public void addEntry(NameSurferEntry entry) {
		ar.add(entry);
	}
	
	/**
	* Updates the display image by deleting all the graphical objects
	* from the canvas and then reassembling the display according to
	* the list of entries. Your application must call update after
	* calling either clear or addEntry; update is also called whenever
	* the size of the canvas changes.
	*/
	public void update() {////////////////////////////////////////////////////////////////////////////////////////////////////nomeriiiiiiiii
		removeAll();
		createLines();
		addGraph();
		createLabels();
	}
	
	// This creates each names graphs
	private void addGraph() {
		double distance = (getHeight() - GRAPH_MARGIN_SIZE) - GRAPH_MARGIN_SIZE;
		double x = distance / 1000;
		for (int i = 0; i < ar.size(); i++){
			NameSurferEntry gr = ar.get(i);
			for (int j = 0; j < NDECADES - 1; j++) {
				double x1 = (getWidth() / 11) * j;
				double x2 = x1 + getWidth() / 11;
				double y1 = getY1(gr, j, x);
				double y2 = getY2(gr, j, x);
				createGraph(x1, y1, gr, j, i, x2, y2);
			}
			createLastLabel(gr, i, x);
		}
	}
	
	// This creates graphs with its labels
	private void createGraph(double x1, double y1, NameSurferEntry gr, int j, int i, double x2, double y2) {
		createLabel(x1, y1, gr, j, i);
		GLine line = new GLine(x1, y1, x2, y2);
		Color clr = getClr(i);
		line.setColor(clr);
		add(line);
	}
	
	// This calculates y2 for us
	private double getY2(NameSurferEntry gr, int j, double x) {
		if (gr.getRank(j+1) == 0) {
			return getHeight() - GRAPH_MARGIN_SIZE;
		}
		return GRAPH_MARGIN_SIZE + gr.getRank(j+1) * x;
	}
	
	// This calculates y1 for us
	private double getY1(NameSurferEntry gr, int j, double x) {
		if (gr.getRank(j) == 0) {
			return getHeight() - GRAPH_MARGIN_SIZE;
		}
		return GRAPH_MARGIN_SIZE + gr.getRank(j) * x;
	}
	
	// This creates last label
	private void createLastLabel(NameSurferEntry gr, int i, double x) {
		double x1 = (getWidth() / 11) * 10;
		double y1;
		if (gr.getRank(10) == 0) {
			y1 = getHeight() - GRAPH_MARGIN_SIZE;
		} else {
			y1 = GRAPH_MARGIN_SIZE + gr.getRank(10) * x;
		}
		createLabel(x1, y1, gr, 10, i);
	}
	
	// This creates labels
	private void createLabel(double x1, double y1, NameSurferEntry gr, int j, int i) {
		String name = gr.getName();
		int num = gr.getRank(j);
		String decade = "";
		if ( num == 0 ) {
			decade = "*";
		} else {
			decade = num + "";
		}
		String s = name + " " + decade;
		GLabel label = new GLabel(s);
		label.setColor(getClr(i));
		add(label, x1 + STATICS_LABELS_OFFSET, y1 - STATICS_LABELS_OFFSET);
	}

	// This indicates the color of graphs and labels
	private Color getClr(int i) {
		if (i % 4 == 0) {
			return Color.BLACK;
		} else if (i % 4 == 1) {
			return Color.RED;
		} else if (i % 4 == 2) {
			return Color.BLUE;
		}
		return Color.YELLOW;
	}

	// This creates decade labels
	private void createLabels() {
		for (int i = 0; i < NDECADES; i++) {
			int years = 1900 + 10 * i;
			String s = "" + years;
			double x = i * getWidth() / 11;
			double y = getHeight() - LABEL_OFFSET;
			
			GLabel label = new GLabel(s);
			add(label, x, y);
		}
	}

	// This creates lines
	private void createLines() {
		createVertical();
		createHorizontal();
	}

	// This creates horizontal lines
	private void createHorizontal() {
		drawUpperHorizontalLine();
		drawLowerHorizontalLine();
	}

	// This draws lower horizontal line
	private void drawLowerHorizontalLine() {
		double x1 = 0;
		double y1 = getHeight() - GRAPH_MARGIN_SIZE;
		double x2 = getWidth();
		double y2 = getHeight() - GRAPH_MARGIN_SIZE;
		
		GLine line = new GLine(x1, y1, x2, y2);
		add(line);
	}

	// This draws upper horizontal line
	private void drawUpperHorizontalLine() {
		double x1 = 0;
		double y1 = GRAPH_MARGIN_SIZE;
		double x2 = getWidth();
		double y2 = GRAPH_MARGIN_SIZE;
		
		GLine line = new GLine(x1, y1, x2, y2);
		add(line);
	}

	// This draws vertical lines
	private void createVertical() {
		for (int i = 0; i < 10; i++) {
			double x1 = (getWidth() / 11) + i * getWidth() / 11;
			double y1 = 0;
			double x2 = x1;
			double y2 = getHeight();
			
			GLine line = new GLine(x1, y1, x2, y2);
			add(line);
		}
	}
	
	/* Implementation of the ComponentListener interface */
	public void componentHidden(ComponentEvent e) { }
	public void componentMoved(ComponentEvent e) { }
	public void componentResized(ComponentEvent e) { 
		update();
	}
	public void componentShown(ComponentEvent e) { }
}