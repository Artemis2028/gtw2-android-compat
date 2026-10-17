package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
public final class Cs extends com.apollodevelopments.GNW.c.Cb {
    com.apollodevelopments.GNW.a.Cg p;

    static com.apollodevelopments.GNW.a.Cg a(com.apollodevelopments.GNW.c.Cs cs) {
        return cs.p;
    }

    public Cs(com.apollodevelopments.GNW.Ca ca) {
        super(ca);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void c() {
        super.c();
    }

    private com.apollodevelopments.GNW.c.a.Ca a(com.apollodevelopments.GNW.b.a.Ca.Ia ia, com.apollodevelopments.GNW.a.Cj cj) {
        com.apollodevelopments.GNW.c.a.Ca ca = new com.apollodevelopments.GNW.c.a.Ca(ia);
        ca.a(new com.apollodevelopments.GNW.c.Cu(this, ca, cj));
        return ca;
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void a(java.lang.Object... objArr) {
        com.apollodevelopments.GNW.b.a.Ca.Ia ia;
        super.a(objArr);
        if (objArr != null && (objArr[0] instanceof com.apollodevelopments.GNW.a.Cg)) {
            this.p = (com.apollodevelopments.GNW.a.Cg) objArr[0];
            this.o.d();
            com.badlogic.gdx.f.a.a.Ce ce = new com.badlogic.gdx.f.a.a.Ce();
            ce.J = true;
            ce.c(new com.badlogic.gdx.f.a.a.Cc(" ", new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s73), com.apollodevelopments.GNW.b.e.Cg.s37.h))).m().h().i().a(2);
            ce.i();
            ce.c(a(com.apollodevelopments.GNW.b.a.Ca.Ia.city, this.p.a().i.f)).m().l().a(500.0f).b(360.0f).d(5.0f);
            ce.c(a(com.apollodevelopments.GNW.b.a.Ca.Ia.silo, this.p.a().i.g)).m().j().a(500.0f).b(360.0f).d(5.0f);
            ce.i();
            switch (this.p.a().e) {
                case USA:
                    ia = com.apollodevelopments.GNW.b.a.Ca.Ia.usabomber;
                    break;
                case RUSSIA:
                    ia = com.apollodevelopments.GNW.b.a.Ca.Ia.russiabomber;
                    break;
                case CHINA:
                    ia = com.apollodevelopments.GNW.b.a.Ca.Ia.chinabomber;
                    break;
                default:
                    ia = com.apollodevelopments.GNW.b.a.Ca.Ia.usabomber;
                    break;
            }
            ce.c(a(ia, this.p.a().i.h)).m().l().a(500.0f).b(360.0f).d(5.0f);
            ce.c(a(com.apollodevelopments.GNW.b.a.Ca.Ia.submarine, this.p.a().i.i)).m().j().a(500.0f).b(360.0f).d(5.0f);
            ce.i();
            com.apollodevelopments.GNW.c.a.Cc cc = new com.apollodevelopments.GNW.c.a.Cc(100, 100, "<", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h);
            cc.a(new com.apollodevelopments.GNW.c.Ct(this));
            ce.c(cc).m().j().f(20.0f).d().b(150.0f);
            this.o.a(ce);
            return;
        }
        throw new java.lang.IllegalArgumentException("No new game bean");
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void b(float f) {
        super.b(f);
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void d() {
        this.e.a(com.apollodevelopments.GNW.common.e.Ca.game2, this.p);
    }
}
