package it.unibs.pajc.windowCore.shared;


public record EntityView(EntityType type, int id, Vector2 pos, double radius, double angle, int owner) {
	
	public static enum EntityType{
		SHIP,
		CORE,
		ENEMY_CIRCLE,
		ENEMY_SQUARE,
		ENEMY_TRIANGLE,
		BULLET
	}
	
	public static enum Owners{
		PLAYER1,
		PLAYER2,
		PLAYER3,
		PLAYER4,
		ENEMY
	}
	
}
