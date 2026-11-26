package si.um.feri.dukaric.ecs.system.passive;

import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.gdx.audio.Sound;

import si.um.feri.dukaric.common.Assets;

public class SoundSystem extends EntitySystem {

    private final Assets assets;

    private Sound eatSound;
    private Sound damageSound;

    public SoundSystem(Assets assets) {
        this.assets = assets;
        setProcessing(false); // passive system
        init();
    }

    private void init() {
        eatSound = assets.eatSound;
        damageSound = assets.damageSound;
    }

    public void eat() {
        eatSound.play();
    }

    public void damage() {
        damageSound.play();
    }
}
