package it.unibs.pajc.windowCore.shared;

public class Rect {
	private final double x, y, width, height;
	
	public Rect (double x, double y, double w, double h) {
		if (w < 0 || h < 0) throw new IllegalArgumentException("dimensioni negative: " + w + " x " + h);
		this.x = x;
		this.y = y;
		width = w;
		height = h;
	}
	
	public static Rect fromCenter(Vector2 c, double w, double h) {
		return new Rect(c.x() - w / 2, c.y() - h / 2, w, h);
	}

	public double right()  {return x + width;}
	public double bottom() {return y + height;}
	public Vector2 center() {return new Vector2(x + width / 2, y + height / 2);}
	
	public double x() {return x;}
	public double y() {return y;}
	public double width() {return width;}
	public double height() {return height;}
	
	public boolean contains (Vector2 p) {
		if (p.x() >= x && p.x() < x+width) {
			if (p.y() >= y && p.y() < y+height) return true;
		}
		return false;
	}
	
	public boolean containsCircle (Vector2 c, double r) {
		return (c.x() >=x+r && c.x() <= right()-r && c.y() >= y+r && c.y() <= bottom()-r);
	}
	
	public Vector2 clamp(Vector2 p, double margin) {
		double tmpX = Math.max(x+margin, Math.min(right()-margin,  p.x()));
		double tmpY = Math.max(y+margin, Math.min(bottom()-margin,  p.y()));
		return new Vector2(tmpX, tmpY);
	}
	
	public boolean collidesWithCircle (Vector2 c, double r) {
		Vector2 tmp = clamp(c, 0);
		return c.dist(tmp) <=r;
	}
	
	public Rect clampOutside (Rect outsideMargin) {
		double newX = Math.max(outsideMargin.x(), x);
		double newY = Math.max(outsideMargin.y(), y);
		double newRight = Math.min(outsideMargin.right(), right());
		double newBottom = Math.min(outsideMargin.bottom(), bottom());
		return new Rect (newX, newY, newRight - newX, newBottom - newY);
	}
	
//	public boolean borderCollidesWithCircle (Vector2 c, double r) {
//		Vector2 tmp = clamp(c, 0);
//		return c.dist(tmp) <=r;
//	}
	
	
}
