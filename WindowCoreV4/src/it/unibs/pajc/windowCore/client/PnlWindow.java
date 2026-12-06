package it.unibs.pajc.windowCore.client;

import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

import it.unibs.pajc.windowCore.shared.*;

public class PnlWindow extends AbstractPnlWindow{

	private BufferedImage buffer;

	public PnlWindow() {
		this.setOpaque(false);
	}

	public void render(Snapshot s) {
		snapshot = s;
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g2) {
	    BufferedImage img = immagine();
	    if (img == null) return;

	    Graphics2D out = (Graphics2D) g2.create();
	    out.setComposite(AlphaComposite.Src);
	    out.drawImage(img, 0, 0, null);
	    out.dispose();
	    Toolkit.getDefaultToolkit().sync();
	}

	private void disegnaMondo(Graphics2D g, Snapshot s) {
	    for (EntityView v : s.entities()) {
	        switch (v.type()) {
	        case SHIP -> disegnaCerchio(g, v.pos(), v.radius(), colorePlayer(v.owner()));
	        case CORE -> disegnaCerchio(g, v.pos(), v.radius(), Color.DARK_GRAY);
	        case BULLET -> disegnaCerchio(g, v.pos(), v.radius(), Color.WHITE);
	        default -> { }
	        }
	    }

	    g.setClip(null);                       // i contorni stanno a cavallo del bordo
	    g.setStroke(new BasicStroke(2f));
	    for (WindowView w : s.windows()) {
	        Rect r = w.view();
	        g.setColor(colorePlayer(w.owner()));
	        g.draw(new Rectangle2D.Double(r.x(), r.y(), r.width(), r.height()));
	    }
	}
	
	public BufferedImage immagine() {
	    Snapshot s = snapshot;
	    AffineTransform t = worldToPanel(s);
	    if (t == null) return null;

	    if (buffer == null || buffer.getWidth() != getWidth() || buffer.getHeight() != getHeight())
	        buffer = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);

	    Graphics2D g = buffer.createGraphics();
	    try {
	        g.setComposite(AlphaComposite.Clear);
	        g.fillRect(0, 0, buffer.getWidth(), buffer.getHeight());
	        g.setComposite(AlphaComposite.SrcOver);
	        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	        g.transform(t);

	        Area finestre = new Area();
	        for (WindowView w : s.windows()) {
	            Rect r = w.view();
	            finestre.add(new Area(new Rectangle2D.Double(r.x(), r.y(), r.width(), r.height())));
	        }
	        g.setColor(VariableCollector.BG_COLOR);
	        g.fill(finestre);
	        g.clip(finestre);

	        disegnaMondo(g, s);
	    } finally {
	        g.dispose();
	    }
	    return buffer;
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