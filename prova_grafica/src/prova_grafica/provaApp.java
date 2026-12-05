package prova_grafica;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.*;

public class provaApp {

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
			System.out.println("per pixel supportata: "
					+ gd.isWindowTranslucencySupported(GraphicsDevice.WindowTranslucency.PERPIXEL_TRANSLUCENT));

			JFrame frame = new JFrame();
			frame.setUndecorated(true);
			frame.setBackground(new Color(0, 0, 0, 0));
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
			frame.setBounds(0, 0, screen.width, screen.height);

			JPanel pannello = new JPanel() {
				@Override
				protected void paintComponent(Graphics g) {
					Graphics2D g2 = (Graphics2D) g.create();
					g2.setComposite(AlphaComposite.Clear);
					g2.fillRect(0, 0, getWidth(), getHeight());
					g2.setComposite(AlphaComposite.SrcOver);
					g2.setColor(Color.RED);
					g2.fillRect(200, 150, 400, 300);      // rettangolo rosso fisso
					g2.dispose();
				}
			};
			pannello.setOpaque(false);
			frame.setContentPane(pannello);

			// Esc per uscire (la finestra non ha barra del titolo)
			pannello.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
					.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "esci");
			pannello.getActionMap().put("esci", new AbstractAction() {
				@Override
				public void actionPerformed(ActionEvent e) {
					System.exit(0);
				}
			});

			new Timer(16, e -> pannello.repaint()).start();   // ridisegno continuo a ~60 Hz

			frame.setVisible(true);
		});
	}
}