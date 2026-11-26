package si.um.feri.dukaric.ecs.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;

import si.um.feri.dukaric.common.Mappers;
import si.um.feri.dukaric.ecs.component.ParticleComponent;
import si.um.feri.dukaric.ecs.component.PositionComponent;

// NOV sistem: posodobi in narise vse sisteme delcev (prah za kokosjo, eksplozije koruze)
public class ParticleSystem extends IteratingSystem {

    private static final Family FAMILY = Family.all(
            ParticleComponent.class,
            PositionComponent.class
    ).get();

    private final SpriteBatch batch;
    private final Viewport viewport;

    public ParticleSystem(SpriteBatch batch, Viewport viewport) {
        super(FAMILY);
        this.batch = batch;
        this.viewport = viewport;
    }

    @Override
    public void update(float deltaTime) {   // en begin/end za vse efekte (kot RenderSystem)
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        batch.begin();

        super.update(deltaTime);    // za vsako entiteto poklice processEntity

        batch.end();
    }

    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        ParticleComponent particle = Mappers.PARTICLE.get(entity);
        PositionComponent position = Mappers.POSITION.get(entity);

        // efekt sledi entiteti (npr. prah sledi kokosi)
        particle.effect.setPosition(position.x + particle.offsetX, position.y + particle.offsetY);
        particle.effect.update(deltaTime);
        particle.effect.draw(batch);

        // enkratni efekt (eksplozija koruze) se po koncu odstrani
        // -> PooledEngine poklice ParticleComponent.reset(), ki vrne efekt v ParticleEffectPool
        if (particle.removeWhenComplete && particle.effect.isComplete()) {
            getEngine().removeEntity(entity);
        }
    }
}
