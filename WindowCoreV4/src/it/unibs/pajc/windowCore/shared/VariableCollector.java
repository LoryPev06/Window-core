package it.unibs.pajc.windowCore.shared;

import java.awt.Color;

/**
 * Parametri di base del gioco, condivisi tra client e server.
 *
 * Regole d'uso:
 *  - solo costanti (static final): nessuno stato modificabile qui dentro;
 *  - tutte le misure di spazio sono in UNITA' DEL MONDO, mai in pixel dello schermo;
 *  - origine del mondo in alto a sinistra, asse y verso il basso (come Swing);
 *  - le posizioni iniziali si ottengono con coreStart/shipStart (Vector2 e' immutabile,
 *    quindi si possono restituire direttamente).
 *  - i valori sono segnaposto da regolare durante i test.
 */
public final class VariableCollector {

    private VariableCollector() { } // classe di sole costanti: non istanziabile

    // ------------------------------------------------------------------
    // MONDO
    // ------------------------------------------------------------------
    public static final int WORLD_WIDTH  = 1920;
    public static final int WORLD_HEIGHT = 1080;

    public static final int MAX_PLAYERS = 4;

    // ------------------------------------------------------------------
    // TEMPO E RETE
    // ------------------------------------------------------------------
    public static final int    TICK_RATE_HZ     = 60;                 // aggiornamenti logica del server
    public static final double TICK_DT          = 1.0 / TICK_RATE_HZ; // secondi per tick
    public static final int    SNAPSHOT_RATE_HZ = 30;                 // invio dello stato ai client
    public static final int    INPUT_RATE_HZ    = 30;                 // invio input dal client

    public static final int    DEFAULT_PORT     = 5555;
    public static final String CHARSET          = "UTF-8";

    // ------------------------------------------------------------------
    // NUCLEI (core)
    // ------------------------------------------------------------------
    public static final int    CORE_RADIUS        = 40;
    public static final int    CORE_MAX_HP        = 100;

    // Finestra fissa del nucleo, centrata sul nucleo.
    // Deve stare nel mondo: servono x >= CORE_WINDOW_WIDTH/2 e y >= CORE_WINDOW_HEIGHT/2.
    public static final int    CORE_WINDOW_WIDTH  = 360;
    public static final int    CORE_WINDOW_HEIGHT = 240;

    // ------------------------------------------------------------------
    // DISPOSIZIONE INIZIALE (nuclei e navicelle)
    // ------------------------------------------------------------------

    // Scostamento dei nuclei: centro del quadrante spostato di CORE_CORNER_OFFSET verso l'angolo
    public static final int CORE_CORNER_OFFSET = 80;

    // Centro del mondo e distanze dal centro (DECLARARE PRIMA di usarle negli array)
    public static final int CX = WORLD_WIDTH / 2;
    public static final int CY = WORLD_HEIGHT / 2;
    public static final int DX = WORLD_WIDTH / 4 + CORE_CORNER_OFFSET;   // 560
    public static final int DY = WORLD_HEIGHT / 4 + CORE_CORNER_OFFSET;  // 350

    // La navicella parte vicino al proprio nucleo, spostata verso il centro del mondo
    public static final int SHIP_START_OFFSET_X = 100;
    public static final int SHIP_START_OFFSET_Y = 60;
    public static final int SHIP_START_OFFSET_TEST_Y = 100; // solo per la partita a 1 giocatore (test)

    // L'indice e' il numero del giocatore.
    // 4 giocatori: 0 = alto-sx, 1 = alto-dx, 2 = basso-sx, 3 = basso-dx.

    private static final Vector2[] CORE_1_PLAYER = {
            new Vector2(CX, CY)
    };
    private static final Vector2[] CORE_2_PLAYERS = {
            new Vector2(CX - DX, CY), new Vector2(CX + DX, CY)
    };
    private static final Vector2[] CORE_3_PLAYERS = {
            new Vector2(CX, CY - DY), new Vector2(CX - DX, CY + DY), new Vector2(CX + DX, CY + DY)
    };
    private static final Vector2[] CORE_4_PLAYERS = {
            new Vector2(CX - DX, CY - DY), new Vector2(CX + DX, CY - DY),
            new Vector2(CX - DX, CY + DY), new Vector2(CX + DX, CY + DY)
    };

    private static final Vector2[] SHIP_1_PLAYER = {
            new Vector2(CX, CY + SHIP_START_OFFSET_TEST_Y)
    };
    private static final Vector2[] SHIP_2_PLAYERS = {
            new Vector2(CX - DX + SHIP_START_OFFSET_X, CY),
            new Vector2(CX + DX - SHIP_START_OFFSET_X, CY)
    };
    private static final Vector2[] SHIP_3_PLAYERS = {
            new Vector2(CX,                            CY - DY + SHIP_START_OFFSET_Y),
            new Vector2(CX - DX + SHIP_START_OFFSET_X, CY + DY - SHIP_START_OFFSET_Y),
            new Vector2(CX + DX - SHIP_START_OFFSET_X, CY + DY - SHIP_START_OFFSET_Y)
    };
    private static final Vector2[] SHIP_4_PLAYERS = {
            new Vector2(CX - DX + SHIP_START_OFFSET_X, CY - DY + SHIP_START_OFFSET_Y),
            new Vector2(CX + DX - SHIP_START_OFFSET_X, CY - DY + SHIP_START_OFFSET_Y),
            new Vector2(CX - DX + SHIP_START_OFFSET_X, CY + DY - SHIP_START_OFFSET_Y),
            new Vector2(CX + DX - SHIP_START_OFFSET_X, CY + DY - SHIP_START_OFFSET_Y)
    };

