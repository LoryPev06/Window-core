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
		
		int numeroPlayer = 3;		
		PnlWindow[] players = new PnlWindow[numeroPlayer];
		LocalController[] controllers = new LocalController[numeroPlayer];
		
		for (int i=0; i<numeroPlayer; i++) {
			players[i] = new PnlWindow();
			controllers[i] = new LocalController(players[i]);
		}
		
		GameWorld mondo = new GameWorld (numeroPlayer);
		PnlWindow view = new PnlWindow();
		PnlWindow player = new PnlWindow();
		LocalController controller = new LocalController(player);
		
		if (numeroPlayer == 1) frame.getContentPane().setLayout(new GridLayout(2, 1));
		else if (numeroPlayer == 2 || numeroPlayer == 3) frame.getContentPane().setLayout(new GridLayout(2, 2));   
		else frame.getContentPane().setLayout(new GridLayout(3, 2));
		frame.getContentPane().add(view);
		for (int i=0; i<numeroPlayer; i++) frame.getContentPane().add(players[i]);
		
		Timer timer = new Timer(16, e -> {
			long now = System.nanoTime();
			double dt = (now - last)*1e-9;
			last = now;
			for (int i=0; i<numeroPlayer; i++) mondo.input(controllers[i].getPlayerInput(), i);
			mondo.update(dt);
			view.render(mondo.fullSnapshot());
			for (int i=0; i<numeroPlayer; i++) players[i].render(mondo.playerSnapshot(i));
		});
		timer.start();
	}

}
