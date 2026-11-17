package it.unibs.pajc.windowCore.gameLogic;

import it.unibs.pajc.windowCore.shared.EntityType;
import it.unibs.pajc.windowCore.shared.EntityView;
import it.unibs.pajc.windowCore.shared.Vector2;

public abstract class Entity {
    protected final int id;
    protected final EntityType type;
    protected Vector2 pos;            // Vector2 e' immutabile: si riassegna il riferimento
    protected final double radius;

    protected Entity(int id, EntityType type, Vector2 pos, double radius) {
    	this.id = id;
    	this.type = type;
    	this.pos = pos;
    	this.radius = radius;
    }

    public abstract void update(double dt);

    public boolean collidesWith(Entity o) { return pos.dist(o.pos) < radius + o.radius; }

    // ganci che le sottoclassi possono sovrascrivere
    protected double angle() { return 0; }
    protected int owner()    { return -1; }

    public EntityView toView() { return new EntityView(type, id, pos, radius, angle(), owner()); }
}
