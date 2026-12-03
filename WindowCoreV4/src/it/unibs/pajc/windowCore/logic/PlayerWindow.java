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
	    double targetR = Math.max(ship.x() + WMin / 2, xL() + WMin);
	    double targetL = Math.min(ship.x() - WMin / 2, xR() - WMin);
	    double targetU = Math.min(ship.y() - HMin / 2, yD() - HMin);
	    double targetD = Math.max(ship.y() + HMin / 2, yU() + HMin);

	    double right = moveWall(Vector2.RIGHT, xR(), targetR, dt);
	    double left  = moveWall(Vector2.LEFT,  xL(), targetL, dt);
	    double up    = moveWall(Vector2.UP,    yU(), targetU, dt);
	    double down  = moveWall(Vector2.DOWN,  yD(), targetD, dt);

	    view = new Rect(left, up, right - left, down - up);
	}
	
	//x_nuova = target + (x − target) · e^(−k·dt)
	
	private double moveWall(Vector2 side, double pos, double target, double dt) {
	    double dir = side.x() + side.y();
	    double vel = this.velocita.get(side);
	    boolean expanding = vel > 0;
	    boolean overshoot = dir * (pos - target) > 0;

	    if (expanding) {
	        double newVel = Math.max(0, vel - VariableCollector.WINDOW_EXPAND_DECEL * dt);
	        this.velocita.put(side, newVel);
	        return pos + dir * vel * dt;
	    }

	    if (overshoot) {
	        double k = VariableCollector.WINDOW_SHRINK_RATE;
	        return target + (pos - target) * Math.exp(-k * dt);
	    }

	    return pos;
	}
	
	public void expand (Vector2 dir) {
		if (dir.x() > 0) hit(Vector2.RIGHT, dir.x());
		else hit (Vector2.LEFT, -dir.x());
		if (dir.y() > 0) hit(Vector2.DOWN, dir.y());
		else hit(Vector2.UP, -dir.y());
	}
	
	private void hit(Vector2 v, double amount) {
		velocita.put(v, amount * VariableCollector.WINDOW_EXPAND_PER_HIT);
	}
	
}
