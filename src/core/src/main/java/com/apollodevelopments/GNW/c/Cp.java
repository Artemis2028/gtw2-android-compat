package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
public final class Cp extends com.apollodevelopments.GNW.c.Cb {
    com.apollodevelopments.GNW.b.e.Cc p;
    com.apollodevelopments.GNW.a.Cg q;
    int r;
    java.util.List<com.badlogic.gdx.graphics.a.Cg> s;
    com.badlogic.gdx.f.a.Ce t;
    com.badlogic.gdx.f.a.a.Cc u;
    com.badlogic.gdx.f.a.a.Cc v;

    static int a(com.apollodevelopments.GNW.c.Cp cp) {
        return cp.r;
    }

    static com.apollodevelopments.GNW.a.Cg b(com.apollodevelopments.GNW.c.Cp cp) {
        return cp.q;
    }

    static int c(com.apollodevelopments.GNW.c.Cp cp) {
        int i = cp.r;
        cp.r = i + 1;
        return i;
    }

    static com.badlogic.gdx.f.a.Ce d(com.apollodevelopments.GNW.c.Cp cp) {
        return cp.t;
    }

    static com.badlogic.gdx.f.a.a.Cc e(com.apollodevelopments.GNW.c.Cp cp) {
        return cp.u;
    }

    public Cp(com.apollodevelopments.GNW.Ca ca) {
        super(ca);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void c() {
        super.c();
        this.p = com.apollodevelopments.GNW.b.e.Cc.a();
        this.s = new java.util.ArrayList();
        java.util.List<com.badlogic.gdx.graphics.a.Ce> listD = com.apollodevelopments.GNW.b.a.Ca.a().d();
        java.util.Map<java.lang.String, com.apollodevelopments.GNW.b.Cf> mapB = com.apollodevelopments.GNW.b.a.Ca.a().b();
        for (com.badlogic.gdx.graphics.a.Ce ce : listD) {
            com.apollodevelopments.GNW.b.Cf cf = mapB.get(((com.badlogic.gdx.graphics.a.c.Cb) ce.e.a(java.lang.Object.class)[0]).a);
            com.badlogic.gdx.graphics.a.Cg cg = new com.badlogic.gdx.graphics.a.Cg(ce);
            cg.g = cf;
            this.s.add(cg);
        }
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void a(java.lang.Object... objArr) {
        super.a(objArr);
        if (objArr != null && (objArr[0] instanceof com.apollodevelopments.GNW.a.Cg)) {
            this.q = (com.apollodevelopments.GNW.a.Cg) objArr[0];
            this.o.d();
            this.r = this.q.a().f() - 1;
            com.badlogic.gdx.f.a.a.Ce ce = new com.badlogic.gdx.f.a.a.Ce();
            ce.J = true;
            this.u = new com.badlogic.gdx.f.a.a.Cc("Choose alliance", new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s73), com.apollodevelopments.GNW.b.e.Cg.s37.h));
            if (!this.q.e()) {
                this.u.a("Alliances map");
            }
            ce.c(this.u).h().i();
            ce.i();
            if (!this.q.e()) {
                this.v = new com.badlogic.gdx.f.a.a.Cc("(No alliances avaiable at this defcon level)", new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s30), com.apollodevelopments.GNW.b.e.Cg.s30.h));
                ce.c(this.v).h().i();
                ce.i();
            }
            com.apollodevelopments.GNW.c.a.Cc cc = new com.apollodevelopments.GNW.c.a.Cc(100, 100, "<", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h);
            cc.a(new com.apollodevelopments.GNW.c.Cq(this));
            ce.c(cc).m().k().j().f(20.0f).d().b(150.0f);
            this.o.a(ce);
            this.t = new com.badlogic.gdx.f.a.Ce();
            this.o.a(this.t);
            java.util.Iterator<com.apollodevelopments.GNW.b.Cf.Ib> it = this.p.a(this.q.a().e, this.q.c).iterator();
            while (it.hasNext()) {
                com.apollodevelopments.GNW.b.Cf cf = com.apollodevelopments.GNW.b.a.Ca.a().b().get(it.next().name());
                if ((this.r >= this.q.c || this.q.a().d.contains(cf) || this.q.b().d.contains(cf) || com.apollodevelopments.GNW.nations.Nations.isHome(this.q.b().e, cf.e)) ? false : true) {
                    com.apollodevelopments.GNW.c.a.Ce ce2 = new com.apollodevelopments.GNW.c.a.Ce(cf, com.apollodevelopments.GNW.b.e.Cg.s37, com.apollodevelopments.GNW.b.e.Cg.s37.h);
                    com.apollodevelopments.GNW.common.c.a.a.Cc cc2 = cf.f;
                    float f = (cc2.a.a * c) / 2880.0f;
                    float f2 = d - ((cc2.a.c * d) / 1920.0f);
                    if (ce2.f != f || ce2.g != f2) {
                        ce2.f = f;
                        ce2.g = f2;
                    }
                    ce2.p = cf;
                    ce2.a(new com.apollodevelopments.GNW.c.Cr(this, ce2));
                    this.t.b(ce2);
                }
            }
            return;
        }
        throw new java.lang.IllegalArgumentException("No new game bean");
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void b(float f) {
        super.b(f);
        this.j.a(this.f);
        this.j.a(this.n, this.k.a(com.apollodevelopments.GNW.d.Ca.Ia.background));
        this.j.a();
        this.j.c();
        this.j.a(this.f);
        a(false);
        a(true);
        this.j.a();
        this.j.c();
        this.o.a(f);
        this.o.a();
    }

    // Alliance map render. jadx dropped the inner loop's exit (original smali: hasNext()==false
    // -> next region), leaving `while (true) { if (it.hasNext()) ... }`, which spun forever on the
    // render thread once the sides were exhausted: the Alliance screen froze (all sides). The owner
    // lookup is a bounded helper (nations.AllianceMap) so this cannot loop again.
    private void a(boolean z) {
        for (com.badlogic.gdx.graphics.a.Cg cg : this.s) {
            com.apollodevelopments.GNW.b.Cf cf = (com.apollodevelopments.GNW.b.Cf) cg.g;
            if (z) {
                com.apollodevelopments.GNW.a.Ci owner = com.apollodevelopments.GNW.nations.AllianceMap.owner(cf, this.q.b);
                if (owner != null) {
                    this.j.a(cg, com.apollodevelopments.GNW.c.b.Ca.a(owner.e, this.k));
                }
            } else {
                // the original draws the neutral border once per side
                for (int n = 0; n < this.q.b.size(); n++) {
                    this.j.a(cg, this.k.a(com.apollodevelopments.GNW.d.Ca.Ia.defaultBorder));
                }
            }
        }
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void d() {
        this.e.a(com.apollodevelopments.GNW.common.e.Ca.game2, this.q);
    }
}
