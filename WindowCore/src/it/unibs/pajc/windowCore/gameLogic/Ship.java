package it.unibs.pajc.windowCore.gameLogic;

import it.unibs.pajc.windowCore.*;
import it.unibs.pajc.windowCore.shared.EntityType;
import it.unibs.pajc.windowCore.shared.PlayerInput;
import it.unibs.pajc.windowCore.shared.VariableCollector;
import it.unibs.pajc.windowCore.shared.Vector2;

public class Ship extends Entity{
	
	private final int playerIndex;
    private volatile PlayerInput input;
    private double cooldown;
    private Vector2 velocity;
    private double rotation;
	
	public Ship (int id, Vector2 pos, int playerIndex) {
		super(id, EntityType.SHIP, pos, VariableCollector.SHIP_RADIUS);
		this.playerIndex = playerIndex;
		this.input= PlayerInput.NONE;
		this.velocity = Vector2.ZERO;
		this.rotation = 0.0;
	}
	
	public void setInput(PlayerInput in) {input = in;}

	@Override
	public void update(double dt) {
		if (input.direction() != Vector2.ZERO) {
			velocity = velocity.add(input.direction().prod(VariableCollector.SHIP_ACCELERATION*dt));
			velocity = velocity.direction().prod(VariableCollector.SHIP_MAX_SPEED); //clamp
		} else {
			velocity = velocity.prod(dt/VariableCollector.SHIP_FRICTION);
			if (velocity.mod()<=VariableCollector.SHIP_MIN_VELOCITY) velocity = Vector2.ZERO;
		}
		
		this.pos = this.pos.add(velocity.prod(dt));
		//clamp allo schermo...?
		this.rotation = input.aim().sub(this.pos).angle();
	}
}
