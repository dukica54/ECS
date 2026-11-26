package si.um.feri.dukaric.config;

public class GameConfig {

    // svet (enako kot v OOP verziji: 1280 x 720)
    public static final float WIDTH = 1280f;
    public static final float HEIGHT = 720f;

    // HUD
    public static final float HUD_WIDTH = 1280f;
    public static final float HUD_HEIGHT = 720f;

    // zaslon je razdeljen na 8 stolpcev po 160 px
    public static final int COLUMNS = 8;
    public static final float COLUMN_WIDTH = WIDTH / COLUMNS;

    // kokos
    public static final float CHICKEN_WIDTH = 150f;        // visina se izracuna iz razmerja slike
    public static final float CHICKEN_SPEED = 650f;        // enot na sekundo
    public static final float CHICKEN_TILT = 10f;          // nagib v stopinjah pri premiku levo/desno
    public static final float CHICKEN_START_Y = 20f;       // kokos zacne malo nad spodnjim robom
    public static final float DUST_OFFSET_Y = 10f;         // prah je pri nogah
    public static final int MAX_HEALTH = 100;

    // koruza
    public static final float CORN_MIN_SIZE = 60f;
    public static final float CORN_MAX_SIZE = 90f;
    public static final float CORN_MIN_SPEED = 150f;
    public static final float CORN_MAX_SPEED = 260f;
    public static final float CORN_SPAWN_TIME = 1.5f;

    // ovire
    public static final float BARRIER_SPAWN_TIME = 2f;

    public static final float FOX_WIDTH = 100f;
    public static final float FOX_SPEED = 260f;
    public static final int FOX_DAMAGE = 25;

    public static final float AXE_WIDTH = 70f;
    public static final float AXE_SPEED = 150f;
    public static final int AXE_DAMAGE = 15;
    public static final float AXE_MAX_ROTATION_SPEED = 360f;   // stopinj na sekundo

    private GameConfig() {
    }
}
