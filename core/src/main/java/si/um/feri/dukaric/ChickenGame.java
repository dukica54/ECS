package si.um.feri.dukaric;

import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.PooledEngine;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Logger;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import si.um.feri.dukaric.common.Assets;
import si.um.feri.dukaric.common.GameManager;
import si.um.feri.dukaric.config.GameConfig;
import si.um.feri.dukaric.ecs.system.BarrierSpawnSystem;
import si.um.feri.dukaric.ecs.system.BoundsSystem;
import si.um.feri.dukaric.ecs.system.ChickenInputSystem;
import si.um.feri.dukaric.ecs.system.CleanUpSystem;
import si.um.feri.dukaric.ecs.system.CollisionSystem;
import si.um.feri.dukaric.ecs.system.CornSpawnSystem;
import si.um.feri.dukaric.ecs.system.HudRenderSystem;
import si.um.feri.dukaric.ecs.system.MovementSystem;
import si.um.feri.dukaric.ecs.system.ParticleSystem;
import si.um.feri.dukaric.ecs.system.RenderSystem;
import si.um.feri.dukaric.ecs.system.WorldWrapSystem;
import si.um.feri.dukaric.ecs.system.debug.DebugCameraSystem;
import si.um.feri.dukaric.ecs.system.debug.DebugInputSystem;
import si.um.feri.dukaric.ecs.system.debug.DebugRenderSystem;
import si.um.feri.dukaric.ecs.system.debug.GridRenderSystem;
import si.um.feri.dukaric.ecs.system.debug.support.ViewportUtils;
import si.um.feri.dukaric.ecs.system.passive.EntityFactorySystem;
import si.um.feri.dukaric.ecs.system.passive.SoundSystem;
import si.um.feri.dukaric.ecs.system.passive.StartUpSystem;

// preimenovan AstronautGame
public class ChickenGame extends ApplicationAdapter {

    private static final Logger log = new Logger(ChickenGame.class.getSimpleName(), Logger.DEBUG);

    private Assets assets;
    private SpriteBatch batch;

    private OrthographicCamera camera;
    private Viewport viewport;
    private Viewport hudViewport;
    private ShapeRenderer renderer;
    private PooledEngine engine;
    private boolean debug = true;

    @Override
    public void create() {
        Gdx.app.setLogLevel(Application.LOG_DEBUG);
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        viewport = new FitViewport(GameConfig.WIDTH, GameConfig.HEIGHT, camera);
        hudViewport = new FitViewport(GameConfig.HUD_WIDTH, GameConfig.HUD_HEIGHT);
        renderer = new ShapeRenderer();

        // vse vire (slike, zvoke, font, delce) nalozimo enkrat na zacetku
        assets = new Assets();
        assets.load();

        engine = new PooledEngine();

        // 'passive' systems
        engine.addSystem(new EntityFactorySystem(assets));
        engine.addSystem(new SoundSystem(assets));
        engine.addSystem(new StartUpSystem());  // called only at the start, to generate first entities

        // 'active' systems (vrstni red dodajanja = vrstni red izvajanja)
        engine.addSystem(new ChickenInputSystem());
        engine.addSystem(new MovementSystem());
        engine.addSystem(new WorldWrapSystem());
        engine.addSystem(new BoundsSystem());
        engine.addSystem(new CornSpawnSystem());
        engine.addSystem(new BarrierSpawnSystem());
        engine.addSystem(new CleanUpSystem());
        engine.addSystem(new CollisionSystem());
        engine.addSystem(new RenderSystem(batch, viewport));
        engine.addSystem(new ParticleSystem(batch, viewport));
        engine.addSystem(new HudRenderSystem(batch, renderer, hudViewport, assets.font));

        // debug systems
        if (debug) {
            ViewportUtils.DEFAULT_CELL_SIZE = (int) GameConfig.COLUMN_WIDTH;   // ena celica = en stolpec
            engine.addSystem(new GridRenderSystem(viewport, renderer));
            engine.addSystem(new DebugRenderSystem(viewport, renderer));
            engine.addSystem(new DebugCameraSystem(
                    GameConfig.WIDTH / 2, GameConfig.HEIGHT / 2,
                    camera
            ));
            engine.addSystem(new DebugInputSystem());   // F5 = mreza, F6 = meje (bounds)
        }

        GameManager.INSTANCE.resetResult();
        logAllSystemsInEngine();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
        hudViewport.update(width, height, true);
    }

    @Override
    public void render() {
        ScreenUtils.clear(Color.BLACK);

        if (Gdx.input.isKeyPressed(Input.Keys.ESCAPE)) Gdx.app.exit();

        // po koncu igre svet "zamrzne" (delta = 0), risanje pa tece naprej
        if (GameManager.INSTANCE.isGameOver()) {
            engine.update(0);
        } else {
            engine.update(Gdx.graphics.getDeltaTime());
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
        renderer.dispose();
        assets.dispose();
        engine.removeAllEntities();
    }

    public void logAllSystemsInEngine() {
        for (EntitySystem system : engine.getSystems()) {
            log.debug(system.getClass().getSimpleName());
        }
    }
}
