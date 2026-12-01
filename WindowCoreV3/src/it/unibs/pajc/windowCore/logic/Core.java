package it.unibs.pajc.windowCore.logic;

import it.unibs.pajc.windowCore.shared.*;


public class Core extends Entity{
	private final int playerIndex;
	
	public Core (int id, Vector2 pos, int playerIndex) {
		super(id, EntityView.EntityType.CORE, pos, VariableCollector.CORE_RADIUS);
		this.playerIndex = playerIndex;
	}

	@Override
	public void update(double dt) {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	protected int owner() {
		return playerIndex;
	}
}
