package it.unibs.pajc.windowCore.logic;

import java.util.HashMap;
import java.util.Map;

import it.unibs.pajc.windowCore.shared.*;

public class PlayerWindow {
	private Rect view;
	private int playerIndex;
	private double WMin, WMax, HMin, HMax;
	private double vU, vD, vL, vR;
	Map<Vector2, Double> velocita = new HashMap<>();
	
	
	
	public PlayerWindow(int playerIndex, Vector2 center) {
		this.playerIndex = playerIndex;
		this.view = Rect.fromCenter(center,
				VariableCollector.PLAYER_WINDOW_START_WIDTH,
				VariableCollector.PLAYER_WINDOW_START_HEIGHT);
		WMin = VariableCollector.PLAYER_WINDOW_MIN_WIDTH;
		WMax = VariableCollector.PLAYER_WINDOW_MAX_WIDTH;
		HMin = VariableCollector.PLAYER_WINDOW_MIN_HEIGHT;
		HMax = VariableCollector.PLAYER_WINDOW_MAX_HEIGHT;
		vU=0; vD=0; vL=0; vR=0;
		velocita.put(Vector2.UP, vU);
		velocita.put(Vector2.DOWN, vD);
		velocita.put(Vector2.LEFT, vL);
		velocita.put(Vector2.RIGHT, vR);
	}
	
	public Rect view() {return view;}
	
	
	private double xL() {return view.x();}
	private double xR() {return view.right();}
	private double yU() {return view.y();}
	private double yD() {return view.bottom();}
	
	
	public WindowView toWindowView() {return new WindowView(view, playerIndex);}
	
	public Vector2 clampShipPosition(Vector2 pos, double radius) {
		return view.clamp(pos, radius);
	}

	public void update(double dt, Vector2 ship) {
	    double right = moveWall(Vector2.RIGHT, dt);
	    double left  = moveWall(Vector2.LEFT, dt);
	    double up    = moveWall(Vector2.UP, dt);
	    double down  = moveWall(Vector2.DOWN, dt);

	    view = new Rect(left, up, right - left, down - up);
	}
	
	//x_nuova = target + (x − target) · e^(−k·dt)
	
	private double moveWall(Vector2 side, double dt) {
	    boolean orizzontale = side.equals(Vector2.UP) || side.equals(Vector2.DOWN);
	    double dimensione = orizzontale ? view.height() : view.width();
	    double minimo = orizzontale
	            ? VariableCollector.PLAYER_WINDOW_MIN_HEIGHT
	            : VariableCollector.PLAYER_WINDOW_MIN_WIDTH;

	    double pos;
	    if (side.equals(Vector2.UP)) pos = view.y();
	    else if (side.equals(Vector2.DOWN)) pos = view.bottom();
	    else if (side.equals(Vector2.LEFT)) pos = view.x();
	    else pos = view.right();

	    double v = velocita.get(side) - VariableCollector.WINDOW_EXPAND_DECEL * dt;
	    v = Math.max(v, VariableCollector.WINDOW_SHRINK_MAX_SPEED);
	    if (v < 0 && dimensione <= minimo) v = 0;
	    velocita.put(side, v);

	    double direzione = side.x() + side.y();
	    return pos + direzione * v * dt;
	}
	
	public void expand(Vector2 v, double amount) {
		velocita.put(v, amount * VariableCollector.WINDOW_EXPAND_SPEED_PER_HIT);
	}

	public Vector2 getBulletContactSide(Bullet b) {
		if (b.pos.x() + b.radius >= view.right()) return Vector2.RIGHT;
		if (b.pos.x() - b.radius <= view.x()) return Vector2.LEFT;
		if (b.pos.y() + b.radius >= view.bottom()) return Vector2.DOWN;
		if (b.pos.y() - b.radius <= view.y()) return Vector2.UP;
		return Vector2.ZERO;
	}

	public void clampToWorld(Rect worldBounds) {
		double right = view.right(), left = view.x(), up = view.y(), down = view.bottom();
		if (right > worldBounds.right()) {
			velocita.put(Vector2.RIGHT, 0.0);
			right = worldBounds.right();
		}
		if (left < worldBounds.x()) {
			velocita.put(Vector2.LEFT, 0.0);
			left = worldBounds.x();
		}
		if (up < worldBounds.y()) {
			velocita.put(Vector2.UP, 0.0);
			up = worldBounds.y();
		}
		if (down > worldBounds.bottom()) {
			velocita.put(Vector2.DOWN, 0.0);
			down = worldBounds.bottom();
		}
		view = new Rect(left, up, Math.abs(right - left), Math.abs(down - up));
	}
	
}
