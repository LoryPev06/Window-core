package it.unibs.pajc.windowCore.shared;

import java.util.List;

public record Snapshot(Rect viewport, List<EntityView> entities, List<WindowView> windows) {
	public Snapshot{
		entities = List.copyOf(entities);
		windows = List.copyOf(windows);
	}
	public double width() {return viewport.width();}
	public double height() {return viewport.height();}
}
