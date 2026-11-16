package it.unibs.pajc.windowCore;

public class Vector2 {
	public double x;
	public double y;
	public Vector2 (double x, double y) {
		this.x = x;
		this.y = y;
	}
	public void add(Vector2 v) {x += v.x; y += v.y;}
	public void sub(Vector2 v) {x -= v.x; y -= v.y;}
	public void opposite() {x *= -1; y *= -1;}
	public void prod (double d) {x *= d; y *= d;}
	public double mod() {return Math.sqrt(x*x+y*y);}
	public Vector2 direction() {
		double m = mod();
		if (m == 0) return new Vector2(0, 0);
		return new Vector2(x/m, y/m);
	}
	public double dist(Vector2 v) {
		Vector2 tmp = new Vector2(x, y);
		tmp.sub(v);
		return tmp.mod();
	}
	
	public void flipH() {x*=-1;}
	public void flipV() {y*=-1;}
	public boolean equals (Vector2 v) {return (x == v.x && y == v.y);}
	public String toString() {return String.format("(%.2f, %.2f)", x, y);}
	public double angle() {return Math.atan2(y, x);}
	
	
}
