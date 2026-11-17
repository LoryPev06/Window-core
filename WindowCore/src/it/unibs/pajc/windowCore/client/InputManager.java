package it.unibs.pajc.windowCore.client;

import java.awt.*;
import java.awt.event.*;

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
	private final ViewportMapper mapper;
	private boolean up, down, left, right, shooting;
	InputMap inputMap;
	ActionMap actionMap;
	Point lastPointer;
	
	
	public InputManager(JComponent component, ViewportMapper mapper) {
		this.component = component;
		this.mapper = mapper;
		inputMap = component.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
		actionMap = component.getActionMap();
		lastPointer = new Point(0, 0);
		bindKey(KeyEvent.VK_A, () -> left = true, () -> left = false);
		bindKey(KeyEvent.VK_D, () -> right = true, () -> right = false);
		bindKey(KeyEvent.VK_W, () -> up = true, () -> up = false);
		bindKey(KeyEvent.VK_S, () -> down = true, () -> down = false);
		
		MouseAdapter ma = new MouseAdapter() {
		    @Override public void mousePressed(MouseEvent e)  { if (SwingUtilities.isLeftMouseButton(e)) shooting = true; }
		    @Override public void mouseReleased(MouseEvent e) { if (SwingUtilities.isLeftMouseButton(e)) shooting = false; }
		};
		component.addMouseListener(ma);		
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
		Vector2 aim = mapper.screenToWorld(getMousePosition());
		return new PlayerInput(move, aim, shooting);
	}
	
	protected Point getMousePosition() {
		PointerInfo info = MouseInfo.getPointerInfo();   // può restituire null
	    if (info != null) lastPointer = info.getLocation();
	    return lastPointer; 
	}
	
}
