package si.um.feri.dukaric.common;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

// vsi viri igre na enem mestu (prenesen razred Assets iz OOP verzije)
// slike, zvoki, font in delci se nalozijo enkrat v load() in sprostijo v dispose()
public class Assets {

    private Texture backgroundTexture;
    private Texture chickenTexture;
    private Texture cornTexture;
    private Texture foxTexture;
    private Texture axeTexture;

    // TextureRegion, ker ga RenderSystem rise z rotacijo (TextureComponent hrani region)
    public TextureRegion background;
    public TextureRegion chicken;
    public TextureRegion corn;
    public TextureRegion fox;
    public TextureRegion axe;

    public Sound eatSound;
    public Sound damageSound;

    public BitmapFont font;

    // predlogi za sisteme delcev
    public ParticleEffect dustEffect;
    public ParticleEffect cornBurstEffect;

    public void load() {
        backgroundTexture = new Texture("images/background.png");
        chickenTexture = new Texture("images/chicken.png");
        cornTexture = new Texture("images/corn.png");
        foxTexture = new Texture("images/fox.png");
        axeTexture = new Texture("images/axe.png");

        background = new TextureRegion(backgroundTexture);
        chicken = new TextureRegion(chickenTexture);
        corn = new TextureRegion(cornTexture);
        fox = new TextureRegion(foxTexture);
        axe = new TextureRegion(axeTexture);

        eatSound = Gdx.audio.newSound(Gdx.files.internal("sounds/eating.wav"));
        damageSound = Gdx.audio.newSound(Gdx.files.internal("sounds/damage.wav"));

        font = new BitmapFont(Gdx.files.internal("fonts/arial-32.fnt"));

        // drugi parameter = mapa, v kateri je slika delca (particle.png)
        dustEffect = new ParticleEffect();
        dustEffect.load(Gdx.files.internal("particles/dust.p"), Gdx.files.internal("particles"));

        cornBurstEffect = new ParticleEffect();
        cornBurstEffect.load(Gdx.files.internal("particles/corn_burst.p"), Gdx.files.internal("particles"));
    }

    public void dispose() {
        backgroundTexture.dispose();
        chickenTexture.dispose();
        cornTexture.dispose();
        foxTexture.dispose();
        axeTexture.dispose();
        eatSound.dispose();
        damageSound.dispose();
        font.dispose();
        dustEffect.dispose();
        cornBurstEffect.dispose();
    }
}
