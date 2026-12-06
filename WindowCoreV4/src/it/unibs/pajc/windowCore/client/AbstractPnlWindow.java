package it.unibs.pajc.windowCore.client;

import java.awt.Point;
import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D;

import javax.swing.JPanel;

import it.unibs.pajc.windowCore.shared.*;

public abstract class AbstractPnlWindow extends JPanel {

    protected Snapshot snapshot;

    public void render(Snapshot s) { snapshot = s; repaint(); }

    protected AffineTransform worldToPanel(Snapshot s) { 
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
}