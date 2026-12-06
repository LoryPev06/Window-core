package it.unibs.pajc.windowCore.client;

import java.awt.*;
import java.awt.geom.*;

import javax.swing.JPanel;

import it.unibs.pajc.windowCore.shared.*;

public class PnlWindowOld extends AbstractPnlWindow {

	public PnlWindowOld() {
	}

	public void render(Snapshot s) {
		snapshot = s;
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g2) {
		super.paintComponent(g2);

		Snapshot s = snapshot;                     // una sola lettura per tutto il disegno
		AffineTransform t = worldToPanel(s);
		if (t == null) return;

		Graphics2D g = (Graphics2D) g2.create();   // copia: non sporca le trasformazioni di Swing
		try {
			g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

			g.setColor(Color.BLACK);               // barre nere
			g.fillRect(0, 0, getWidth(), getHeight());

			g.transform(t);                        // da qui si disegna in coordinate del mondo
			Rect vp = s.viewport();
			Rectangle2D area = new Rectangle2D.Double(vp.x(), vp.y(), vp.width(), vp.height());
			g.setColor(VariableCollector.BG_COLOR);
			g.fill(area);
			g.clip(area);

			disegnaMondo(g, s);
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