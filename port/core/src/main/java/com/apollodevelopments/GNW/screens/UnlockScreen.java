package com.apollodevelopments.GNW.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.StretchViewport;
import com.apollodevelopments.GNW.GtwGame;
import com.apollodevelopments.GNW.audio.Sounds;

/** "Unlock the full war": the one {@code full_game} purchase. No ads on this screen. */
public class UnlockScreen extends ScreenAdapter {

    private final GtwGame game;
    private final Runnable back;
    private final Stage stage;
    private final TextButton buy;
    private final TextButton backButton;
    private final Label status;
    private int seenSerial;
    private boolean shownOwned;

    /** @param back where Back / Continue goes (usually a fresh copy of the screen that sent us here) */
    public UnlockScreen(final GtwGame game, Runnable back) {
        this.game = game;
        this.back = back;
        this.stage = new Stage(new StretchViewport(GtwGame.UI_WIDTH, GtwGame.UI_HEIGHT), game.batch);
        this.seenSerial = game.storeStatusSerial();
        Table root = new Table();
        root.setFillParent(true);
        root.defaults().pad(10f);

        root.add(new Label("Unlock the full war", game.skin, "title")).padBottom(24f);
        root.row();
        String[] perks = {
                "Every nation, as player and as opponent",
                "Alliances for you and for the enemy",
                "No ads",
        };
        for (String perk : perks) {
            Label line = new Label("+ " + perk, game.skin);
            line.setColor(new Color(1f, 0.9f, 0.2f, 1f));
            root.add(line).left().padLeft(40f);
            root.row();
        }
        root.add(new Label("One-time purchase. Restore it any time from Settings.", game.skin)).padTop(12f);
        root.row();

        buy = button(buyCaption(), new Runnable() {
            @Override public void run() {
                if (!game.isFullGame()) {
                    status.setText("Opening Google Play...");
                    game.store.buyFullGame();
                }
            }
        });
        root.add(buy).size(900f, 130f).padTop(20f);
        root.row();
        Table small = new Table();
        small.add(button("Restore purchase", new Runnable() {
            @Override public void run() {
                status.setText("Checking purchases...");
                game.store.restorePurchases();
            }
        })).size(520f, 110f).pad(10f);
        backButton = button("Back", new Runnable() {
            @Override public void run() {
                back.run();
            }
        });
        small.add(backButton).size(420f, 110f).pad(10f);
        root.add(small);
        root.row();
        status = new Label("", game.skin);
        status.setAlignment(Align.center);
        status.setWrap(true);
        root.add(status).width(1500f);
        stage.addActor(root);
        refresh();
    }

    private String buyCaption() {
        if (game.isFullGame()) {
            return "Full game unlocked";
        }
        String price = game.store.fullGamePrice();
        return price == null ? "Unlock full game" : "Unlock full game - " + price;
    }

    private void refresh() {
        buy.setText(buyCaption());
        buy.setDisabled(game.isFullGame());
        if (game.isFullGame() && !shownOwned) {
            shownOwned = true;
            backButton.setText("Continue");
        }
        if (game.storeStatusSerial() != seenSerial) {
            seenSerial = game.storeStatusSerial();
            status.setText(game.storeStatus());
        }
    }

    private TextButton button(String caption, final Runnable action) {
        final TextButton button = new TextButton(caption, game.skin);
        button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (!button.isDisabled()) {
                    Sounds.playButton();
                    action.run();
                }
            }
        });
        return button;
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(new InputMultiplexer(stage, new InputAdapter() {
            @Override
            public boolean keyDown(int keycode) {
                if (keycode == com.badlogic.gdx.Input.Keys.BACK || keycode == com.badlogic.gdx.Input.Keys.ESCAPE) {
                    back.run();
                    return true;
                }
                return false;
            }
        }));
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        refresh();
        stage.act(delta);
        stage.draw();
    }

    @Override public void resize(int width, int height) { stage.getViewport().update(width, height, true); }

    @Override public void hide() { Gdx.input.setInputProcessor(null); }

    @Override public void dispose() { stage.dispose(); }
}
