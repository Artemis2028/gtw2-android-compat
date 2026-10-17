package com.apollodevelopments.GNW.c.d;

/* loaded from: classes.dex */
public final class Ca extends com.apollodevelopments.GNW.c.Cb implements com.apollodevelopments.GNW.c.c.Ca {
    com.badlogic.gdx.f.a.a.Cc A;
    com.badlogic.gdx.f.a.a.Cc B;
    com.badlogic.gdx.f.a.a.Cc C;
    com.badlogic.gdx.f.a.a.Cc D;
    com.badlogic.gdx.graphics.a.Cf p;
    com.apollodevelopments.GNW.d.Ca q;
    com.apollodevelopments.GNW.b.d.Cl r;
    com.apollodevelopments.GNW.b.d.Ca s;
    com.apollodevelopments.GNW.b.d.Ck t;
    com.apollodevelopments.GNW.c.d.Cd u;
    com.badlogic.gdx.Cj v;
    com.badlogic.gdx.d.Ca w;
    long x;
    com.apollodevelopments.GNW.c.d.Cc y;
    com.badlogic.gdx.graphics.g2d.Ch z;

    static com.apollodevelopments.GNW.c.d.Cc a(com.apollodevelopments.GNW.c.d.Ca ca) {
        return ca.y;
    }

    static void a(com.apollodevelopments.GNW.c.d.Ca ca, com.apollodevelopments.GNW.c.d.Cd.Ia ia) {
        ca.a(ia);
    }

