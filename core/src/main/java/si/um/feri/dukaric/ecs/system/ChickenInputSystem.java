package si.um.feri.dukaric.ecs.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

import si.um.feri.dukaric.common.GameManager;
import si.um.feri.dukaric.common.Mappers;
import si.um.feri.dukaric.config.GameConfig;
import si.um.feri.dukaric.ecs.component.ChickenComponent;
import si.um.feri.dukaric.ecs.component.MovementComponentXYR;
import si.um.feri.dukaric.ecs.component.ParticleComponent;
import si.um.feri.dukaric.ecs.component.PositionComponent;

// namesto RocketInputSystem: tipke levo/desno -> hitrost kokosi + nagib + prah
public class ChickenInputSystem extends IteratingSystem {

    private static final Family FAMILY = Family.all(
            ChickenComponent.class,
            MovementComponentXYR.class,
            PositionComponent.class
    ).get();

    public ChickenInputSystem() {
        super(FAMILY);
    }

    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        ChickenComponent chicken = Mappers.CHICKEN.get(entity);
        MovementComponentXYR movement = Mappers.MOVEMENT.get(entity);
        PositionComponent position = Mappers.POSITION.get(entity);

        movement.xSpeed = 0;
        position.r = 0;     // brez premika levo/desno kokos stoji naravnost

        // po koncu igre kokos ne sprejema ukazov (sicer bi se zamrznjena kokos se nagibala)
        if (!GameManager.INSTANCE.isGameOver()) {
            if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
                movement.xSpeed = -GameConfig.CHICKEN_SPEED;
                position.r = GameConfig.CHICKEN_TILT;
            } else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
                movement.xSpeed = GameConfig.CHICKEN_SPEED;
                position.r = -GameConfig.CHICKEN_TILT;
            }
        }

        chicken.moving = movement.xSpeed != 0;
        updateDust(entity, chicken);
    }

    // prah se prizge, ko kokos zacne teci, in ugasne (pocasi izzveni), ko se ustavi
    private void updateDust(Entity entity, ChickenComponent chicken) {
        ParticleComponent particle = Mappers.PARTICLE.get(entity);
        if (particle != null && particle.effect != null) {
            if (chicken.moving && !chicken.wasMoving) particle.effect.start();
            if (!chicken.moving && chicken.wasMoving) particle.effect.allowCompletion();
        }
        chicken.wasMoving = chicken.moving;
    }
}
