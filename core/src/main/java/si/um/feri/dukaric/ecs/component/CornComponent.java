package si.um.feri.dukaric.ecs.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

// oznacuje koruzo (pobiramo jo za tocke); namesto AstronautComponent
public class CornComponent implements Component, Pool.Poolable {

    public boolean hit;

    @Override
    public void reset() {
        hit = false;
    }
}
