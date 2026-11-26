package si.um.feri.dukaric.ecs.system;

import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.Viewport;

import si.um.feri.dukaric.common.GameManager;
import si.um.feri.dukaric.config.GameConfig;

// HUD: zdravje (besedilo + rdec trak), tocke, GAME OVER
public class HudRenderSystem extends EntitySystem {

    private static final float PADDING = 20f;
    private static final float BAR_WIDTH = 200f;
    private static final float BAR_HEIGHT = 8f;

    private final SpriteBatch batch;
    private final ShapeRenderer renderer;
    private final Viewport hudViewport;
    private final BitmapFont font;
    private final GlyphLayout layout = new GlyphLayout();

    public HudRenderSystem(SpriteBatch batch, ShapeRenderer renderer, Viewport hudViewport, BitmapFont font) {
        this.batch = batch;
        this.renderer = renderer;
        this.hudViewport = hudViewport;
        this.font = font;
    }

    @Override
    public void update(float deltaTime) {
        GameManager gm = GameManager.INSTANCE;
        float top = hudViewport.getWorldHeight() - PADDING;

        hudViewport.apply();
        batch.setProjectionMatrix(hudViewport.getCamera().combined);
        batch.begin();

        font.setColor(Color.RED);
        font.draw(batch, "HEALTH: " + gm.getHealth(), PADDING, top);

        font.setColor(Color.YELLOW);
        font.draw(batch, "SCORE: " + gm.getResult(), PADDING, top - 60f);

        if (gm.isGameOver()) {
            drawCentered("GAME OVER", Color.RED);
        }

        batch.end();

        // trak zdravja (ShapeRenderer ne sme risati med batch.begin/end)
        renderer.setProjectionMatrix(hudViewport.getCamera().combined);
        renderer.begin(ShapeRenderer.ShapeType.Filled);
        renderer.setColor(Color.RED);
        renderer.rect(PADDING, top - 45f, BAR_WIDTH * gm.getHealth() / GameConfig.MAX_HEALTH, BAR_HEIGHT);
        renderer.end();
    }

    // besedilo na sredini zaslona
    private void drawCentered(String text, Color color) {
        font.setColor(color);
        layout.setText(font, text);
        float x = (hudViewport.getWorldWidth() - layout.width) / 2f;
        float y = (hudViewport.getWorldHeight() + layout.height) / 2f;
        font.draw(batch, layout, x, y);
    }
}
