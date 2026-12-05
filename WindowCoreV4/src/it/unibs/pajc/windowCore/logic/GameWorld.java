package it.unibs.pajc.windowCore.logic;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import it.unibs.pajc.windowCore.shared.*;

public class GameWorld {
	private int idCounter;
	private int playerCount;
	private Ship[] ships;
	private Core[] cores;
	private List<Bullet> bullets;
	private PlayerWindow[] playerWindows;
	private Rect worldBounds;
	private PlayerInput in;
	
	private int wallCollisionCounter;
	private final Random rng = new Random();
	private int counter = 0;
	
	
	
	public GameWorld(int players) {
		playerCount = players;
		setup();
	}
	
	private void setup() {
		this.worldBounds = new Rect(0, 0, VariableCollector.WORLD_WIDTH, VariableCollector.WORLD_HEIGHT);
		idCounter = 1;
		ships = new Ship[playerCount];
		cores = new Core[playerCount];
		playerWindows = new PlayerWindow[playerCount];
		for (int i=0; i<playerCount; i++) {
			ships[i] = new Ship(idCounter, VariableCollector.shipStart(playerCount, i), i);
			idCounter++;
			cores[i] = new Core(idCounter, VariableCollector.coreStart(playerCount, i), i);
			idCounter++;
			playerWindows[i] = new PlayerWindow(i, VariableCollector.shipStart(playerCount, i));
		}
		wallCollisionCounter = 30;
		bullets = new ArrayList<Bullet>();

	}
	
	public void update(double dt) {
		for (int i=0; i<playerCount; i++) {
			Ship tmp = ships[i];
			PlayerWindow win = playerWindows[i];
			tmp.update(dt);
			win.update(dt, tmp.pos());
			win.clampToWorld(worldBounds);
			Vector2 before = tmp.pos;
			Vector2 after  = win.clampShipPosition(before, VariableCollector.SHIP_RADIUS);
			tmp.setPosition(after);
			tmp.wallCollisionCheck(before.x() != after.x(), before.y() != after.y());
			
			if (tmp.tryShooting(dt)) {
				spawnBullet(tmp.pos(), in.aim().sub(tmp.pos()).angle(), tmp.owner());
			}
			
//			if (wallCollisionCounter == 0) {
//				if (in.shooting()) {
//					wallCollisionCounter = 75;
//					Vector2 v = in.aim().sub(new Vector2(960, 540)).direction();
//					win.expand(v);
//					System.out.printf("Bullet #%d, dir: (%.1f, %.1f)\n", counter++, v.x(), v.y());
//				}
//				
//			} else wallCollisionCounter--;
			
			
			
		}
		
		for (Bullet b: bullets) {
			b.update(dt);
			bulletCollisionCheck(b);
		}
		bullets.removeIf(b -> !b.isActive());
		
	}
	
	private void bulletCollisionCheck(Bullet b) {
		int o = b.owner();
		if (!playerWindows[o].view().containsCircle(b.pos, b.radius)) {
			playerWindows[o].expand(playerWindows[o].getBulletContactSide(b), b.damage());
			
			b.despawn();;
		}
		
	}

	private void spawnBullet(Vector2 pos, double angle, int owner) {
		Bullet tmp = new Bullet (idCounter++, EntityView.EntityType.BULLET, pos, VariableCollector.BULLET_RADIUS, angle, owner);
		bullets.add(tmp);
	}

	public PlayerWindow getPlayerWindow(int i) { return playerWindows[i]; }
	
	public List<EntityView> getViews (){
		ArrayList<EntityView> viewList = new ArrayList<>();
		for (int i=0; i<playerCount; i++) {
			viewList.add(ships[i].toView());
			viewList.add(cores[i].toView());
		}
		for (Bullet b: bullets) viewList.add(b.getView());
		return viewList;
	}
	
	public List<WindowView> getWindowViews (){
		ArrayList<WindowView> viewList = new ArrayList<>();
		for (int i=0; i<playerCount; i++) {
			viewList.add(playerWindows[i].toWindowView());
		}
		return viewList;
	}

	public void input(PlayerInput input, int playerIndex) {
		ships[playerIndex].setInput(input);
		in = input;
	}

	public Snapshot fullSnapshot() {
		return new Snapshot(worldBounds, getViews(), getWindowViews());
	}
	
	public Snapshot playerSnapshot(int playerIndex) {
		return new Snapshot(playerWindows[playerIndex].view(), getViews(), getWindowViews());
	}
}
