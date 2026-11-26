package si.um.feri.dukaric.ecs.system.passive;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.PooledEngine;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.ParticleEffectPool;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;

import si.um.feri.dukaric.common.Assets;
import si.um.feri.dukaric.config.GameConfig;
import si.um.feri.dukaric.ecs.component.BarrierComponent;
import si.um.feri.dukaric.ecs.component.BoundsComponent;
import si.um.feri.dukaric.ecs.component.ChickenComponent;
import si.um.feri.dukaric.ecs.component.CleanUpComponent;
import si.um.feri.dukaric.ecs.component.CornComponent;
import si.um.feri.dukaric.ecs.component.DimensionComponent;
import si.um.feri.dukaric.ecs.component.MovementComponentXYR;
import si.um.feri.dukaric.ecs.component.ParticleComponent;
import si.um.feri.dukaric.ecs.component.PositionComponent;
import si.um.feri.dukaric.ecs.component.TextureComponent;
import si.um.feri.dukaric.ecs.component.WorldWrapComponent;
import si.um.feri.dukaric.ecs.component.ZOrderComponent;

// "tovarna" entitet: edino mesto, kjer se sestavljajo entitete iz komponent
public class EntityFactorySystem extends EntitySystem {

    private static final int BACKGROUND_Z_ORDER = 0;
    private static final int CORN_Z_ORDER = 1;
    private static final int BARRIER_Z_ORDER = 2;
    private static final int CHICKEN_Z_ORDER = 3;

    private final Assets assets;

    private PooledEngine engine;
    private ParticleEffect dustEffect;                 // predloga za prah
    private ParticleEffectPool cornBurstPool;          // pool za eksplozije koruze

    // stolpca zadnje koruze in zadnje ovire, da se ne pojavita ena cez drugo
    private int lastCornColumn = -1;
    private int lastBarrierColumn = -1;

    public EntityFactorySystem(Assets assets) {
        this.assets = assets;
        setProcessing(false);   // passive system
        init();
    }

    private void init() {
        dustEffect = assets.dustEffect;
        cornBurstPool = new ParticleEffectPool(assets.cornBurstEffect, 5, 30);
    }

    @Override
    public void addedToEngine(Engine engine) {
        this.engine = (PooledEngine) engine;
    }

    // ==== entitete ====

    public void createBackground() {
        PositionComponent position = engine.createComponent(PositionComponent.class);   // (0, 0)

        DimensionComponent dimension = engine.createComponent(DimensionComponent.class);
        dimension.width = GameConfig.WIDTH;
        dimension.height = GameConfig.HEIGHT;

        TextureComponent texture = engine.createComponent(TextureComponent.class);
        texture.region = assets.background;

        ZOrderComponent zOrder = engine.createComponent(ZOrderComponent.class);
        zOrder.z = BACKGROUND_Z_ORDER;

        Entity entity = engine.createEntity();
        entity.add(position);
        entity.add(dimension);
        entity.add(texture);
        entity.add(zOrder);
        engine.addEntity(entity);
    }

    public void createChicken() {
        TextureRegion region = assets.chicken;

        DimensionComponent dimension = engine.createComponent(DimensionComponent.class);
        dimension.width = GameConfig.CHICKEN_WIDTH;
        dimension.height = heightFor(region, dimension.width);

        // vodoravno na sredini, navpicno malo nad spodnjim robom
        PositionComponent position = engine.createComponent(PositionComponent.class);
        position.x = GameConfig.WIDTH / 2f - dimension.width / 2f;
        position.y = GameConfig.CHICKEN_START_Y;

        BoundsComponent bounds = engine.createComponent(BoundsComponent.class);
        bounds.rectangle.setPosition(position.x, position.y);
        bounds.rectangle.setSize(dimension.width, dimension.height);

        MovementComponentXYR movement = engine.createComponent(MovementComponentXYR.class);

        ChickenComponent chicken = engine.createComponent(ChickenComponent.class);

        WorldWrapComponent worldWrap = engine.createComponent(WorldWrapComponent.class);

        TextureComponent texture = engine.createComponent(TextureComponent.class);
        texture.region = region;

        ZOrderComponent zOrder = engine.createComponent(ZOrderComponent.class);
        zOrder.z = CHICKEN_Z_ORDER;

        // prah za kokosjo: lastna kopija efekta, na zacetku ugasnjena (kokos stoji)
        ParticleComponent particle = engine.createComponent(ParticleComponent.class);
        particle.effect = new ParticleEffect(dustEffect);
        particle.effect.allowCompletion();
        particle.offsetX = dimension.width / 2f;
        particle.offsetY = GameConfig.DUST_OFFSET_Y;
        particle.removeWhenComplete = false;

        Entity entity = engine.createEntity();
        entity.add(position);
        entity.add(dimension);
        entity.add(bounds);
        entity.add(movement);
        entity.add(chicken);
        entity.add(worldWrap);
        entity.add(texture);
        entity.add(zOrder);
        entity.add(particle);
        engine.addEntity(entity);
    }

