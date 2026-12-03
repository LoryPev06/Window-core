package it.unibs.pajc.windowCore.logic;

import it.unibs.pajc.windowCore.shared.*;


public class Ship extends Entity{
	
	private final int playerIndex;
    private volatile PlayerInput input;
    private double cooldown;
    private Vector2 velocity;
    private double rotation;
	
	public Ship (int id, Vector2 pos, int playerIndex) {
		super(id, EntityView.EntityType.SHIP, pos, VariableCollector.SHIP_RADIUS);
		this.playerIndex = playerIndex;
		this.input= PlayerInput.NONE;
		this.velocity = Vector2.ZERO;
		this.cooldown = VariableCollector.FIRE_COOLDOWN_SEC;
	}
	
	public void setInput(PlayerInput in) {input = in;}
	
	public void setPosition(Vector2 p) {this.pos = p;}

	@Override
	public void update(double dt) {
		if (input.dir().mod() != 0) {
			velocity = velocity.add(input.dir().prod(VariableCollector.SHIP_ACCELERATION*dt));
			if (velocity.mod() > VariableCollector.SHIP_MAX_SPEED)
				velocity = velocity.direction().prod(VariableCollector.SHIP_MAX_SPEED); //clamp
		} else {
			double newSpeed = Math.max(0, velocity.mod() - VariableCollector.SHIP_FRICTION*dt);
			velocity = velocity.direction().prod(newSpeed);
		}
		
		this.pos = this.pos.add(velocity.prod(dt));
		//clamp allo schermo...?
		
		cooldown -= dt;
	}
	
	public void wallCollisionCheck(boolean xWall, boolean yWall) {
		double newX = xWall ? 0.0 : velocity.x();
		double newY = yWall ? 0.0 : velocity.y();
		velocity = new Vector2 (newX, newY);
	}
	
	public Vector2 pos() {return this.pos;}
	
	@Override
	protected double angle() {
		return input.aim().sub(pos).angle();
	}
	
	@Override
	protected int owner() {
		return playerIndex;
	}
	
	public boolean tryShooting(double dt) {
		cooldown -= dt;
		if (cooldown <= 0 && input.shooting()) {
			resetShootingCooldown();
			return true;
		} else return false;
	}
	
	private void resetShootingCooldown() {
		this.cooldown = VariableCollector.FIRE_COOLDOWN_SEC;
	}
}