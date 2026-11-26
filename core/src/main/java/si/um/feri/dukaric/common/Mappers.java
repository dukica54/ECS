package si.um.feri.dukaric.common;

import com.badlogic.ashley.core.ComponentMapper;

import si.um.feri.dukaric.ecs.component.BarrierComponent;
import si.um.feri.dukaric.ecs.component.BoundsComponent;
import si.um.feri.dukaric.ecs.component.ChickenComponent;
import si.um.feri.dukaric.ecs.component.CornComponent;
import si.um.feri.dukaric.ecs.component.DimensionComponent;
import si.um.feri.dukaric.ecs.component.MovementComponentXYR;
import si.um.feri.dukaric.ecs.component.ParticleComponent;
import si.um.feri.dukaric.ecs.component.PositionComponent;
import si.um.feri.dukaric.ecs.component.TextureComponent;
import si.um.feri.dukaric.ecs.component.ZOrderComponent;

// ComponentMapper = hiter dostop do komponente entitete (O(1), po indeksu tipa komponente)
public final class Mappers {

    public static final ComponentMapper<ChickenComponent> CHICKEN =
            ComponentMapper.getFor(ChickenComponent.class);

    public static final ComponentMapper<CornComponent> CORN =
            ComponentMapper.getFor(CornComponent.class);

    public static final ComponentMapper<BarrierComponent> BARRIER =
            ComponentMapper.getFor(BarrierComponent.class);

    public static final ComponentMapper<BoundsComponent> BOUNDS =
            ComponentMapper.getFor(BoundsComponent.class);

    public static final ComponentMapper<DimensionComponent> DIMENSION =
            ComponentMapper.getFor(DimensionComponent.class);

    public static final ComponentMapper<MovementComponentXYR> MOVEMENT =
            ComponentMapper.getFor(MovementComponentXYR.class);

    public static final ComponentMapper<PositionComponent> POSITION =
            ComponentMapper.getFor(PositionComponent.class);

    public static final ComponentMapper<TextureComponent> TEXTURE =
            ComponentMapper.getFor(TextureComponent.class);

    public static final ComponentMapper<ZOrderComponent> Z_ORDER =
            ComponentMapper.getFor(ZOrderComponent.class);

    public static final ComponentMapper<ParticleComponent> PARTICLE =
            ComponentMapper.getFor(ParticleComponent.class);

    private Mappers() {
    }
}
