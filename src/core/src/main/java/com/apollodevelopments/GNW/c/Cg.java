package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
public final class Cg extends com.apollodevelopments.GNW.c.Cb {
    final int p;
    final int q;
    com.apollodevelopments.GNW.a.Cg r;
    com.apollodevelopments.GNW.a.Ci.Ia s;
    java.util.Map<com.apollodevelopments.GNW.a.Ci.Ia, com.badlogic.gdx.graphics.a.Cg> t;

    public Cg(com.apollodevelopments.GNW.Ca ca) {
        super(ca);
        this.p = 300;
        this.q = 140;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void c() {
        super.c();
        this.t = new java.util.HashMap();
        java.util.List<com.badlogic.gdx.graphics.a.Ce> listD = com.apollodevelopments.GNW.b.a.Ca.a().d();
        java.util.Map<java.lang.String, com.apollodevelopments.GNW.b.Cf> mapB = com.apollodevelopments.GNW.b.a.Ca.a().b();
        for (com.badlogic.gdx.graphics.a.Ce ce : listD) {
            com.apollodevelopments.GNW.b.Cf cf = mapB.get(((com.badlogic.gdx.graphics.a.c.Cb) ce.e.a(java.lang.Object.class)[0]).a);
            if (com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA.name().equalsIgnoreCase(cf.e)) {
                com.badlogic.gdx.graphics.a.Cg cg = new com.badlogic.gdx.graphics.a.Cg(ce);
                cg.g = cf;
                cg.f.a(-800.0f, 0.0f, 750.0f);
                if (!this.t.containsKey(com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA)) {
                    this.t.put(com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA, cg);
                }
            } else if (com.apollodevelopments.GNW.a.Ci.Ia.USA.name().equalsIgnoreCase(cf.e)) {
                com.badlogic.gdx.graphics.a.Cg cg2 = new com.badlogic.gdx.graphics.a.Cg(ce);
                cg2.g = cf;
                cg2.f.a(0.0f, 0.0f, 80.0f);
                this.t.put(com.apollodevelopments.GNW.a.Ci.Ia.USA, cg2);
            } else if (com.apollodevelopments.GNW.a.Ci.Ia.CHINA.name().equalsIgnoreCase(cf.e)) {
                com.badlogic.gdx.graphics.a.Cg cg3 = new com.badlogic.gdx.graphics.a.Cg(ce);
                cg3.g = cf;
                cg3.f.a(-200.0f, 0.0f, 50.0f);
                this.t.put(com.apollodevelopments.GNW.a.Ci.Ia.CHINA, cg3);
            }
        }
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void a(java.lang.Object... objArr) {
        super.a(objArr);
        if (objArr != null && (objArr[0] instanceof com.apollodevelopments.GNW.a.Cg)) {
            this.r = (com.apollodevelopments.GNW.a.Cg) objArr[0];
            this.o.d();
            com.badlogic.gdx.f.a.a.Ce ce = new com.badlogic.gdx.f.a.a.Ce();
            ce.J = true;
            com.badlogic.gdx.f.a.a.Cc.Ia ia = new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s73), com.apollodevelopments.GNW.b.e.Cg.s37.h);
            ce.c(new com.badlogic.gdx.f.a.a.Cc("Choose your opponent:", ia)).m().a(3).i().e(10.0f);
            ce.i();
            this.s = this.r.b.get(0).e;
            if (!this.s.equals(com.apollodevelopments.GNW.a.Ci.Ia.USA)) {
                ((com.apollodevelopments.GNW.c.a.Cc) ce.c(new com.apollodevelopments.GNW.c.a.Cc(300, 140, com.apollodevelopments.GNW.a.Ci.Ia.USA.name(), com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).a(640.0f).b(170.0f).c().c(170.0f).w).a(new com.apollodevelopments.GNW.c.Ch(this));
            } else {
                ce.c(new com.badlogic.gdx.f.a.a.Cc("", ia)).n().b().b(170.0f).c().c(170.0f);
            }
            if (!this.s.equals(com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA)) {
                ((com.apollodevelopments.GNW.c.a.Cc) ce.c(new com.apollodevelopments.GNW.c.a.Cc(300, 140, com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA.name(), com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).a(640.0f).b(170.0f).c().c(170.0f).w).a(new com.apollodevelopments.GNW.c.Ci(this));
            } else {
                ce.c(new com.badlogic.gdx.f.a.a.Cc("", ia)).n().a(2).b(170.0f).c();
            }
            if (!this.s.equals(com.apollodevelopments.GNW.a.Ci.Ia.CHINA)) {
                ((com.apollodevelopments.GNW.c.a.Cc) ce.c(new com.apollodevelopments.GNW.c.a.Cc(300, 140, com.apollodevelopments.GNW.a.Ci.Ia.CHINA.name(), com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).a(640.0f).b(170.0f).c().c(170.0f).w).a(new com.apollodevelopments.GNW.c.Cj(this));
            } else {
                ce.c(new com.badlogic.gdx.f.a.a.Cc("", ia)).n().b().b(300.0f).c().c(170.0f);
            }
            this.o.a(ce);
            return;
        }
        throw new java.lang.IllegalArgumentException("No new game bean");
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void b(float f) {
        super.b(f);
        this.j.a(this.f);
        for (com.apollodevelopments.GNW.a.Ci.Ia ia : com.apollodevelopments.GNW.a.Ci.Ia.values()) {
            if (!this.s.equals(ia)) {
                this.j.a(this.t.get(ia), com.apollodevelopments.GNW.c.b.Ca.a(ia, this.k));
            } else {
                this.j.a(this.t.get(ia), this.k.a(com.apollodevelopments.GNW.d.Ca.Ia.defaultBorder));
            }
        }
        this.j.c();
    }

    static void a(com.apollodevelopments.GNW.c.Cg cg, com.apollodevelopments.GNW.a.Ci.Ia ia) {
        cg.r.a(ia, com.apollodevelopments.GNW.a.Cg.a(ia), false);
        cg.e.a(com.apollodevelopments.GNW.common.e.Ca.game2, cg.r);
    }
}
