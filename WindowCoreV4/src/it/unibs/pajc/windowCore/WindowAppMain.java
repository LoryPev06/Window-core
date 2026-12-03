package it.unibs.pajc.windowCore;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.Timer;

import it.unibs.pajc.windowCore.client.*;
import it.unibs.pajc.windowCore.logic.*;
import it.unibs.pajc.windowCore.shared.*;

public class WindowAppMain {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					WindowAppMain window = new WindowAppMain();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public WindowAppMain() {
		initialize();
	}
	
	long last = System.nanoTime();

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		GameWorld mondo = new GameWorld (4);
		PnlWindow view = new PnlWindow();
		LocalController controller = new LocalController(view);
		//frame.getContentPane().add(view, BorderLayout.CENTER);
		
		PnlWindow player = new PnlWindow();
		//frame.getContentPane().add(player, BorderLayout.CENTER);
		
		frame.getContentPane().setLayout(new GridLayout(2, 1));   // 1 riga, 2 colonne
		frame.getContentPane().add(view);
		frame.getContentPane().add(player);
		
		Timer timer = new Timer(16, e -> {
			long now = System.nanoTime();
			double dt = (now - last)*1e-9;
			last = now;
			mondo.input(controller.getPlayerInput(), 0);
			mondo.update(dt);
			view.render(mondo.fullSnapshot());
			player.render(mondo.playerSnapshot(0));
		});
		timer.start();
	}

}
