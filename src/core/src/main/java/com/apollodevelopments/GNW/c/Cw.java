package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
public final class Cw extends com.apollodevelopments.GNW.c.Cb {
    com.apollodevelopments.GNW.a.Cg p;
    com.badlogic.gdx.graphics.g2d.Cg q;
    com.apollodevelopments.GNW.a.Cj r;
    com.apollodevelopments.GNW.a.Cb s;
    com.badlogic.gdx.f.a.a.Cc t;
    com.badlogic.gdx.f.a.a.Cc u;
    com.badlogic.gdx.f.a.a.Cc v;
    com.badlogic.gdx.f.a.a.Cc w;
    com.badlogic.gdx.f.a.a.Cc x;

    static com.apollodevelopments.GNW.a.Cj a(com.apollodevelopments.GNW.c.Cw cw) {
        return cw.r;
    }

    static com.apollodevelopments.GNW.a.Cb b(com.apollodevelopments.GNW.c.Cw cw) {
        return cw.s;
    }

    static com.badlogic.gdx.f.a.a.Cc c(com.apollodevelopments.GNW.c.Cw cw) {
        return cw.t;
    }

    static void d(com.apollodevelopments.GNW.c.Cw cw) {
        cw.e();
    }

    static com.badlogic.gdx.f.a.a.Cc e(com.apollodevelopments.GNW.c.Cw cw) {
        return cw.u;
    }

    static com.badlogic.gdx.f.a.a.Cc f(com.apollodevelopments.GNW.c.Cw cw) {
        return cw.v;
    }

