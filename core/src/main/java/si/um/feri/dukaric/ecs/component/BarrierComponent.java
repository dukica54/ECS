package si.um.feri.dukaric.ecs.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

// oznacuje oviro (lisica ali sekira); namesto AsteroidComponent
// lisica in sekira se razlikujeta samo po podatkih (slika, velikost, hitrost, skoda),
// zato ne potrebujemo dveh razlicnih komponent
public class BarrierComponent implements Component, Pool.Poolable {

    public boolean hit;
    public int damage;

    @Override
    public void reset() {
        hit = false;
        damage = 0;
    }
}
