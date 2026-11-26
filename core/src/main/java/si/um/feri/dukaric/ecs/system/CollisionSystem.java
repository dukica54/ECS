package si.um.feri.dukaric.ecs.system;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Rectangle;

import si.um.feri.dukaric.common.GameManager;
import si.um.feri.dukaric.common.Mappers;
import si.um.feri.dukaric.ecs.component.BarrierComponent;
import si.um.feri.dukaric.ecs.component.BoundsComponent;
import si.um.feri.dukaric.ecs.component.ChickenComponent;
import si.um.feri.dukaric.ecs.component.CornComponent;
import si.um.feri.dukaric.ecs.system.passive.EntityFactorySystem;
import si.um.feri.dukaric.ecs.system.passive.SoundSystem;

public class CollisionSystem extends EntitySystem {

    private static final Family CHICKEN_FAMILY = Family.all(ChickenComponent.class, BoundsComponent.class).get();
    private static final Family CORN_FAMILY = Family.all(CornComponent.class, BoundsComponent.class).get();
    private static final Family BARRIER_FAMILY = Family.all(BarrierComponent.class, BoundsComponent.class).get();

    private SoundSystem soundSystem;
    private EntityFactorySystem factory;

    public CollisionSystem() {
    }

    @Override
    public void addedToEngine(Engine engine) {
        soundSystem = engine.getSystem(SoundSystem.class);
        factory = engine.getSystem(EntityFactorySystem.class);
    }

    @Override
    public void update(float deltaTime) {
        if (GameManager.INSTANCE.isGameOver()) return;

        ImmutableArray<Entity> chickens = getEngine().getEntitiesFor(CHICKEN_FAMILY);
        ImmutableArray<Entity> corns = getEngine().getEntitiesFor(CORN_FAMILY);
        ImmutableArray<Entity> barriers = getEngine().getEntitiesFor(BARRIER_FAMILY);

        for (Entity chickenEntity : chickens) {
            Rectangle chickenBounds = Mappers.BOUNDS.get(chickenEntity).rectangle;

            // kokos + koruza -> tocke, zvok, eksplozija delcev
            for (Entity cornEntity : corns) {
                CornComponent corn = Mappers.CORN.get(cornEntity);
                if (corn.hit) continue;

                Rectangle cornBounds = Mappers.BOUNDS.get(cornEntity).rectangle;
                if (Intersector.overlaps(chickenBounds, cornBounds)) {
                    corn.hit = true;
                    GameManager.INSTANCE.incResult();
                    soundSystem.eat();
                    factory.createCornBurst(
                            cornBounds.x + cornBounds.width / 2f,
                            cornBounds.y + cornBounds.height / 2f
                    );
                    getEngine().removeEntity(cornEntity);
                }
            }

            // kokos + ovira (lisica/sekira) -> skoda
            for (Entity barrierEntity : barriers) {
                BarrierComponent barrier = Mappers.BARRIER.get(barrierEntity);
                if (barrier.hit) continue;

                Rectangle barrierBounds = Mappers.BOUNDS.get(barrierEntity).rectangle;
                if (Intersector.overlaps(chickenBounds, barrierBounds)) {
                    barrier.hit = true;
                    GameManager.INSTANCE.damage(barrier.damage);
                    soundSystem.damage();
                    getEngine().removeEntity(barrierEntity);
                }
            }
        }
    }
}
