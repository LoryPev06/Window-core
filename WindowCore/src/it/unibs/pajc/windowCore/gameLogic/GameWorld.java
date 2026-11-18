package it.unibs.pajc.windowCore.gameLogic;

import it.unibs.pajc.windowCore.*;
import it.unibs.pajc.windowCore.shared.Rect;
import it.unibs.pajc.windowCore.shared.VariableCollector;
import it.unibs.pajc.windowCore.shared.Vector2;

public class GameWorld {
	private int worldWidth, worldHeight, idCounter;
	private int playerCount;
	private Vector2[] playerPosition, corePosition;
	private Ship[] ships;
	private Core[] cores;
	private Rect bounds;
	
	
	
	public GameWorld(int players) {
		playerCount = players;
		setup();
	}
	
	private void setup() {
		worldWidth = VariableCollector.WORLD_WIDTH;
		worldHeight = VariableCollector.WORLD_HEIGHT;
		idCounter = 1;
		ships = new Ship[playerCount];
		cores = new Core[playerCount];
		for (int i=0; i<playerCount; i++) {
			playerPosition[i] = VariableCollector.shipStart(playerCount, i);
			corePosition[i] = VariableCollector.coreStart(playerCount, i);
			ships[i] = new Ship(idCounter, VariableCollector.shipStart(playerCount, i), i);
			idCounter++;
			cores[i] = new Core(idCounter, VariableCollector.coreStart(playerCount, i), i);
			idCounter++;
		}
	}
	
	
}
