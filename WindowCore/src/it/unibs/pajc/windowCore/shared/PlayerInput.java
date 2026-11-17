package it.unibs.pajc.windowCore.shared;

public record PlayerInput(Vector2 direction, Vector2 aim, boolean shooting) {
	public static final PlayerInput NONE = new PlayerInput(Vector2.ZERO, Vector2.ZERO, false);
	
}
