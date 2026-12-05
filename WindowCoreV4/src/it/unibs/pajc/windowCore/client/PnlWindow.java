package it.unibs.pajc.windowCore.client;

import java.awt.*;
import java.awt.geom.*;

import javax.swing.JPanel;

import it.unibs.pajc.windowCore.shared.*;

public class PnlWindow extends JPanel {

	private Snapshot snapshot;
	private final boolean trasparente;
	
	public PnlWindow() {
		this(false);
	}

	public PnlWindow(boolean trasparente) {
	    this.trasparente = trasparente;
	    setOpaque(!trasparente);
	}

	public void render(Snapshot s) {
		snapshot = s;
		repaint();
	}

	
	private AffineTransform worldToPanel(Snapshot s) {
		if (s == null) return null;
		Rect vp = s.viewport();
		int w = getWidth(), h = getHeight();
		if (vp.width() <= 0 || vp.height() <= 0 || w <= 0 || h <= 0) return null;

		double scala = Math.min(w / vp.width(), h / vp.height());
		double barraX = (w - vp.width() * scala) / 2;
		double barraY = (h - vp.height() * scala) / 2;

		AffineTransform t = new AffineTransform();
		t.translate(barraX, barraY);
		t.scale(scala, scala);
		t.translate(-vp.x(), -vp.y());
		return t;
	}

	public Point2D worldToScreen(Vector2 v) {
		AffineTransform t = worldToPanel(snapshot);
		if (t == null) return new Point2D.Double(0, 0);
		return t.transform(new Point2D.Double(v.x(), v.y()), null);
	}

	public Vector2 screenToWorld(Point p) {
		AffineTransform t = worldToPanel(snapshot);
		if (t == null || p == null) return Vector2.ZERO;
		try {
			Point2D w = t.inverseTransform(p, null);
			return new Vector2(w.getX(), w.getY());
		} catch (NoninvertibleTransformException e) {
			return Vector2.ZERO;
		}
	}


	@Override
	protected void paintComponent(Graphics g2) {
		super.paintComponent(g2);

		Snapshot s = snapshot;
		AffineTransform t = worldToPanel(s);
		if (t == null) return;

		Graphics2D g = (Graphics2D) g2.create();   // copia: non sporca le trasformazioni di Swing
		try {
			g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
			
			if (trasparente) {
			    g.setComposite(AlphaComposite.Clear);
			    g.fillRect(0, 0, getWidth(), getHeight());   // cancella i residui del frame precedente
			    g.setComposite(AlphaComposite.SrcOver);
			    g.transform(t);
			} else {
			
			g.setColor(Color.BLACK);
			g.fillRect(0, 0, getWidth(), getHeight());

			g.transform(t);
			Rect vp = s.viewport();
			Rectangle2D area = new Rectangle2D.Double(vp.x(), vp.y(), vp.width(), vp.height());
			g.setColor(VariableCollector.BG_COLOR);
			g.fill(area);
			g.clip(area);

			disegnaMondo(g, s);
			}
			
		} finally {
			g.dispose();
		}
	}

	private void disegnaMondo(Graphics2D g, Snapshot s) {
		Rect vp = s.viewport();
		double sp = VariableCollector.SPESSORE_CONTORNO_FINESTRA;
		g.setColor(Color.WHITE);
		g.setStroke(new BasicStroke((float) sp));
		g.draw(new Rectangle2D.Double(vp.x() + sp / 2, vp.y() + sp / 2, vp.width() - sp, vp.height() - sp));

		g.setStroke(new BasicStroke(2f));
		for (WindowView w : s.windows()) {
			Rect r = w.view();
			g.setColor(colorePlayer(w.owner()));
			g.draw(new Rectangle2D.Double(r.x(), r.y(), r.width(), r.height()));
		}
		
		for (EntityView v : s.entities()) {
			switch (v.type()) {
			case SHIP -> disegnaCerchio(g, v.pos(), v.radius(), colorePlayer(v.owner()));
			case CORE -> disegnaCerchio(g, v.pos(), v.radius(), Color.DARK_GRAY);
			case BULLET -> disegnaCerchio(g, v.pos(), v.radius(), Color.WHITE);
			default -> { } 
			}
		}
	}
	
	public void setSnapshot(Snapshot s) { snapshot = s; }

	private Color colorePlayer(int owner) {
		Color[] c = VariableCollector.PLAYER_COLORS;
		if (owner < 0 || owner >= c.length) return Color.LIGHT_GRAY;
		return c[owner];
	}

	private void disegnaCerchio(Graphics2D g, Vector2 pos, double r, Color col) {
		g.setColor(col);
		g.fill(new Ellipse2D.Double(pos.x() - r, pos.y() - r, 2 * r, 2 * r));
	}

}