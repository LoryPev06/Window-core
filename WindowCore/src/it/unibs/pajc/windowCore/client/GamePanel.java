package it.unibs.pajc.windowCore.client;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JPanel;

public class GamePanel extends JPanel {
	

	public GamePanel() {
		
	}
	
	@Override
	public void paintComponent(Graphics g2) {
		// TODO Auto-generated method stub
		super.paintComponent(g2);
		Graphics2D g = (Graphics2D) g2;
		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		disegnaCerchioCentro (g);
	}

	private void disegnaCerchioCentro(Graphics2D g) {
		int w = getWidth(), h = getHeight();
		int r = (int) (Math.min(w, h)*0.4);
		g.setColor(Color.gray);
		g.fillOval((w/2)-r, (h/2)-r, r*2, r*2);
	}

}
