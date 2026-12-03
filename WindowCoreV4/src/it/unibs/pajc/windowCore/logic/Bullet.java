package it.unibs.pajc.windowCore.logic;

import it.unibs.pajc.windowCore.shared.*;

public class Bullet extends Entity{

	private Vector2 velocity;
	private int owner;
	private boolean active;
	private double damage;
	
	protected Bullet(int id, EntityView.EntityType type, Vector2 pos, double radius, double angle, int owner) {
		super(id, type, pos, radius);
		this.velocity = Vector2.directionFromAngle(angle).prod(VariableCollector.BULLET_SPEED);
		this.owner = owner;
		this.active = true;
		this.damage = VariableCollector.BULLET_DAMAGE;
	}
	
	public EntityView getView() {
		return new EntityView(super.type, id, pos, radius, angle(), owner);
	}

	@Override
	public void update(double dt) {
		pos = pos.add(velocity.prod(dt));
		//System.out.println("bullet_update");
	}
	
	@Override
	protected double angle() {
		return velocity.angle();
	}
	
	@Override
	protected int owner() {
		return owner;
	}
	
	public double damage() {return damage;}
	
	public void despawn() {active = false;}
	public boolean isActive() {return active;}
	
}
