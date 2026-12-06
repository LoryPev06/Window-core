package it.unibs.pajc.windowCore.client;

import java.awt.Component;
import java.awt.Point;
import java.awt.event.*;
import java.util.HashSet;
import java.util.Set;

import javax.swing.JComponent;

import it.unibs.pajc.windowCore.shared.Vector2;
import it.unibs.pajc.windowCore.logic.*;

public class Keyboard {

	private final Set<Integer> premuti = new HashSet<>();
	private AbstractPnlWindow view;
	
	public Keyboard (AbstractPnlWindow view2) {
		view = view2;
		view.setFocusable(true);
		view.addKeyListener(new KeyAdapter() {
			@Override public void keyPressed(KeyEvent e) {premuti.add(e.getKeyCode());}
			@Override public void keyReleased(KeyEvent e) {premuti.remove(e.getKeyCode());}
		});
		
		view.addFocusListener(new FocusAdapter() {
			@Override public void focusLost(FocusEvent e) { premuti.clear();}
		});
		
	}
	
	protected boolean premuto (int... tasti) {
		for (int tasto: tasti) {
			if (premuti.contains(tasto)) return true;
		}
		return false;
	}

	
}
