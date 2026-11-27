package it.unibs.pajc.windowCore.gameLogic;

import it.unibs.pajc.windowCore.shared.PlayerInput;

import java.util.ArrayList;
import java.util.List;

import it.unibs.pajc.windowCore.shared.EntityView;
import it.unibs.pajc.windowCore.shared.Rect;
import it.unibs.pajc.windowCore.shared.VariableCollector;
import it.unibs.pajc.windowCore.shared.Vector2;

public class GameWorld {
	private int idCounter;
	private int playerCount;
	private Ship[] ships;
	private Core[] cores;
	private Rect[] playerWindows;
	private Rect worldBounds;
	
	
	
	public GameWorld(int players) {
		playerCount = players;
		setup();
	}
	
	private void setup() {
		this.worldBounds = new Rect(0, 0, VariableCollector.WORLD_WIDTH, VariableCollector.WORLD_HEIGHT);
		idCounter = 1;
		ships = new Ship[playerCount];
		cores = new Core[playerCount];
		playerWindows = new Rect[playerCount];
		for (int i=0; i<playerCount; i++) {
			ships[i] = new Ship(idCounter, VariableCollector.shipStart(playerCount, i), i);
			idCounter++;
			cores[i] = new Core(idCounter, VariableCollector.coreStart(playerCount, i), i);
			idCounter++;
			playerWindows[i] = Rect.fromCenter(VariableCollector.shipStart(playerCount, i), VariableCollector.PLAYER_WINDOW_START_WIDTH, VariableCollector.PLAYER_WINDOW_START_HEIGHT);
		}
	}
	
	public void update(double dt) {
		for (int i=0; i<playerCount; i++) {
			Ship tmp = ships[i];
			Rect win = playerWindows[i];
			tmp.update(dt);
			Vector2 before = tmp.pos;
			Vector2 after  = win.clamp(before, VariableCollector.SHIP_RADIUS);
			tmp.setPosition(after);
			tmp.wallCollisionCheck(before.x != after.x, before.y != after.y);
		}
	}
	
	public void setInput(int playerIndex, PlayerInput in) {
		ships[playerIndex].setInput(in);
	}
	
	public Rect getPlayerWindow(int i) { return playerWindows[i]; }
	
	public List<EntityView> getViews (){
		ArrayList<EntityView> viewList = new ArrayList<>();
		for (int i=0; i<playerCount; i++) {
			viewList.add(ships[i].toView());
			viewList.add(cores[i].toView());
		}
		return viewList;
	}
	
	
	
}
