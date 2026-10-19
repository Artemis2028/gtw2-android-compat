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
        this.p = new com.badlogic.gdx.Cj();
        this.q = new com.badlogic.gdx.d.Ca(new com.apollodevelopments.GNW.c.c.Cb(this));
        this.p.a(this.q);
        this.p.a(new com.apollodevelopments.GNW.common.e.a.Ca(this));
        this.n = new com.apollodevelopments.GNW.b.d.Ck();
        this.t = new com.badlogic.gdx.f.a.Ci();
        this.t.b = new com.badlogic.gdx.utils.c.Cb(c, d);
        this.p.a(this.t);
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

    /** Builds the battle HUD: a Pause button (always) and the Resume / Quit overlay (shown while paused). */
    private void e() {
        this.t.d();
        com.badlogic.gdx.f.a.a.Ce ce = new com.badlogic.gdx.f.a.a.Ce();
        ce.J = true;
        // Pause control — top-right, always visible so players can find it without the Back key.
        com.apollodevelopments.GNW.c.a.Cc pause = new com.apollodevelopments.GNW.c.a.Cc(160, 100, "Pause",
                com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s30.h);
        pause.a(new com.badlogic.gdx.f.a.Cg() {
            @Override public final boolean a() {
                com.apollodevelopments.GNW.c.Caj.this.pauseBattle();
                return true;
            }
        });
        ce.c(pause).m().l().i().e(20.0f).g(20.0f);
        ce.i();
        // Resume / Quit — only receive clicks while paused (Cak/Cal already check this.i).
        com.apollodevelopments.GNW.c.a.Cc resume = new com.apollodevelopments.GNW.c.a.Cc("Resume", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s30.h, new com.badlogic.gdx.graphics.Cb(0.0f, 0.13f, 0.15f, 1.0f));
        resume.a(new com.apollodevelopments.GNW.c.Cak(this, resume));
        ce.c(resume).m().h().k();
        ce.i();
        com.apollodevelopments.GNW.c.a.Cc quit = new com.apollodevelopments.GNW.c.a.Cc("Quit to menu", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s30.h, new com.badlogic.gdx.graphics.Cb(0.0f, 0.13f, 0.15f, 1.0f));
        quit.a(new com.apollodevelopments.GNW.c.Cal(this, resume));
        ce.c(quit).m().h().i();
        this.t.a(ce);
        this.p.a(this.t);
    }

    /** Freeze the battle clock, AI and missiles (Back key, Pause button, or app background). */
    public final void pauseBattle() {
        this.i = true;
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
        e();
        this.i = false;
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void b(float f) {
        this.f.a();
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis() - this.r;
        this.r = java.lang.System.currentTimeMillis();
        if (!this.i) {
            if (this.l.a()) {
                a(4);
                this.e.a(com.apollodevelopments.GNW.common.e.Ca.gameOver, this.s);
            }
            this.l.a(jCurrentTimeMillis);
            if (!this.n.b.a()) {
                this.m.a(this.l);
            }
        }
        a(true);
        f();
        a(false);
        f();
        // Stage is always drawn so the Pause button stays reachable; Resume/Quit only act when paused.
        this.t.c();
        this.t.a();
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
        this.p = new com.badlogic.gdx.Cj();
        this.q = new com.badlogic.gdx.d.Ca(new com.apollodevelopments.GNW.c.c.Cb(this));
        this.p.a(this.q);
        this.p.a(new com.apollodevelopments.GNW.common.e.a.Ca(this));
        this.p.a(this.t);
        com.badlogic.gdx.Cf.d.a(this.p);
        com.badlogic.gdx.Cf.d.a(true);
    }

    @Override // com.badlogic.gdx.Co
    public final void a(int i, int i2) {
        this.t.b.a(i, i2);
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
        if (!this.i) {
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
        if (!this.i) {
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
        if (this.i) {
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
        if (this.i) {
            this.e.a(com.apollodevelopments.GNW.common.e.Ca.menu, new java.lang.Object[0]);
        } else {
            this.i = true;
        }
    }
}
