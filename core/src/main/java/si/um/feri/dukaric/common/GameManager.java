package si.um.feri.dukaric.common;

import si.um.feri.dukaric.config.GameConfig;

// globalno stanje igre (singleton): tocke in zdravje
public class GameManager {

    public static final GameManager INSTANCE = new GameManager();

    private int result;
    private int health;

    private GameManager() {
    }

    public void resetResult() {
        result = 0;
        health = GameConfig.MAX_HEALTH;
    }

    public int getResult() {
        return result;
    }

    public void incResult() {
        result++;
    }

    public int getHealth() {
        return health;
    }

    public void damage(int amount) {
        health = Math.max(0, health - amount);
    }

    public boolean isGameOver() {
        return health <= 0;
    }
}
