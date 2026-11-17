package it.unibs.pajc.windowCore.gameLogic;

import it.unibs.pajc.windowCore.*;
import it.unibs.pajc.windowCore.shared.VariableCollector;
import it.unibs.pajc.windowCore.shared.Vector2;

public class gameWorld {
	private int worldWidth, worldHeight;
	private int playerCount;
	private Vector2[] playerPosition, corePosition;
	
	
	public gameWorld(int players) {
		playerCount = players;
		setup();
	}
	
	private void setup() {
		worldWidth = VariableCollector.WORLD_WIDTH;
		worldHeight = VariableCollector.WORLD_HEIGHT;
		playerPosition = new Vector2[playerCount];
		corePosition = new Vector2[playerCount];
		for (int i=0; i<playerCount; i++) {
			playerPosition[i] = VariableCollector.shipStart(playerCount, i);
			corePosition[i] = VariableCollector.coreStart(playerCount, i);
		}
	}
	
	
}