    public void createCorn() {
        TextureRegion region = assets.corn;

        DimensionComponent dimension = engine.createComponent(DimensionComponent.class);
        dimension.width = MathUtils.random(GameConfig.CORN_MIN_SIZE, GameConfig.CORN_MAX_SIZE);
        dimension.height = heightFor(region, dimension.width);

        lastCornColumn = randomColumnExcept(lastBarrierColumn);

        PositionComponent position = engine.createComponent(PositionComponent.class);
        position.x = xInColumn(lastCornColumn, dimension.width);
        position.y = GameConfig.HEIGHT;

        MovementComponentXYR movement = engine.createComponent(MovementComponentXYR.class);
        movement.ySpeed = -MathUtils.random(GameConfig.CORN_MIN_SPEED, GameConfig.CORN_MAX_SPEED);

        BoundsComponent bounds = engine.createComponent(BoundsComponent.class);
        bounds.rectangle.setPosition(position.x, position.y);
        bounds.rectangle.setSize(dimension.width, dimension.height);

        CornComponent corn = engine.createComponent(CornComponent.class);

        TextureComponent texture = engine.createComponent(TextureComponent.class);
        texture.region = region;

        ZOrderComponent zOrder = engine.createComponent(ZOrderComponent.class);
        zOrder.z = CORN_Z_ORDER;

        CleanUpComponent cleanUp = engine.createComponent(CleanUpComponent.class);

        Entity entity = engine.createEntity();
        entity.add(position);
        entity.add(dimension);
        entity.add(bounds);
        entity.add(movement);
        entity.add(corn);
        entity.add(texture);
        entity.add(zOrder);
        entity.add(cleanUp);
        engine.addEntity(entity);
    }

    // nakljucno lisica ali sekira; razlikujeta se samo po podatkih v komponentah
    public void createBarrier() {
        boolean fox = MathUtils.randomBoolean();

        TextureRegion region = fox ? assets.fox : assets.axe;

        DimensionComponent dimension = engine.createComponent(DimensionComponent.class);
        dimension.width = fox ? GameConfig.FOX_WIDTH : GameConfig.AXE_WIDTH;
        dimension.height = heightFor(region, dimension.width);

        lastBarrierColumn = randomColumnExcept(lastCornColumn);

        PositionComponent position = engine.createComponent(PositionComponent.class);
        position.x = xInColumn(lastBarrierColumn, dimension.width);
        position.y = GameConfig.HEIGHT;

        MovementComponentXYR movement = engine.createComponent(MovementComponentXYR.class);
        if (fox) {
            movement.ySpeed = -GameConfig.FOX_SPEED;
        } else {
            movement.ySpeed = -GameConfig.AXE_SPEED;
            // sekira se med padanjem vrti, vsaka z drugacno hitrostjo/smerjo
            movement.rSpeed = MathUtils.random(-GameConfig.AXE_MAX_ROTATION_SPEED, GameConfig.AXE_MAX_ROTATION_SPEED);
        }

        BoundsComponent bounds = engine.createComponent(BoundsComponent.class);
        bounds.rectangle.setPosition(position.x, position.y);
        bounds.rectangle.setSize(dimension.width, dimension.height);

        BarrierComponent barrier = engine.createComponent(BarrierComponent.class);
        barrier.damage = fox ? GameConfig.FOX_DAMAGE : GameConfig.AXE_DAMAGE;

        TextureComponent texture = engine.createComponent(TextureComponent.class);
        texture.region = region;

        ZOrderComponent zOrder = engine.createComponent(ZOrderComponent.class);
        zOrder.z = BARRIER_Z_ORDER;

        CleanUpComponent cleanUp = engine.createComponent(CleanUpComponent.class);

        Entity entity = engine.createEntity();
        entity.add(position);
        entity.add(dimension);
        entity.add(bounds);
        entity.add(movement);
        entity.add(barrier);
        entity.add(texture);
        entity.add(zOrder);
        entity.add(cleanUp);
        engine.addEntity(entity);
    }

    // enkratni efekt delcev na mestu pobrane koruze; entiteta ima samo pozicijo + delce
    public void createCornBurst(float x, float y) {
        PositionComponent position = engine.createComponent(PositionComponent.class);
        position.x = x;
        position.y = y;

        ParticleComponent particle = engine.createComponent(ParticleComponent.class);
        particle.effect = cornBurstPool.obtain();   // PooledEffect (ze resetiran in zagnan)
        particle.removeWhenComplete = true;

        Entity entity = engine.createEntity();
        entity.add(position);
        entity.add(particle);
        engine.addEntity(entity);
    }

    // ==== pomozne metode ====

    // ohrani razmerje slike: visina = sirina * (visina slike / sirina slike)
    private static float heightFor(TextureRegion region, float width) {
        return width * ((float) region.getRegionHeight() / region.getRegionWidth());
    }

    // objekt poljubne sirine postavi na sredino stolpca (stolpci so 1..COLUMNS)
    private static float xInColumn(int column, float width) {
        float columnCenter = column * GameConfig.COLUMN_WIDTH - GameConfig.COLUMN_WIDTH / 2f;
        return columnCenter - width / 2f;
    }

    private static int randomColumnExcept(int excluded) {
        int column;
        do {
            column = MathUtils.random(1, GameConfig.COLUMNS);
        } while (column == excluded);
        return column;
    }
}