    // Indicizzati da (numero di giocatori - 1)
    private static final Vector2[][] CORE_BY_PLAYERS = {
            CORE_1_PLAYER, CORE_2_PLAYERS, CORE_3_PLAYERS, CORE_4_PLAYERS
    };
    private static final Vector2[][] SHIP_BY_PLAYERS = {
            SHIP_1_PLAYER, SHIP_2_PLAYERS, SHIP_3_PLAYERS, SHIP_4_PLAYERS
    };

    /** Posizione del nucleo del giocatore {@code index} in una partita da {@code numPlayers}. */
    public static Vector2 coreStart(int numPlayers, int index) {
        return startFrom(CORE_BY_PLAYERS, numPlayers, index);
    }

    /** Posizione iniziale della navicella del giocatore {@code index}. */
    public static Vector2 shipStart(int numPlayers, int index) {
        return startFrom(SHIP_BY_PLAYERS, numPlayers, index);
    }

    private static Vector2 startFrom(Vector2[][] table, int numPlayers, int index) {
        if (numPlayers < 1 || numPlayers > MAX_PLAYERS)
            throw new IllegalArgumentException("numPlayers fuori range: " + numPlayers);
        if (index < 0 || index >= numPlayers)
            throw new IllegalArgumentException("indice giocatore fuori range: " + index);
        return table[numPlayers - 1][index];
    }

    // ------------------------------------------------------------------
    // FINESTRA DEL GIOCATORE
    // ------------------------------------------------------------------
    public static final int    PLAYER_WINDOW_MIN_WIDTH     = 320;
    public static final int    PLAYER_WINDOW_MIN_HEIGHT    = 180;
    public static final int    PLAYER_WINDOW_START_WIDTH   = 480;  // finestra iniziale: centrata sulla navicella
    public static final int    PLAYER_WINDOW_START_HEIGHT  = 270;
    public static final int    PLAYER_WINDOW_MAX_WIDTH     = WORLD_WIDTH;
    public static final int    PLAYER_WINDOW_MAX_HEIGHT    = WORLD_HEIGHT;

    /** Di quanto si sposta un bordo quando un proiettile lo colpisce. */
    public static final int    WINDOW_EXPAND_SPEED_PER_HIT = 15;

    /** Velocita' di restringimento (1/secondo): la distanza dal margine decade come exp(-k * t). */
    public static final double WINDOW_SHRINK_MAX_SPEED   = -45;

    /** Distanza minima che un bordo mantiene dalla navicella quando si restringe. */
    public static final int    WINDOW_SHRINK_MARGIN  = 30;

    public static final double WINDOW_EXPAND_DECEL = 150;
    
    // ------------------------------------------------------------------
    // NAVICELLA E PROIETTILI
    // ------------------------------------------------------------------
    public static final int    SHIP_RADIUS = 20;
    public static final double SHIP_MAX_SPEED = 200;  // unita' del mondo al secondo
    public static final double SHIP_ACCELERATION = 200;  // unita' del mondo al secondo
    public static final double SHIP_FRICTION = 200;  // unita' del mondo al secondo
    public static final double SHIP_MIN_VELOCITY = 1;

    public static final double FIRE_RATE          = 2;    // colpi al secondo
    public static final double FIRE_COOLDOWN_SEC  = 1.0 / FIRE_RATE;

    public static final int    BULLET_RADIUS      = 5;
    public static final double BULLET_SPEED       = 700;
    public static final int    BULLET_DAMAGE      = 10;
    public static final Color[] PLAYER_COLORS = {
    		new Color(231, 169, 119), //pesca
    		// new Color (143, 57, 133), //violetto
    		new Color (126, 161, 114), //verde
    		new Color(7, 177, 171), //verde acqua
    		new Color (227, 101, 91) //corallo
    };
    
    public static final Color[] BULLET_COLORS = {
    		new Color(171, 140, 115), // pesca
    		new Color(118, 136, 112), // verde
    		new Color(59, 144, 141),  // verde acqua
    		new Color(169, 106, 101), // corallo
    		new Color(127, 84, 122)   // violetto
    };
    
    public static final Color BG_COLOR = Color.gray;
    
    // ------------------------------------------------------------------
    // NEMICI
    // ------------------------------------------------------------------
    public static final int    ENEMY_RADIUS         = 18;
    public static final double ENEMY_SPEED          = 80;
    public static final int    ENEMY_MAX_HP         = 30;
    public static final int    ENEMY_CORE_DAMAGE    = 5;   // danno al nucleo per colpo
    public static final double ENEMY_ATTACK_COOLDOWN_SEC = 1.0;

    public static final double ENEMY_SPAWN_INTERVAL_SEC  = 2.0;
	public static final double SPESSORE_CONTORNO_FINESTRA = 3;
    
    public static enum SHIP_ACTION {NONE, SHOOTING};
	
}