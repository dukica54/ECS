package si.um.feri.dukaric.ecs.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.ParticleEffectPool.PooledEffect;
import com.badlogic.gdx.utils.Pool;

// sistem delcev, ki pripada entiteti (prah za kokosjo, eksplozija koruze ...)
public class ParticleComponent implements Component, Pool.Poolable {

    public ParticleEffect effect;

    // zamik efekta glede na PositionComponent entitete
    public float offsetX;
    public float offsetY;

    // true = ko se efekt konca, ParticleSystem odstrani celo entiteto (enkratni efekti)
    public boolean removeWhenComplete;

    @Override
    public void reset() {
        // efekt iz ParticleEffectPool vrnemo nazaj v pool
        if (effect instanceof PooledEffect) {
            ((PooledEffect) effect).free();
        }
        effect = null;
        offsetX = 0;
        offsetY = 0;
        removeWhenComplete = false;
    }
}
