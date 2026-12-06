package it.unibs.pajc.windowCore.client;

import java.awt.Component;
import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.Timer;

import it.unibs.pajc.windowCore.client.Keyboard;
import it.unibs.pajc.windowCore.client.PnlWindow;
import it.unibs.pajc.windowCore.logic.*;
import it.unibs.pajc.windowCore.shared.PlayerInput;
import it.unibs.pajc.windowCore.shared.Vector2;

public class LocalController implements Controller, MouseListener, MouseMotionListener{

	private final AbstractPnlWindow view;
	private final Keyboard keyboard;
	private Point mousePosition;
	private boolean shooting;
	private long ultimo;
	
	public LocalController(AbstractPnlWindow v) {
		this.view = v;
		this.keyboard = new Keyboard(view);
		view.addMouseListener(this);
		view.addMouseMotionListener(this);
		this.mousePosition = new Point(0, 0);
	}

	@Override
	public void avvia() { //
		//ultimo = System.nanoTime();
		//timer.start();
	}

	@Override
	public void ferma() {
		//timer.stop();
	}
	
	public PlayerInput getPlayerInput() {
		Vector2 dir = keyboard.premuto(KeyEvent.VK_W, KeyEvent.VK_UP) ? Vector2.UP : Vector2.ZERO;
		dir = dir.add(keyboard.premuto(KeyEvent.VK_A, KeyEvent.VK_LEFT) ? Vector2.LEFT : Vector2.ZERO);
		dir = dir.add(keyboard.premuto(KeyEvent.VK_S, KeyEvent.VK_DOWN) ? Vector2.DOWN : Vector2.ZERO);
		dir = dir.add(keyboard.premuto(KeyEvent.VK_D, KeyEvent.VK_RIGHT) ? Vector2.RIGHT : Vector2.ZERO);
		
		Vector2 aim = view.screenToWorld(mousePosition);
		
		return new PlayerInput(dir, aim, shooting);
	}
	
	private void onMouseMoved(MouseEvent e) {mousePosition = e.getPoint();}

	@Override
	public void mouseDragged(MouseEvent e) {onMouseMoved(e);}

	@Override
	public void mouseMoved(MouseEvent e) {onMouseMoved(e);}

	@Override
	public void mouseClicked(MouseEvent e) {}

	@Override
	public void mousePressed(MouseEvent e) {shooting = true;}

	@Override
	public void mouseReleased(MouseEvent e) {shooting = false;}

	@Override
	public void mouseEntered(MouseEvent e) {}

	@Override
	public void mouseExited(MouseEvent e) {}
	
	

}
