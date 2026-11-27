package it.unibs.pajc.windowCore;

import java.awt.EventQueue;

import javax.swing.JFrame;

import it.unibs.pajc.windowCore.client.GamePanel;
import it.unibs.pajc.windowCore.client.InputManager;
import it.unibs.pajc.windowCore.client.ViewportMapper;
import it.unibs.pajc.windowCore.gameLogic.GameWorld;
import it.unibs.pajc.windowCore.shared.VariableCollector;

import java.awt.BorderLayout;

public class windowAppMain {

	private long last;
	
	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					windowAppMain window = new windowAppMain();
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
	public windowAppMain() {
		initialize();
		last = System.nanoTime();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		GamePanel playerWindow = new GamePanel();
		frame.getContentPane().add(playerWindow, BorderLayout.CENTER);
		
		GameWorld mondo = new GameWorld(1);
		
		InputManager input = new InputManager(playerWindow, new ViewportMapper(playerWindow));
		new javax.swing.Timer((int) (VariableCollector.TICK_DT*1000), e -> {
			long now = System.nanoTime();
			double dt = (now - last) / 1e9;   // secondi
			last = now;
			
			mondo.setInput(0, input.getInput());
			mondo.update(dt);
			playerWindow.setViews(mondo.getViews());
			playerWindow.setWindowRect(mondo.getPlayerWindow(0));
			playerWindow.repaint();
		}).start();
	}

}
