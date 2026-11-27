package it.unibs.pajc.windowCore.client;

import it.unibs.pajc.windowCore.shared.EntityType;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.List;

import javax.swing.JPanel;

import it.unibs.pajc.windowCore.shared.EntityView;
import it.unibs.pajc.windowCore.shared.Rect;
import it.unibs.pajc.windowCore.shared.VariableCollector;
import it.unibs.pajc.windowCore.shared.Vector2;

public class GamePanel extends JPanel {
	
	private List<EntityView> views;
	private Rect windowRect;
	
	public GamePanel() {
		this.views = List.of();
	}
	
	@Override
	public void paintComponent(Graphics g2) {
		// TODO Auto-generated method stub
		super.paintComponent(g2);
		Graphics2D g = (Graphics2D) g2;
		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		scalaMondo (g);
		disegnaMondo(g);
	}

	private void disegnaCerchioCentro(Graphics2D g, Vector2 pos, double r, Color col) {
		int w = getWidth(), h = getHeight();
		g.setColor(col);
		g.fillOval((int) (pos.x-r), (int)(pos.y-r), (int)(2*r), (int)(2*r));
	}
	
	private void scalaMondo(Graphics2D g) {
	    int w = getWidth(), h = getHeight();
	    g.setColor(Color.BLACK);
	    g.fillRect(0, 0, w, h);
	    double scala = Math.min((double) w / VariableCollector.WORLD_WIDTH,
	                            (double) h / VariableCollector.WORLD_HEIGHT);
	    double barraX = (w - VariableCollector.WORLD_WIDTH * scala) / 2;
	    double barraY = (h - VariableCollector.WORLD_HEIGHT * scala) / 2;

	    g.translate(barraX, barraY);
	    g.scale(scala, scala);

	    // area del mondo: sfondo e clip, ora in coordinate del mondo
	    g.setColor(VariableCollector.BG_COLOR);
	    g.fillRect(0, 0, VariableCollector.WORLD_WIDTH, VariableCollector.WORLD_HEIGHT);
	    g.clipRect(0, 0, VariableCollector.WORLD_WIDTH, VariableCollector.WORLD_HEIGHT);
	}
	
	public void setViews(List<EntityView> v) { this.views = v; }
	public void setWindowRect(Rect r) {windowRect = r;}
	
	private void disegnaMondo (Graphics2D g) {
		if (windowRect != null) {
			g.setColor(Color.white);
			g.setStroke(new BasicStroke(3));
			g.drawRect((int) windowRect.x(), (int) windowRect.y(), (int) windowRect.width(), (int) windowRect.height());
		}
		for (EntityView v: views) {
			switch (v.type()) {
			case EntityType.SHIP:
				disegnaCerchioCentro(g, v.pos(), v.radius(), VariableCollector.PLAYER_COLORS[v.owner()]);
				break;
			case EntityType.CORE:
				disegnaCerchioCentro(g, v.pos(), v.radius(), Color.darkGray);
			}
		}
	}
	

}
