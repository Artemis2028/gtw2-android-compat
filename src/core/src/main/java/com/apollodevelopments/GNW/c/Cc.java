package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
public final class Cc extends com.apollodevelopments.GNW.c.Cb {
    final int p;
    final int q;
    java.util.Map<com.apollodevelopments.GNW.a.Ci.Ia, com.badlogic.gdx.graphics.a.Cg> r;

    public Cc(com.apollodevelopments.GNW.Ca ca) {
        super(ca);
        this.p = 300;
        this.q = 140;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void c() {
        super.c();
        this.r = new java.util.HashMap();
        java.util.List<com.badlogic.gdx.graphics.a.Ce> listD = com.apollodevelopments.GNW.b.a.Ca.a().d();
        java.util.Map<java.lang.String, com.apollodevelopments.GNW.b.Cf> mapB = com.apollodevelopments.GNW.b.a.Ca.a().b();
        for (com.badlogic.gdx.graphics.a.Ce ce : listD) {
            com.apollodevelopments.GNW.b.Cf cf = mapB.get(((com.badlogic.gdx.graphics.a.c.Cb) ce.e.a(java.lang.Object.class)[0]).a);
            if (com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA.name().equalsIgnoreCase(cf.e)) {
                com.badlogic.gdx.graphics.a.Cg cg = new com.badlogic.gdx.graphics.a.Cg(ce);
                cg.g = cf;
                cg.f.a(-800.0f, 0.0f, 750.0f);
                if (!this.r.containsKey(com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA)) {
                    this.r.put(com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA, cg);
                }
            } else if (com.apollodevelopments.GNW.a.Ci.Ia.USA.name().equalsIgnoreCase(cf.e)) {
                com.badlogic.gdx.graphics.a.Cg cg2 = new com.badlogic.gdx.graphics.a.Cg(ce);
                cg2.g = cf;
                cg2.f.a(0.0f, 0.0f, 80.0f);
                this.r.put(com.apollodevelopments.GNW.a.Ci.Ia.USA, cg2);
            } else if (com.apollodevelopments.GNW.a.Ci.Ia.CHINA.name().equalsIgnoreCase(cf.e)) {
                com.badlogic.gdx.graphics.a.Cg cg3 = new com.badlogic.gdx.graphics.a.Cg(ce);
                cg3.g = cf;
                cg3.f.a(-200.0f, 0.0f, 50.0f);
                this.r.put(com.apollodevelopments.GNW.a.Ci.Ia.CHINA, cg3);
            }
        }
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void a(java.lang.Object... objArr) {
        super.a(objArr);
        this.o.d();
        com.badlogic.gdx.f.a.a.Ce ce = new com.badlogic.gdx.f.a.a.Ce();
        ce.J = true;
        ce.c(new com.badlogic.gdx.f.a.a.Cc("Choose player:", new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s73), com.apollodevelopments.GNW.b.e.Cg.s37.h))).m().a(3).i().e(10.0f);
        ce.i();
        ((com.apollodevelopments.GNW.c.a.Cc) ce.c(new com.apollodevelopments.GNW.c.a.Cc(300, 140, com.apollodevelopments.GNW.a.Ci.Ia.USA.name(), com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).a(640.0f).b(170.0f).c().c(170.0f).w).a(new com.apollodevelopments.GNW.c.Cd(this));
        ((com.apollodevelopments.GNW.c.a.Cc) ce.c(new com.apollodevelopments.GNW.c.a.Cc(300, 140, com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA.name(), com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).a(640.0f).n().b(170.0f).c().c(170.0f).w).a(new com.apollodevelopments.GNW.c.Ce(this));
        ((com.apollodevelopments.GNW.c.a.Cc) ce.c(new com.apollodevelopments.GNW.c.a.Cc(300, 140, com.apollodevelopments.GNW.a.Ci.Ia.CHINA.name(), com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).a(640.0f).n().b(170.0f).c().c(170.0f).w).a(new com.apollodevelopments.GNW.c.Cf(this));
        this.o.a(ce);
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void b(float f) {
        super.b(f);
        this.j.a(this.f);
        for (com.apollodevelopments.GNW.a.Ci.Ia ia : com.apollodevelopments.GNW.a.Ci.Ia.values()) {
            this.j.a(this.r.get(ia), com.apollodevelopments.GNW.c.b.Ca.a(ia, this.k));
        }
        this.j.c();
    }

    static void a(com.apollodevelopments.GNW.c.Cc cc, com.apollodevelopments.GNW.a.Ci.Ia ia) {
        com.apollodevelopments.GNW.Ca ca = cc.e;
        com.apollodevelopments.GNW.common.e.Ca ca2 = com.apollodevelopments.GNW.common.e.Ca.game1;
        com.apollodevelopments.GNW.a.Cg cg = new com.apollodevelopments.GNW.a.Cg();
        cg.c();
        cg.a(ia, com.apollodevelopments.GNW.b.Cf.Ib.valueOf(ia.name().toLowerCase()), true);
        ca.a(ca2, cg);
    }
}
