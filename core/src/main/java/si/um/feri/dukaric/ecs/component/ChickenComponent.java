package si.um.feri.dukaric.ecs.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

// oznacuje igralca (kokos); namesto RocketComponent iz Astronavta
public class ChickenComponent implements Component, Pool.Poolable {

    public boolean moving;      // ali se kokos premika v tem frame-u
    public boolean wasMoving;   // ali se je premikala v prejsnjem frame-u (za vklop/izklop prahu)

    @Override
    public void reset() {
        moving = false;
        wasMoving = false;
    }
}
