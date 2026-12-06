package it.unibs.pajc.windowCore;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.geom.Point2D;

import javax.swing.JComponent;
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
		//frame.setUndecorated(true);
		//frame.setBackground(new Color(0, 0, 0, 0));

		int numeroPlayer = 1;
		PnlWindowOld[] players = new PnlWindowOld[numeroPlayer];
		LocalController[] controllers = new LocalController[numeroPlayer];

		for (int i = 0; i < numeroPlayer; i++) {
			players[i] = new PnlWindowOld();
			controllers[i] = new LocalController(players[i]);
		}

		GameWorld mondo = new GameWorld(numeroPlayer);
		PnlWindowOld view = new PnlWindowOld();

		if (numeroPlayer == 1)
			frame.getContentPane().setLayout(new GridLayout(2, 1));
		else if (numeroPlayer == 2 || numeroPlayer == 3)
			frame.getContentPane().setLayout(new GridLayout(2, 2));
		else
			frame.getContentPane().setLayout(new GridLayout(3, 2));
		frame.getContentPane().add(view);
		for (int i = 0; i < numeroPlayer; i++)
			frame.getContentPane().add(players[i]);
		if (numeroPlayer % 2 == 0)
			frame.getContentPane().add(new EmptyPnl());
		Timer timer = new Timer(16, e -> {
			long now = System.nanoTime();
			double dt = (now - last) * 1e-9;
			last = now;
			for (int i = 0; i < numeroPlayer; i++)
				mondo.input(controllers[i].getPlayerInput(), i);
			mondo.update(dt);
			view.render(mondo.fullSnapshot());
			for (int i = 0; i < numeroPlayer; i++)
				players[i].render(mondo.playerSnapshot(i));
		});
		timer.start();
	}
	
	

	private void initializePlayer() {
	    frame = new JFrame();
	    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    frame.setUndecorated(true);
	    frame.setBackground(new Color(0, 0, 0, 0));
	    Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
	    frame.setBounds(0, 0, screen.width, screen.height);

	    PnlWindow sfondo = new PnlWindow();   // livello trasparente
	    sfondo.setLayout(null);
	    frame.setContentPane(sfondo);

	    PnlWindow view = new PnlWindow();         // pannello del player
	    sfondo.add(view);

	    int numeroPlayer = 1;
	    LocalController controller = new LocalController(sfondo);
	    GameWorld mondo = new GameWorld(numeroPlayer);

	    frame.addWindowListener(new WindowAdapter() {
	        @Override public void windowOpened(WindowEvent e) { sfondo.requestFocusInWindow(); }
	    });

	    last = System.nanoTime();
	    Timer timer = new Timer(16, e -> {
	        long now = System.nanoTime();
	        double dt = (now - last) * 1e-9;
	        last = now;

	        mondo.input(controller.getPlayerInput(), 0);
	        mondo.update(dt);

	        sfondo.setSnapshot(mondo.fullSnapshot());

	        Rect r = mondo.getPlayerWindow(0).view();
	        Point2D a = sfondo.worldToScreen(new Vector2(r.x(), r.y()));
	        Point2D b = sfondo.worldToScreen(new Vector2(r.right(), r.bottom()));
	        view.setBounds((int) Math.round(a.getX()), (int) Math.round(a.getY()),
	                       (int) Math.round(b.getX() - a.getX()), (int) Math.round(b.getY() - a.getY()));
	        view.render(mondo.playerSnapshot(0));
	    });
	    timer.start();
	}
	
	private void initializePlayerV2() {
	    frame = new JFrame();
	    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    frame.setUndecorated(true);
	    frame.setBackground(new Color(0, 0, 0, 0));
	    Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
	    frame.setBounds(0, 0, screen.width, screen.height);

	    PnlWindow view = new PnlWindow();         // pannello del player
	    frame.getContentPane().add(view);

	    int numeroPlayer = 1;
	    LocalController controller = new LocalController(view);
	    GameWorld mondo = new GameWorld(numeroPlayer);

	    frame.addWindowListener(new WindowAdapter() {
	        @Override public void windowOpened(WindowEvent e) { view.requestFocusInWindow(); }
	    });

	    last = System.nanoTime();
	    Timer timer = new Timer(16, e -> {
	        long now = System.nanoTime();
	        double dt = (now - last) * 1e-9;
	        last = now;

	        mondo.input(controller.getPlayerInput(), 0);
	        mondo.update(dt);
	        
	        view.render(mondo.fullSnapshot());
	    });
	    timer.start();
	}

}
