package it.unibs.pajc.windowCore.client;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;

import it.unibs.pajc.windowCore.shared.PlayerInput;
import it.unibs.pajc.windowCore.shared.Vector2;

public class InputManager {
	private final JComponent component; //pannello
	private boolean up, down, left, right, shooting;
	private Vector2 mousePosition;
	InputMap inputMap;
	ActionMap actionMap;
	
	
	public InputManager(JComponent c) {
		component = c;
		inputMap = component.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
		actionMap = component.getActionMap();
		mousePosition = Vector2.ZERO;
		
		bindKey(KeyEvent.VK_A, () -> left = true, () -> left = false);
		bindKey(KeyEvent.VK_D, () -> right = true, () -> right = false);
		bindKey(KeyEvent.VK_W, () -> up = true, () -> up = false);
		bindKey(KeyEvent.VK_S, () -> down = true, () -> down = false);
		
		MouseAdapter ma = new MouseAdapter() {
		    @Override public void mousePressed(MouseEvent e)  { if (SwingUtilities.isLeftMouseButton(e)) shooting = true; }
		    @Override public void mouseReleased(MouseEvent e) { if (SwingUtilities.isLeftMouseButton(e)) shooting = false; }
		    @Override public void mouseMoved(MouseEvent e)    { mousePosition = new Vector2(e.getX(), e.getY()); }
		    @Override public void mouseDragged(MouseEvent e)  { mousePosition = new Vector2(e.getX(), e.getY()); }
		};
		component.addMouseListener(ma);
		component.addMouseMotionListener(ma);
		
	}
	
	private void bindKey(int keyCode, Runnable onPress, Runnable onRelease) {
	    InputMap im = component.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
	    ActionMap am = component.getActionMap();
	    im.put(KeyStroke.getKeyStroke(keyCode, 0, false), "p" + keyCode);
	    im.put(KeyStroke.getKeyStroke(keyCode, 0, true),  "r" + keyCode);
	    am.put("p" + keyCode, new AbstractAction() {
	        @Override public void actionPerformed(ActionEvent e) { onPress.run(); }
	    });
	    am.put("r" + keyCode, new AbstractAction() {
	        @Override public void actionPerformed(ActionEvent e) { onRelease.run(); }
	    });
	}
	
	public PlayerInput getInput() {
		Vector2 move = Vector2.ZERO;
		if (up) move = move.add(Vector2.UP);
		if (down) move = move.add(Vector2.DOWN);
		if (left) move = move.add(Vector2.LEFT);
		if (right) move = move.add(Vector2.RIGHT);
		move = move.direction();
		return new PlayerInput(move, mousePosition, shooting);
	}
	
}
