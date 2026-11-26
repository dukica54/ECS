package si.um.feri.dukaric.ecs.system;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.systems.IntervalSystem;

import si.um.feri.dukaric.config.GameConfig;
import si.um.feri.dukaric.ecs.system.passive.EntityFactorySystem;

// namesto AsteroidSpawnSystem: vsakih BARRIER_SPAWN_TIME sekund ustvari lisico ali sekiro
public class BarrierSpawnSystem extends IntervalSystem {

    private EntityFactorySystem factory;

    public BarrierSpawnSystem() {
        super(GameConfig.BARRIER_SPAWN_TIME);
    }

    @Override
    public void addedToEngine(Engine engine) {
        super.addedToEngine(engine);
        factory = engine.getSystem(EntityFactorySystem.class);
    }

    @Override
    protected void updateInterval() {
        factory.createBarrier();
    }
}
