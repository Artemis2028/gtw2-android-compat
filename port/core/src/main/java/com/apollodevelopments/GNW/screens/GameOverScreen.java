package com.apollodevelopments.GNW.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.StretchViewport;
import com.apollodevelopments.GNW.GtwGame;
import com.apollodevelopments.GNW.audio.Sounds;
import com.apollodevelopments.GNW.saves.SaveSlots;
import com.apollodevelopments.GNW.sim.Match;
import com.apollodevelopments.GNW.sim.Player;
import com.apollodevelopments.GNW.stats.MatchStats;

/** Post-match summary. The original "Defated" caption is kept verbatim. */
public class GameOverScreen extends ScreenAdapter {

    private final GtwGame game;
    private final Stage stage;
    private final Match match;

    public GameOverScreen(GtwGame game, Match match) {
        this.game = game;
        this.match = match;
        this.stage = new Stage(new StretchViewport(GtwGame.UI_WIDTH, GtwGame.UI_HEIGHT), game.batch);
        Table root = new Table();
        root.setFillParent(true);
        root.defaults().pad(6f);

        root.add(new Label("DEFCON " + match.defcon, game.skin, "title")).colspan(2).padBottom(12f);
        root.row();
        root.add(new Label("Losses:", game.skin)).colspan(2).left().padLeft(80f);
        root.row();

        for (Player side : match.sides) {
            MatchStats stats = MatchStats.of(side);
            Label name = new Label(stats.name, game.skin);
            root.add(name).left().padLeft(80f);
            Label flag = new Label(stats.defeated ? "Defated" : "", game.skin);
            flag.setColor(Color.YELLOW);
            root.add(flag).left().padLeft(24f);
            root.row();
            addRow(root, "Launches", stats.launchesLabel());
            addRow(root, "Casualties", stats.casualtiesLabel());
            addRow(root, "Cities", stats.citiesLabel());
            addRow(root, "Silos", stats.silosLabel());
            addRow(root, "Submarines", stats.subsLabel());
            addRow(root, "Bombers", stats.bombersLabel());
            root.row();
        }

        // Original c.Caf: "<" when the player was defeated, ">" otherwise; both
        // run the same continue (DEFCON++ only if not defeated, reset, save, prep).
        final boolean playerDefeated = match.player().defeated();
        TextButton next = button(playerDefeated ? "<" : ">", new Runnable() {
            @Override public void run() {
                nextRound();
            }
        });
        if (game.isFullGame()) {
            root.add(next).colspan(2).size(150f, 120f).padTop(16f);
        } else {
            // Free game: the unlock offer sits next to continue, on the results
            // screen itself. The capped interstitial only comes after continue,
            // so the two never land back to back.
            Table row = new Table();
            TextButton unlock = button("Unlock the full war", new Runnable() {
                @Override public void run() {
                    game.setScreen(new UnlockScreen(game, new Runnable() {
                        @Override public void run() {
                            game.setScreen(new GameOverScreen(game, match));
                        }
                    }));
                }
            });
            unlock.getLabel().setColor(1f, 0.9f, 0.2f, 1f);
            row.add(unlock).size(640f, 120f).padRight(40f);
            row.add(next).size(150f, 120f);
            root.add(row).colspan(2).padTop(16f);
        }

        stage.addActor(root);
    }

    /** Original {@code c.Caf.a}: increment unless defeated, reset every side, save, prep. */
    private void nextRound() {
        match.nextRound();
        try {
            SaveSlots.saveCurrent(match);
        } catch (RuntimeException e) {
            Gdx.app.error("GTW", "save", e);
        }
        game.setScreen(new PrepScreen(game, match));
        game.showInterstitialAtBreak();
    }

    private void addRow(Table root, String label, String value) {
        root.add(new Label(label, game.skin)).left().padLeft(120f);
        root.add(new Label(value, game.skin)).left().padLeft(24f);
        root.row();
    }

    private TextButton button(String caption, final Runnable action) {
        TextButton button = new TextButton(caption, game.skin);
        button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Sounds.playButton();
                action.run();
            }
        });
        return button;
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(new com.badlogic.gdx.InputMultiplexer(stage, new com.badlogic.gdx.InputAdapter() {
            @Override
            public boolean keyDown(int keycode) {
                if (keycode == com.badlogic.gdx.Input.Keys.BACK || keycode == com.badlogic.gdx.Input.Keys.ESCAPE) {
                    game.setScreen(new MenuScreen(game));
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
        stage.act(delta);
        stage.draw();
    }

    @Override public void resize(int width, int height) { stage.getViewport().update(width, height, true); }

    @Override
    public void hide() {
        Gdx.input.setInputProcessor(null);
    }

    @Override public void dispose() { stage.dispose(); }
}
