package it.unibs.pajc.windowCore.shared;

import java.awt.Point;

public record PlayerInput(Vector2 dir, Vector2 aim, boolean shooting) {

	public static final PlayerInput NONE = new PlayerInput(Vector2.ZERO, Vector2.ZERO, false);
	
}
