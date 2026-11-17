package it.unibs.pajc.windowCore;

import java.awt.EventQueue;

import javax.swing.JFrame;

import it.unibs.pajc.windowCore.client.GamePanel;
import it.unibs.pajc.windowCore.client.InputManager;
import it.unibs.pajc.windowCore.client.ViewportMapper;

import java.awt.BorderLayout;

public class windowAppMain {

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
		
		InputManager input = new InputManager(playerWindow, new ViewportMapper(playerWindow));
		new javax.swing.Timer(500, e -> System.out.println(input.getInput())).start();
	}

}
