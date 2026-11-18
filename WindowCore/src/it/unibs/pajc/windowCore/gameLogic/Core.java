package it.unibs.pajc.windowCore.gameLogic;

import it.unibs.pajc.windowCore.shared.EntityType;
import it.unibs.pajc.windowCore.shared.VariableCollector;
import it.unibs.pajc.windowCore.shared.Vector2;

public class Core extends Entity{
	private final int playerIndex;
	
	public Core (int id, Vector2 pos, int playerIndex) {
		super(id, EntityType.SHIP, pos, VariableCollector.SHIP_RADIUS);
		this.playerIndex = playerIndex;
	}

	@Override
	public void update(double dt) {
		// TODO Auto-generated method stub
		
	}
}
