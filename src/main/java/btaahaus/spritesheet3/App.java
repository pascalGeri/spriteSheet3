package btaahaus.spritesheet3;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.texture.Texture;
import java.util.Map;
import javafx.scene.input.KeyCode;

/**
 * JavaFX App
 */
public class App extends GameApplication {

    public Entity player;
    public Entity theDude;

    @Override
    protected void initSettings(GameSettings settings) {
        settings.setTitle("Ein erstes SpriteSheet");
        settings.setWidth(800);
        settings.setHeight(600);
        settings.setVersion("0.1");
    }

    @Override
    protected void initGame() {
        System.out.println(
                getClass().getResource("/assets/textures/dude.png")
        );
        Texture rocket = FXGL.texture("rocket.png", 30, 50);

        player = FXGL.entityBuilder()
                .at(400, 300)
                .viewWithBBox(rocket)
                .with(new MovingComponent())
                .buildAndAttach();
        theDude = FXGL.entityBuilder()
                .at(200, 100)
                .with(new SpriteSheetComponent())
                .buildAndAttach();
    }

    @Override
    protected void initInput() {
        FXGL.onKey(KeyCode.W, () -> {
            player.getComponent(MovingComponent.class).up();
        });
        FXGL.onKey(KeyCode.S, () -> {
            player.getComponent(MovingComponent.class).down();
        });
        FXGL.onKey(KeyCode.A, () -> {
            player.getComponent(MovingComponent.class).left();
        });
        FXGL.onKey(KeyCode.D, () -> {
            player.getComponent(MovingComponent.class).right();
        });
        FXGL.onKey(KeyCode.LEFT, () -> {
            theDude.getComponent(SpriteSheetComponent.class).moveLeft();
        });
        FXGL.onKey(KeyCode.RIGHT, () -> {
            theDude.getComponent(SpriteSheetComponent.class).moveRight();
        });
    }

    @Override
    protected void initUI() {
        System.out.println(
                getClass().getResource("/assets/textures/dude.png")
        );
        Texture rocket2 = FXGL.texture("rocket.png");
        FXGL.addUINode(rocket2, 100, 100);
    }

    @Override
    protected void initGameVars(Map<String, Object> vars) {
        vars.put("lifes", 10);
    }

    public static void main(String[] args) {
        launch(args);
    }

}
