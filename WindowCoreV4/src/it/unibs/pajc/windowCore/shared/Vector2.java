package it.unibs.pajc.windowCore.shared;

import java.awt.Point;
import java.util.Locale;

/**
 * Vettore 2D immutabile: nessun metodo modifica l'oggetto, ogni operazione restituisce un nuovo Vector2.
 * Si puo' quindi condividere liberamente tra entita' e thread.
 */
public final class Vector2 {

	public static final Vector2 ZERO = new Vector2(0, 0);
	public static final Vector2 RIGHT = new Vector2(1, 0);
	public static final Vector2 LEFT = new Vector2(-1, 0);
	public static final Vector2 DOWN = new Vector2(0, 1);
	public static final Vector2 UP = new Vector2(0, -1);
	

	private final double x;
	private final double y;

	public Vector2(double x, double y) {
		this.x = x;
		this.y = y;
	}
	
	public double x() {return x;}
	public double y() {return y;}

	public Vector2 add(Vector2 v) {return new Vector2(x + v.x, y + v.y);}
	public Vector2 sub(Vector2 v) {return new Vector2(x - v.x, y - v.y);}
	public Vector2 opposite() {return new Vector2(-x, -y);}
	public Vector2 prod(double d) {return new Vector2(x * d, y * d);}

	public double mod() {return Math.sqrt(x * x + y * y);}

	/** Versore con la stessa direzione; per il vettore nullo restituisce il vettore nullo. */
	public Vector2 direction() {
		double m = mod();
		if (m == 0) return ZERO;
		return new Vector2(x / m, y / m);
	}

	public double dist(Vector2 v) {return sub(v).mod();}

	public Vector2 flipH() {return new Vector2(-x, y);}
	public Vector2 flipV() {return new Vector2(x, -y);}
	
	public static Vector2 fromPoint (Point p) {
		return new Vector2(p.getX(), p.getY());
	}

	/** Angolo in radianti rispetto all'asse x positivo, in (-PI, PI]. */
	public double angle() {return Math.atan2(y, x);}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof Vector2)) return false;
		Vector2 v = (Vector2) o;
		return x == v.x && y == v.y;
	}

	@Override
	public int hashCode() {
		// "+ 0.0" trasforma -0.0 in 0.0, cosi' vettori uguali per == hanno lo stesso hash
		return 31 * Double.hashCode(x + 0.0) + Double.hashCode(y + 0.0);
	}

	/** Locale.US: sempre il punto decimale, anche se il testo finisse in un messaggio di rete. */
	@Override
	public String toString() {return String.format(Locale.US, "(%.2f, %.2f)", x, y);}
	
	public static Vector2 directionFromAngle(double angle) {
		return new Vector2 (Math.cos(angle), Math.sin(angle));
	}
	
	public Vector2 clampNearestCardinalDirection() {
		if (Math.abs(x) >= Math.abs(y)) {
			if (x > 0) return Vector2.RIGHT;
			else return Vector2.LEFT;
		}
		else {
			if (y > 0) return Vector2.DOWN;
			else return Vector2.UP;
		}
	}
	
}