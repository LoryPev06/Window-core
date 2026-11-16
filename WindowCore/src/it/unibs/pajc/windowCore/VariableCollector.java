package it.unibs.pajc.windowCore; // adatta il package alla tua struttura

/**
 * Parametri di base del gioco, condivisi tra client e server.
 *
 * Regole d'uso:
 *  - solo costanti (static final): nessuno stato modificabile qui dentro;
 *  - tutte le misure di spazio sono in UNITA' DEL MONDO, mai in pixel dello schermo;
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

    // Finestra fissa del nucleo (deve stare dentro il quadrante: 960 x 540)
    public static final int    CORE_WINDOW_WIDTH  = 360;
    public static final int    CORE_WINDOW_HEIGHT = 240;

    // Centro del quadrante spostato di CORE_CORNER_OFFSET verso l'angolo
    public static final int    CORE_CORNER_OFFSET = 80;

    /** Indice giocatore: 0 = alto-sx, 1 = alto-dx, 2 = basso-sx, 3 = basso-dx. */
    public static final int[] CORE_X = {
            WORLD_WIDTH / 4 - CORE_CORNER_OFFSET,
            3 * WORLD_WIDTH / 4 + CORE_CORNER_OFFSET,
            WORLD_WIDTH / 4 - CORE_CORNER_OFFSET,
            3 * WORLD_WIDTH / 4 + CORE_CORNER_OFFSET
    };
    public static final int[] CORE_Y = {
            WORLD_HEIGHT / 4 - CORE_CORNER_OFFSET,
            WORLD_HEIGHT / 4 - CORE_CORNER_OFFSET,
            3 * WORLD_HEIGHT / 4 + CORE_CORNER_OFFSET,
            3 * WORLD_HEIGHT / 4 + CORE_CORNER_OFFSET
    };

    // ------------------------------------------------------------------
    // FINESTRA DEL GIOCATORE
    // ------------------------------------------------------------------
    public static final int    PLAYER_WINDOW_MIN_WIDTH   = 320;
    public static final int    PLAYER_WINDOW_MIN_HEIGHT  = 180;
    public static final int    PLAYER_WINDOW_START_WIDTH = 480;
    public static final int    PLAYER_WINDOW_START_HEIGHT = 270;
    public static final int    PLAYER_WINDOW_MAX_WIDTH   = WORLD_WIDTH;
    public static final int    PLAYER_WINDOW_MAX_HEIGHT  = WORLD_HEIGHT;

    /** Di quanto si sposta un bordo quando un proiettile lo colpisce. */
    public static final int    WINDOW_EXPAND_PER_HIT = 20;

    /** Velocita' di restringimento (1/secondo): la distanza dal margine decade come exp(-k * t). */
    public static final double WINDOW_SHRINK_RATE    = 0.5;

    /** Distanza minima che un bordo mantiene dalla navicella quando si restringe. */
    public static final int    WINDOW_SHRINK_MARGIN  = 30;

    // ------------------------------------------------------------------
    // NAVICELLA E PROIETTILI
    // ------------------------------------------------------------------
    public static final int    SHIP_RADIUS        = 20;
    public static final double SHIP_SPEED         = 300;  // unita' del mondo al secondo

    public static final double FIRE_RATE          = 5;    // colpi al secondo
    public static final double FIRE_COOLDOWN_SEC  = 1.0 / FIRE_RATE;

    public static final int    BULLET_RADIUS      = 5;
    public static final double BULLET_SPEED       = 700;
    public static final int    BULLET_DAMAGE      = 10;

    // ------------------------------------------------------------------
    // NEMICI
    // ------------------------------------------------------------------
    public static final int    ENEMY_RADIUS         = 18;
    public static final double ENEMY_SPEED          = 80;
    public static final int    ENEMY_MAX_HP         = 30;
    public static final int    ENEMY_CORE_DAMAGE    = 5;   // danno al nucleo per colpo
    public static final double ENEMY_ATTACK_COOLDOWN_SEC = 1.0;

    public static final double ENEMY_SPAWN_INTERVAL_SEC  = 2.0;
}