    public Cw(com.apollodevelopments.GNW.Ca ca) {
        super(ca);
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void a(java.lang.Object... objArr) {
        com.badlogic.gdx.graphics.g2d.Cg cgB;
        super.a(objArr);
        if (objArr != null && (objArr[0] instanceof com.apollodevelopments.GNW.a.Cg) && (objArr[1] instanceof com.apollodevelopments.GNW.a.Cj) && (objArr[2] instanceof com.apollodevelopments.GNW.a.Cb)) {
            this.p = (com.apollodevelopments.GNW.a.Cg) objArr[0];
            this.r = (com.apollodevelopments.GNW.a.Cj) objArr[1];
            this.s = (com.apollodevelopments.GNW.a.Cb) objArr[2];
            this.o.d();
            switch (this.r.d) {
                case CITY:
                    cgB = this.m.b(com.apollodevelopments.GNW.b.a.Ca.Ia.city);
                    break;
                case SILO:
                    cgB = this.m.b(com.apollodevelopments.GNW.b.a.Ca.Ia.silo);
                    break;
                case BOMBER:
                    switch (this.p.a().e) {
                        case USA:
                            cgB = this.m.b(com.apollodevelopments.GNW.b.a.Ca.Ia.usabomber);
                            break;
                        case RUSSIA:
                            cgB = this.m.b(com.apollodevelopments.GNW.b.a.Ca.Ia.russiabomber);
                            break;
                        case CHINA:
                            cgB = this.m.b(com.apollodevelopments.GNW.b.a.Ca.Ia.chinabomber);
                            break;
                        default:
                            cgB = this.m.b(com.apollodevelopments.GNW.b.a.Ca.Ia.usabomber);
                            break;
                    }
                case SUBMARINE:
                    cgB = this.m.b(com.apollodevelopments.GNW.b.a.Ca.Ia.submarine);
                    break;
                default:
                    cgB = this.m.b(com.apollodevelopments.GNW.b.a.Ca.Ia.city);
                    break;
            }
            this.q = cgB;
            com.badlogic.gdx.f.a.a.Ce ce = new com.badlogic.gdx.f.a.a.Ce();
            ce.J = true;
            com.badlogic.gdx.f.a.a.Cc.Ia ia = new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s73), com.apollodevelopments.GNW.b.e.Cg.s37.h);
            com.badlogic.gdx.f.a.a.Cc.Ia ia2 = new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s37), com.apollodevelopments.GNW.b.e.Cg.s30.h);
            ce.c(new com.badlogic.gdx.f.a.a.Cc(com.apollodevelopments.GNW.b.e.Ch.a(this.r.d), ia)).n().h().b(100.0f);
            ce.i();
            this.w = new com.badlogic.gdx.f.a.a.Cc("Points: ", ia2);
            ce.c(this.w).n().h().b(100.0f).a(5);
            ce.i();
            this.x = new com.badlogic.gdx.f.a.a.Cc("Slots: ", ia2);
            ce.c(this.x).n().h().b(100.0f).a(5);
            ce.i();
            com.badlogic.gdx.f.a.a.Ce ce2 = new com.badlogic.gdx.f.a.a.Ce();
            this.t = new com.badlogic.gdx.f.a.a.Cc(com.apollodevelopments.GNW.b.e.Ch.b(this.r.a, this.r.d), ia);
            ce2.c(new com.badlogic.gdx.f.a.a.Cc(com.apollodevelopments.GNW.b.e.Ch.a(5, this.r.d), ia)).l().b(200.0f);
            ce2.c(new com.badlogic.gdx.f.a.a.Cb(this.q)).j();
            ((com.apollodevelopments.GNW.c.a.Cc) ce2.c(f()).a(150.0f).h().f(50.0f).w).a(new com.apollodevelopments.GNW.c.Cy(this));
            ((com.apollodevelopments.GNW.c.a.Cc) ce2.c(g()).a(150.0f).h().f(50.0f).w).a(new com.apollodevelopments.GNW.c.Cz(this));
            ce2.c(this.t).a(400.0f).h().f(50.0f);
            ce2.i();
            if (this.r.d.equals(com.apollodevelopments.GNW.a.Cj.Ia.SILO)) {
                this.u = new com.badlogic.gdx.f.a.a.Cc(com.apollodevelopments.GNW.b.e.Ch.b(this.r.b, this.r.d), ia);
                ce2.c(new com.badlogic.gdx.f.a.a.Cc(com.apollodevelopments.GNW.b.e.Ch.a(10, this.r.d), ia)).l().b(200.0f);
                ce2.c(new com.badlogic.gdx.f.a.a.Cb(this.q)).j();
                ((com.apollodevelopments.GNW.c.a.Cc) ce2.c(f()).a(150.0f).h().f(50.0f).w).a(new com.apollodevelopments.GNW.c.Caa(this));
                ((com.apollodevelopments.GNW.c.a.Cc) ce2.c(g()).a(150.0f).h().f(50.0f).w).a(new com.apollodevelopments.GNW.c.Cab(this));
                ce2.c(this.u).a(400.0f).h().f(50.0f);
                ce2.i();
                this.v = new com.badlogic.gdx.f.a.a.Cc(com.apollodevelopments.GNW.b.e.Ch.b(this.r.c, this.r.d), ia);
                ce2.c(new com.badlogic.gdx.f.a.a.Cc(com.apollodevelopments.GNW.b.e.Ch.a(15, this.r.d), ia)).l().b(200.0f);
                ce2.c(new com.badlogic.gdx.f.a.a.Cb(this.q)).j();
                ((com.apollodevelopments.GNW.c.a.Cc) ce2.c(f()).a(150.0f).h().f(50.0f).w).a(new com.apollodevelopments.GNW.c.Cac(this));
                ((com.apollodevelopments.GNW.c.a.Cc) ce2.c(g()).a(150.0f).h().f(50.0f).w).a(new com.apollodevelopments.GNW.c.Cad(this));
                ce2.c(this.v).a(400.0f).h().f(50.0f);
                ce2.i();
            }
            com.apollodevelopments.GNW.c.a.Cc cc = new com.apollodevelopments.GNW.c.a.Cc(100, 100, "<", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h);
            cc.a(new com.apollodevelopments.GNW.c.Cx(this));
            ce.c(ce2).h();
            ce.i();
            ce.c(cc).m().j().f(20.0f).d().b(150.0f).k();
            this.o.a(ce);
            e();
            return;
        }
        throw new java.lang.IllegalArgumentException("No new game bean");
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void b(float f) {
        super.b(f);
    }

    private void e() {
        this.w.a("Points: " + this.s.e + "/" + this.s.d);
        switch (this.r.d) {
            case CITY:
                this.x.a("Slots: " + this.s.a);
                break;
            case SILO:
            case BOMBER:
                com.badlogic.gdx.f.a.a.Cc cc = this.x;
                java.lang.StringBuilder sb = new java.lang.StringBuilder("Slots: ");
                com.apollodevelopments.GNW.a.Cb cb = this.s;
                cc.a(sb.append(cb.h.c() + cb.g.c()).append("/").append(this.s.b).toString());
                break;
            case SUBMARINE:
                this.x.a("Slots: " + this.r.c() + "/" + this.s.c);
                break;
        }
    }

    private static com.apollodevelopments.GNW.c.a.Cc f() {
        return new com.apollodevelopments.GNW.c.a.Cc(150, 150, "+", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h);
    }

    private static com.apollodevelopments.GNW.c.a.Cc g() {
        return new com.apollodevelopments.GNW.c.a.Cc(150, 150, "-", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h);
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void d() {
        this.e.a(com.apollodevelopments.GNW.common.e.Ca.game4, this.p);
    }
}
