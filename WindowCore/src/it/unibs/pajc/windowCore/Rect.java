package it.unibs.pajc.windowCore;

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
		return new Rect(c.x - w / 2, c.y - h / 2, w, h);
	}

	public double right()  {return x + width;}
	public double bottom() {return y + height;}
	public Vector2 center() {return new Vector2(x + width / 2, y + height / 2);}
	
}
