package it.unibs.pajc.windowCore.client;

import java.awt.Point;

import javax.swing.JComponent;
import javax.swing.SwingUtilities;

import it.unibs.pajc.windowCore.shared.Vector2;

/**
 * Converte tra sistemi di coordinate.
 * VERSIONE DEL PROTOTIPO: il pannello coincide con il mondo (1 pixel = 1 unita'), quindi
 * "punto assoluto sullo schermo" -> "punto nel pannello" -> "punto nel mondo".
 * Nel gioco finale si sostituira' l'interno di screenToWorld con (schermo - scostamento) / scala.
 */
public class ViewportMapper {

	private final JComponent component;

	public ViewportMapper(JComponent component) {
		this.component = component;
	}

	/** Funziona solo se il pannello e' visibile (altrimenti lancia IllegalComponentStateException). */
	public Vector2 screenToWorld(Point screen) {
		Point p = new Point(screen);                          // copia: il metodo seguente modifica il punto
		SwingUtilities.convertPointFromScreen(p, component);
		return new Vector2(p.x, p.y);
	}
}