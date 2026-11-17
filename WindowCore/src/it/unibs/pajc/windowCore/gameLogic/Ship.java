package it.unibs.pajc.windowCore.gameLogic;

import it.unibs.pajc.windowCore.*;
import it.unibs.pajc.windowCore.shared.EntityType;
import it.unibs.pajc.windowCore.shared.PlayerInput;
import it.unibs.pajc.windowCore.shared.Vector2;

public class Ship extends Entity{
	
	private final int playerIndex;
    private volatile PlayerInput input;
    private double cooldown;
	
	public Ship (int id, EntityType type, Vector2 pos, double radius, int player, PlayerInput input) {
		super(id, type, pos, radius);
		this.playerIndex = player;
		this.input= input;
	}

	@Override
	public void update(double dt) {
		// TODO Auto-generated method stub
		
	}
}
