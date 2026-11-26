package si.um.feri.dukaric.ecs.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

public class MovementComponentXYR implements Component, Pool.Poolable {

    // SPREMEMBA glede na Astronavta: hitrosti so v enotah NA SEKUNDO,
    // MovementSystem jih pomnozi z deltaTime (tako kot v OOP verziji)
    public float xSpeed;  // dX / s
    public float ySpeed;  // dY / s
    public float rSpeed;  // dR / s - hitrost vrtenja v stopinjah

    @Override
    public void reset() {
        xSpeed = 0;
        ySpeed = 0;
        rSpeed = 0;
    }
}
