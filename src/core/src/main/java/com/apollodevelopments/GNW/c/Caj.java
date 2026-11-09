package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
public final class Caj extends com.apollodevelopments.GNW.c.Ca implements com.apollodevelopments.GNW.c.c.Ca {
    com.badlogic.gdx.graphics.a.Cf j;
    com.apollodevelopments.GNW.d.Ca k;
    com.apollodevelopments.GNW.b.d.Cl l;
    com.apollodevelopments.GNW.b.d.Ca m;
    com.apollodevelopments.GNW.b.d.Ck n;
    com.badlogic.gdx.graphics.g2d.Ch o;
    com.badlogic.gdx.Cj p;
    com.badlogic.gdx.d.Ca q;
    long r;
    com.apollodevelopments.GNW.a.Cg s;
    com.badlogic.gdx.f.a.Ci t;
    /** HUD stage with the Pause button (drawn while running); {@link #t} holds Resume / Quit (drawn while paused). */
    com.badlogic.gdx.f.a.Ci u;
    private com.apollodevelopments.GNW.c.BattlePause v;

    public Caj(com.apollodevelopments.GNW.Ca ca) {
        super(ca);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.apollodevelopments.GNW.c.Ca
    public final void c() {
        super.c();
        this.k = com.apollodevelopments.GNW.d.Ca.a();
        this.o = new com.badlogic.gdx.graphics.g2d.Ch();
        com.badlogic.gdx.math.Matrix4 matrix4 = new com.badlogic.gdx.math.Matrix4();
        new com.badlogic.gdx.math.Cl(1.0f, 0.0f, 0.0f);
        matrix4.a();
        this.o.b(matrix4);
        this.j = new com.badlogic.gdx.graphics.a.Cf((byte) 0);
        this.n = new com.apollodevelopments.GNW.b.d.Ck();
        this.t = new com.badlogic.gdx.f.a.Ci();
        this.t.b = new com.badlogic.gdx.utils.c.Cb(c, d);
        this.u = new com.badlogic.gdx.f.a.Ci();
        this.u.b = new com.badlogic.gdx.utils.c.Cb(c, d);
    }

    /** The one pause state behind the overlay, the frozen sim, Back and the Pause button. */
    public final com.apollodevelopments.GNW.c.BattlePause pause() {
        if (this.v == null) {
            this.v = new com.apollodevelopments.GNW.c.BattlePause();
        }
        return this.v;
    }

    /** The one battle stage drawn this frame: Resume / Quit while paused, the Pause button otherwise. */
    final com.badlogic.gdx.f.a.Ci drawnStage() {
        return pause().overlayVisible() ? this.t : this.u;
    }

    /** Battle input, front first: the visible stage's buttons, then map gestures, then Back. */
    private com.badlogic.gdx.Cj input() {
        com.badlogic.gdx.Cj cj = new com.badlogic.gdx.Cj();
        cj.a(new com.apollodevelopments.GNW.c.PauseGatedInput(this.u, this, false));
        cj.a(new com.apollodevelopments.GNW.c.PauseGatedInput(this.t, this, true));
        this.q = new com.badlogic.gdx.d.Ca(new com.apollodevelopments.GNW.c.c.Cb(this));
        cj.a(this.q);
        cj.a(new com.apollodevelopments.GNW.common.e.a.Ca(this));
        return cj;
    }

    private void a(com.apollodevelopments.GNW.a.Cg cg) {
        this.l = new com.apollodevelopments.GNW.b.d.Cl(cg.a);
        this.m = new com.apollodevelopments.GNW.b.d.Ca();
        for (com.apollodevelopments.GNW.a.Ci ci : cg.b) {
            for (com.apollodevelopments.GNW.b.Ca ca : ci.d) {
                if (ca instanceof com.apollodevelopments.GNW.b.Cf) {
                    ((com.apollodevelopments.GNW.b.Cf) ca).c = ci.e;
                }
            }
            if (ci instanceof com.apollodevelopments.GNW.a.Ca) {
                this.m.a((com.apollodevelopments.GNW.a.Ca) ci);
            } else if (ci instanceof com.apollodevelopments.GNW.a.Cf) {
                this.l.a(ci);
            }
            this.l.a(ci.d);
        }
        this.l.a(this.n);
        this.l.a(this.m);
    }

    /** Builds the Pause and 1x/2x/4x buttons (stage u, shown while running) and the Resume / Quit overlay (stage t, shown while paused). */
    private void e() {
        this.u.d();
        com.badlogic.gdx.f.a.a.Ce hud = new com.badlogic.gdx.f.a.a.Ce();
        hud.J = true;
        final com.apollodevelopments.GNW.c.a.Cc speedButton = new com.apollodevelopments.GNW.c.a.Cc(
                com.apollodevelopments.GNW.c.BattleHudLayout.SPEED_WIDTH,
                com.apollodevelopments.GNW.c.BattleHudLayout.SPEED_HEIGHT,
                pause().speedLabel(),
                com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s30.h);
        speedButton.a(new com.badlogic.gdx.f.a.Cg() {
            @Override public final boolean a() {
                com.apollodevelopments.GNW.c.Caj.this.pause().cycleSpeed();
                speedButton.setCaption(com.apollodevelopments.GNW.c.Caj.this.pause().speedLabel());
                return true;
            }
        });
        hud.c(speedButton).l().i().e(10.0f)
                .g(com.apollodevelopments.GNW.c.BattleHudLayout.PAD);
        com.apollodevelopments.GNW.c.a.Cc pauseButton = new com.apollodevelopments.GNW.c.a.Cc(
                com.apollodevelopments.GNW.c.BattleHudLayout.PAUSE_WIDTH,
                com.apollodevelopments.GNW.c.BattleHudLayout.PAUSE_HEIGHT,
                "Pause",
                com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s30.h);
        pauseButton.a(new com.badlogic.gdx.f.a.Cg() {
            @Override public final boolean a() {
                com.apollodevelopments.GNW.c.Caj.this.pauseBattle();
                return true;
            }
        });
        hud.c(pauseButton).m().l().i()
                .e(com.apollodevelopments.GNW.c.BattleHudLayout.PAD)
                .g(com.apollodevelopments.GNW.c.BattleHudLayout.PAD);
        addAiOffLabel(hud);
        this.u.a(hud);

        this.t.d();
        com.badlogic.gdx.f.a.a.Ce ce = new com.badlogic.gdx.f.a.a.Ce();
        ce.J = true;
        com.apollodevelopments.GNW.c.a.Cc resume = new com.apollodevelopments.GNW.c.a.Cc("Resume", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s30.h, new com.badlogic.gdx.graphics.Cb(0.0f, 0.13f, 0.15f, 1.0f));
        resume.a(new com.apollodevelopments.GNW.c.Cak(this, resume));
        ce.c(resume).m().h().k();
        ce.i();
        com.apollodevelopments.GNW.c.a.Cc quit = new com.apollodevelopments.GNW.c.a.Cc("Quit to menu", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s30.h, new com.badlogic.gdx.graphics.Cb(0.0f, 0.13f, 0.15f, 1.0f));
        quit.a(new com.apollodevelopments.GNW.c.Cal(this, resume));
        ce.c(quit).m().h().i();
        addAiOffLabel(ce);
        this.t.a(ce);
    }

    /** Small "AI OFF" badge on the battle HUD when the test switch is on, so screenshots prove it. */
    private void addAiOffLabel(com.badlogic.gdx.f.a.a.Ce table) {
        if (!com.apollodevelopments.GNW.c.AiOff.isOn()) {
            return;
        }
        table.i();
        com.apollodevelopments.GNW.c.a.Cc label = new com.apollodevelopments.GNW.c.a.Cc(
                140, 70, "AI OFF",
                com.apollodevelopments.GNW.b.e.Cg.s73,
                new com.badlogic.gdx.graphics.Cb(1.0f, 0.9f, 0.2f, 1.0f));
        table.c(label).l().i().e(20.0f).g(10.0f);
    }

    /** Freeze the battle clock, AI and missiles (Back key, Pause button, or app background). */
    public final void pauseBattle() {
        pause().pause();
        this.i = true;
    }

    /** Resume button: unfreeze with no catch-up for the paused time. */
    public final void resumeBattle() {
        pause().resume(java.lang.System.currentTimeMillis());
        this.i = false;
    }

    /** Quit to menu (button, or Back while paused). The next battle starts unpaused anyway. */
    public final void quitToMenu() {
        pause().quit();
        this.i = false;
        this.e.a(com.apollodevelopments.GNW.common.e.Ca.menu, new java.lang.Object[0]);
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void a(java.lang.Object... objArr) {
        int i;
        super.a(objArr);
        this.s = (com.apollodevelopments.GNW.a.Cg) objArr[0];
        for (com.apollodevelopments.GNW.a.Ci ci : this.s.b) {
            ci.k = ci.i.e();
        }
        com.apollodevelopments.GNW.a.Cg cg = this.s;
        com.apollodevelopments.GNW.a.Ce ce = new com.apollodevelopments.GNW.a.Ce();
        java.util.Iterator<com.apollodevelopments.GNW.a.Ci> it = cg.b.iterator();
        while (it.hasNext()) {
            ce.a(it.next());
        }
        com.apollodevelopments.GNW.b.d.Ck ck = this.n;
        ck.b = ce;
        ck.a.d();
        ck.a.a(new com.apollodevelopments.GNW.c.a.Cf(ce));
        ce.d = 5.0f;
        if (cg.d == null) {
            cg.d = new java.util.ArrayList();
        }
        java.util.Iterator<java.lang.String> it2 = cg.d.iterator();
        while (it2.hasNext()) {
            ce.a(it2.next());
        }
        a(cg);
        a(false);
        switch (com.apollodevelopments.GNW.c.Cam.a[this.s.a().e.ordinal()]) {
            case 1:
                i = -1;
                break;
            case 2:
            case 3:
                i = 1800;
                break;
            default:
                i = 0;
                break;
        }
        this.f.a.a(1440.0f, 10.0f, 960.0f);
        ((com.badlogic.gdx.graphics.Cl) this.f).n = 1.0f;
        com.badlogic.gdx.math.Cl cl = this.f.a;
        cl.a = i + cl.a;
        this.f.a();
        this.r = java.lang.System.currentTimeMillis();
        // Load prefs in this process even if Settings/sound have not been opened yet, then
        // copy the saved default onto the live speed *before* e() paints the HUD caption.
        com.apollodevelopments.GNW.settings.GameSettings.loadFromPrefs();
        int def = com.apollodevelopments.GNW.settings.GameSettings.get().defaultSpeed();
        pause().setDefaultSpeed(def);
        pause().setSpeed(def);
        e();
        // New battle: never inherit a pause from the last match or from the app's background trip.
        pause().start(this.r);
        this.i = false;
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void b(float f) {
        this.f.a();
        pause().step(java.lang.System.currentTimeMillis(), this.sim);
        this.i = pause().isPaused();
        a(true);
        f();
        a(false);
        f();
        // One state: the overlay shows exactly while the sim is frozen, the Pause button otherwise.
        com.badlogic.gdx.f.a.Ci stage = drawnStage();
        stage.c();
        stage.a();
        if (((com.badlogic.gdx.graphics.Cl) this.f).n <= 0.5f) {
            this.o.a();
            this.l.a(this.o, this.f);
            this.o.c();
        }
        java.util.Iterator<com.apollodevelopments.GNW.b.d.Cb> it = this.l.a.values().iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    /** The real battle behind {@link BattlePause#step}: map objects, missiles, DEFCON clock and AI. */
    private final com.apollodevelopments.GNW.c.BattlePause.Sim sim = new com.apollodevelopments.GNW.c.BattlePause.Sim() {
        @Override public boolean over() {
            return com.apollodevelopments.GNW.c.Caj.this.l.a();
        }

        @Override public void gameOver() {
            com.apollodevelopments.GNW.c.Caj.this.a(4);
            com.apollodevelopments.GNW.c.Caj.this.e.a(com.apollodevelopments.GNW.common.e.Ca.gameOver, com.apollodevelopments.GNW.c.Caj.this.s);
        }

        @Override public void advance(long ms) {
            com.apollodevelopments.GNW.c.Caj.this.l.a(ms);
        }

        @Override public boolean countdownRunning() {
            return com.apollodevelopments.GNW.c.Caj.this.n.b.a();
        }

        @Override public void ai() {
            if (com.apollodevelopments.GNW.c.AiOff.isOn()) {
                return;
            }
            com.apollodevelopments.GNW.c.Caj.this.m.a(com.apollodevelopments.GNW.c.Caj.this.l);
        }
    };

    private void f() {
        this.j.a(this.f);
        this.l.a(this.j, this.k);
        this.j.c();
    }

    private void a(boolean z) {
        this.l.a(z);
    }

    @Override // com.apollodevelopments.GNW.c.Ca, com.badlogic.gdx.Co
    public final void a() {
        this.p = input();
        com.badlogic.gdx.Cf.d.a(this.p);
        com.badlogic.gdx.Cf.d.a(true);
    }

    @Override // com.badlogic.gdx.Co
    public final void a(int i, int i2) {
        // Both stages: historically only the overlay (t) was resized, so the running HUD
        // (u, Pause button) kept an un-updated viewport and was never drawn or hittable.
        for (com.badlogic.gdx.f.a.Ci stage : com.apollodevelopments.GNW.c.BattleHudLayout.stagesToResize(this.t, this.u)) {
            if (stage != null && stage.b != null) {
                stage.b.a(i, i2);
            }
        }
    }

    @Override // com.badlogic.gdx.Co
    public final void b() {
        if (this.j != null) {
            this.j.b();
        }
        if (this.k != null) {
            this.k.b();
        }
        if (this.l != null) {
            this.l.b();
        }
        if (this.o != null) {
            this.o.b();
        }
    }

    @Override // com.apollodevelopments.GNW.c.c.Ca
    public final void a(float f, float f2) {
        if (!pause().isPaused()) {
            float f3 = ((com.badlogic.gdx.graphics.Cl) this.f).n;
            float f4 = ((f * f3) + this.f.a.a) - ((this.f.j * f3) / 2.0f);
            float f5 = ((f2 * f3) + this.f.a.c) - ((f3 * this.f.k) / 2.0f);
            if (f4 > 2880.0f) {
                f4 -= 2880.0f;
            }
            this.l.a(new com.badlogic.gdx.math.Cl(f4, 0.0f, f5));
        }
    }

    @Override // com.apollodevelopments.GNW.c.c.Ca
    public final void b(float f, float f2) {
        if (!pause().isPaused()) {
            float f3 = this.f.a.a;
            float f4 = this.f.a.c + ((((com.badlogic.gdx.graphics.Cl) this.f).n * this.f.k) / 2.0f);
            float f5 = this.f.a.c - ((((com.badlogic.gdx.graphics.Cl) this.f).n * this.f.k) / 2.0f);
            if (1440.0f > f3) {
                this.f.a.a = 4320.0f;
            } else if (f3 > 4320.0f) {
                this.f.a.a = 1440.0f;
            }
            if (1920.0f < f4 + f2 || 0.0f > f5 + f2) {
                f2 = 0.0f;
            }
            this.f.a(-f, f2);
        }
    }

    @Override // com.apollodevelopments.GNW.c.c.Ca
    public final boolean c(float f, float f2) {
        if (pause().isPaused()) {
            return false;
        }
        float f3 = ((com.badlogic.gdx.graphics.Cl) this.f).n - (((int) (f2 - f)) / 50000.0f);
        ((com.badlogic.gdx.graphics.Cl) this.f).n = f3 <= 1.0f ? f3 < 0.05f ? 0.05f : f3 : 1.0f;
        float f4 = this.f.a.c + ((((com.badlogic.gdx.graphics.Cl) this.f).n * this.f.k) / 2.0f);
        float f5 = this.f.a.c - ((((com.badlogic.gdx.graphics.Cl) this.f).n * this.f.k) / 2.0f);
        if (1920.0f < f4) {
            this.f.a(0.0f, 1920.0f - f4);
        } else if (0.0f > f5) {
            this.f.a(0.0f, -f5);
        }
        return true;
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void d() {
        // Back: same state as the Pause button. Pauses a running battle, quits from a paused one.
        if (pause().back()) {
            quitToMenu();
        } else {
            this.i = true;
        }
    }
}
