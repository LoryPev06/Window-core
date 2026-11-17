package it.unibs.pajc.windowCore.gameLogic;

import it.unibs.pajc.windowCore.Vector2;

public record EntityView(EntityType type, int id, Vector2 pos, double radius, double angle, int owner) {
	
}