    public Ca(com.apollodevelopments.GNW.Ca ca) {
        super(ca);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void c() {
        super.c();
        this.q = com.apollodevelopments.GNW.d.Ca.a();
        if (com.apollodevelopments.GNW.c.d.Cd.a == null) {
            try {
                com.apollodevelopments.GNW.c.d.Cd.a = new com.apollodevelopments.GNW.c.d.Cd();
            } catch (java.io.IOException e) {
                throw new java.io.UncheckedIOException(e);
            }
        }
        this.u = com.apollodevelopments.GNW.c.d.Cd.a;
        this.p = new com.badlogic.gdx.graphics.a.Cf((byte) 0);
        this.v = new com.badlogic.gdx.Cj();
        this.w = new com.badlogic.gdx.d.Ca(new com.apollodevelopments.GNW.c.c.Cb(this));
        this.v.a(this.w);
        this.v.a(new com.apollodevelopments.GNW.common.e.a.Ca(this));
        this.v.a(this.o);
        this.t = new com.apollodevelopments.GNW.b.d.Ck();
        ((com.badlogic.gdx.graphics.Cl) this.f).n = 0.2f;
        this.z = new com.badlogic.gdx.graphics.g2d.Ch();
        com.badlogic.gdx.math.Matrix4 matrix4 = new com.badlogic.gdx.math.Matrix4();
        new com.badlogic.gdx.math.Cl(1.0f, 0.0f, 0.0f);
        matrix4.a();
        this.z.b(matrix4);
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void b(float f) {
        this.f.a();
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis() - this.x;
        this.x = java.lang.System.currentTimeMillis();
        if (this.r.a()) {
            this.o.d();
            com.badlogic.gdx.f.a.a.Ce ce = new com.badlogic.gdx.f.a.a.Ce();
            ce.J = true;
            this.C.a("All enemy cities or silos have been destroyed!\n           Click next to go to next tutorial");
            ce.c(this.C).n().h().i().d(30.0f);
            ce.i();
            com.apollodevelopments.GNW.c.a.Cc cc = new com.apollodevelopments.GNW.c.a.Cc(620, 100, ">", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h);
            cc.a(new com.apollodevelopments.GNW.c.d.Cb(this));
            ce.c(cc).m().f(20.0f).g(20.0f).d().b(150.0f).k();
            this.o.a(ce);
        }
        this.r.a(jCurrentTimeMillis);
        if (!this.t.b.a()) {
            this.s.a(this.r);
        }
        a(true);
        e();
        a(false);
        e();
        this.o.c();
        this.o.a();
        if (((com.badlogic.gdx.graphics.Cl) this.f).n > 0.5f) {
            return;
        }
        this.z.a();
        this.r.a(this.z, this.f);
        this.z.c();
    }

    private void e() {
        this.p.a(this.f);
        this.r.a(this.p, this.q);
        this.p.c();
    }

    private void a(boolean z) {
        this.r.a(z);
    }

    @Override // com.apollodevelopments.GNW.c.c.Ca
    public final void b(float f, float f2) {
    }

    @Override // com.apollodevelopments.GNW.c.c.Ca
    public final boolean c(float f, float f2) {
        return true;
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void a(java.lang.Object... objArr) {
        super.a(objArr);
        a(com.apollodevelopments.GNW.c.d.Cd.Ia.TUTORIAL1);
    }

    private void a(com.apollodevelopments.GNW.c.d.Cd.Ia ia) {
        com.apollodevelopments.GNW.c.d.Cc cc;
        if (com.apollodevelopments.GNW.c.d.Cd.Ia.END.equals(ia)) {
            d();
            return;
        }
        com.apollodevelopments.GNW.c.d.Cd cd = this.u;
        switch (ia) {
            case TUTORIAL1:
                cc = cd.a();
                break;
            case TUTORIAL2:
                cc = new com.apollodevelopments.GNW.c.d.Cc();
                cc.f();
                cc.h = com.apollodevelopments.GNW.c.d.Cd.Ia.TUTORIAL3;
                com.apollodevelopments.GNW.a.Cf cf = new com.apollodevelopments.GNW.a.Cf();
                cf.e = com.apollodevelopments.GNW.a.Ci.Ia.USA;
                cf.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1520.0f, 0.0f, 1060.0f), cf.e, 5));
                cf.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1520.0f, 0.0f, 990.0f), cf.e, 5.0f, 15, true));
                com.apollodevelopments.GNW.a.Ci ci = new com.apollodevelopments.GNW.a.Ci();
                ci.e = com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA;
                ci.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1360.0f, 0.0f, 1060.0f), ci.e, 15));
                ci.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1360.0f, 0.0f, 990.0f), ci.e, 5.0f, 5, false));
                cc.a(cf);
                cc.a(ci);
                cc.e = cd.b.getProperty("TUTORIAL2.title");
                cc.f = cd.b.getProperty("TUTORIAL2.description1");
                cc.g = cd.b.getProperty("TUTORIAL2.description2");
                break;
            case TUTORIAL3:
                cc = new com.apollodevelopments.GNW.c.d.Cc();
                cc.f();
                cc.h = com.apollodevelopments.GNW.c.d.Cd.Ia.TUTORIAL4;
                com.apollodevelopments.GNW.a.Cf cf2 = new com.apollodevelopments.GNW.a.Cf();
                cf2.e = com.apollodevelopments.GNW.a.Ci.Ia.USA;
                cf2.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1520.0f, 0.0f, 1060.0f), cf2.e, 5));
                cf2.c(com.apollodevelopments.GNW.b.b.Ca.b(new com.badlogic.gdx.math.Cl(1520.0f, 0.0f, 990.0f), cf2.e, 5.0f, 5, true));
                com.apollodevelopments.GNW.a.Ci ci2 = new com.apollodevelopments.GNW.a.Ci();
                ci2.e = com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA;
                ci2.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1360.0f, 0.0f, 1060.0f), ci2.e, 5));
                ci2.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1360.0f, 0.0f, 990.0f), ci2.e, 5.0f, 5, false));
                cc.a(cf2);
                cc.a(ci2);
                cc.e = cd.b.getProperty("TUTORIAL3.title");
                cc.f = cd.b.getProperty("TUTORIAL3.description1");
                cc.g = cd.b.getProperty("TUTORIAL3.description2");
                break;
            case TUTORIAL4:
                cc = new com.apollodevelopments.GNW.c.d.Cc();
                cc.f();
                cc.h = com.apollodevelopments.GNW.c.d.Cd.Ia.TUTORIAL5;
                com.apollodevelopments.GNW.a.Cf cf3 = new com.apollodevelopments.GNW.a.Cf();
                cf3.e = com.apollodevelopments.GNW.a.Ci.Ia.USA;
                cf3.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1520.0f, 0.0f, 1060.0f), cf3.e, 5));
                cf3.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1520.0f, 0.0f, 990.0f), cf3.e, 5.0f, 5));
                com.apollodevelopments.GNW.a.Ci ci3 = new com.apollodevelopments.GNW.a.Ci();
                ci3.e = com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA;
                ci3.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1360.0f, 0.0f, 1060.0f), ci3.e, 5));
                ci3.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1360.0f, 0.0f, 990.0f), ci3.e, 5.0f, 5, false));
                cc.a(cf3);
                cc.a(ci3);
                cc.e = cd.b.getProperty("TUTORIAL4.title");
                cc.f = cd.b.getProperty("TUTORIAL4.description1");
                cc.g = cd.b.getProperty("TUTORIAL4.description2");
                break;
            case TUTORIAL5:
                cc = new com.apollodevelopments.GNW.c.d.Cc();
                cc.f();
                cc.h = com.apollodevelopments.GNW.c.d.Cd.Ia.END;
                com.apollodevelopments.GNW.a.Cf cf4 = new com.apollodevelopments.GNW.a.Cf();
                cf4.e = com.apollodevelopments.GNW.a.Ci.Ia.USA;
                cf4.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1520.0f, 0.0f, 1060.0f), cf4.e, 5));
                cf4.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1600.0f, 0.0f, 1060.0f), cf4.e, 5.0f, 5));
                cf4.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1520.0f, 0.0f, 990.0f), cf4.e, 5.0f, 5, true));
                cf4.c(com.apollodevelopments.GNW.b.b.Ca.b(new com.badlogic.gdx.math.Cl(1600.0f, 0.0f, 990.0f), cf4.e, 5.0f, 5, true));
                com.apollodevelopments.GNW.a.Ci ci4 = new com.apollodevelopments.GNW.a.Ci();
                ci4.e = com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA;
                ci4.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1360.0f, 0.0f, 1060.0f), ci4.e, 5));
                ci4.c(com.apollodevelopments.GNW.b.b.Ca.a(new com.badlogic.gdx.math.Cl(1360.0f, 0.0f, 990.0f), ci4.e, 5.0f, 5, false));
                cc.a(cf4);
                cc.a(ci4);
                cc.e = cd.b.getProperty("TUTORIAL5.title");
                cc.f = cd.b.getProperty("TUTORIAL5.description1");
                cc.g = cd.b.getProperty("TUTORIAL5.description2");
                break;
            default:
                cc = cd.a();
                break;
        }
        this.y = cc;
        com.apollodevelopments.GNW.c.d.Cc cc2 = this.y;
        com.apollodevelopments.GNW.a.Ce ce = new com.apollodevelopments.GNW.a.Ce();
        java.util.Iterator<com.apollodevelopments.GNW.a.Ci> it = cc2.b.iterator();
        while (it.hasNext()) {
            ce.a(it.next());
        }
        com.apollodevelopments.GNW.b.d.Ck ck = this.t;
        ck.b = ce;
        ck.a.d();
        this.r = new com.apollodevelopments.GNW.b.d.Cl(cc2.a);
        this.s = new com.apollodevelopments.GNW.b.d.Ca();
        for (com.apollodevelopments.GNW.a.Ci ci5 : cc2.b) {
            if (ci5 instanceof com.apollodevelopments.GNW.a.Ca) {
                this.s.a((com.apollodevelopments.GNW.a.Ca) ci5);
            } else if (ci5 instanceof com.apollodevelopments.GNW.a.Cf) {
                this.r.a(ci5);
            }
            this.r.a(ci5.d);
        }
        this.r.a(this.t);
        this.r.a(this.s);
        a(false);
        this.o.d();
        com.badlogic.gdx.f.a.a.Ce ce2 = new com.badlogic.gdx.f.a.a.Ce();
        ce2.J = true;
        com.badlogic.gdx.f.a.a.Cc.Ia ia2 = new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s73), com.apollodevelopments.GNW.b.e.Cg.s37.h);
        com.badlogic.gdx.f.a.a.Cc.Ia ia3 = new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s36), com.apollodevelopments.GNW.b.e.Cg.s30.h);
        com.badlogic.gdx.f.a.a.Cc.Ia ia4 = new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s36), com.apollodevelopments.GNW.b.e.Cg.s37.h);
        this.A = new com.badlogic.gdx.f.a.a.Cc("", ia2);
        ce2.c(this.A).n().h().i().g().e(15.0f);
        ce2.i();
        this.B = new com.badlogic.gdx.f.a.a.Cc("", ia3);
        ce2.c(this.B).n().h().i().d(5.0f);
        ce2.i();
        this.C = new com.badlogic.gdx.f.a.a.Cc("", ia4);
        ce2.c(this.C).n().h().i().d(5.0f);
        ce2.i();
        this.D = new com.badlogic.gdx.f.a.a.Cc("", ia4);
        ce2.c(this.D).m().h().i();
        ce2.i();
        this.o.a(ce2);
        this.A.a(this.y.e);
        this.B.a(this.y.f);
        this.C.a(this.y.g);
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca, com.badlogic.gdx.Co
    public final void a() {
        super.a();
        com.badlogic.gdx.Cf.d.a(this.v);
        com.badlogic.gdx.Cf.d.a(true);
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.badlogic.gdx.Co
    public final void b() {
        if (this.p != null) {
            this.p.b();
        }
        if (this.q != null) {
            this.q.b();
        }
        if (this.r != null) {
            this.r.b();
        }
        com.apollodevelopments.GNW.b.d.Cj.a().b();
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
            this.r.a(new com.badlogic.gdx.math.Cl(f4, 0.0f, f5));
        }
    }
}
