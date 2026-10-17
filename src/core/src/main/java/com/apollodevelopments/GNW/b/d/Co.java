package com.apollodevelopments.GNW.b.d;

/* loaded from: classes.dex */
public class Co extends com.apollodevelopments.GNW.b.d.Cb {
    protected com.badlogic.gdx.graphics.a.Ce b;
    com.apollodevelopments.GNW.b.d.Cm c;

    public Co(com.apollodevelopments.GNW.b.d.Cm cm) {
        this.c = cm;
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    protected void c() {
        super.c();
        this.b = com.apollodevelopments.GNW.b.a.Ca.a().a(com.apollodevelopments.GNW.b.a.Ca.Ia.silo);
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public java.lang.Class a() {
        return com.apollodevelopments.GNW.b.Ci.class;
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public final void a(com.apollodevelopments.GNW.b.Ca ca) {
        com.badlogic.gdx.graphics.a.Cg cg = new com.badlogic.gdx.graphics.a.Cg(this.b);
        a(cg);
        cg.g = ca;
        cg.f.b(ca.b);
        this.a.add(cg);
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public final void b(com.apollodevelopments.GNW.a.Cd cd) {
        super.b(cd);
        com.apollodevelopments.GNW.b.d.Cm cm = this.c;
        if (!(cd.a instanceof com.apollodevelopments.GNW.b.Ci)) {
            return;
        }
        cm.c.addAll(((com.apollodevelopments.GNW.b.Ci) cd.a).h);
    }

    protected void a(com.badlogic.gdx.graphics.a.Cg cg) {
        cg.f.a(-12.5f, 0.0f, -19.0f);
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb, com.apollodevelopments.GNW.b.c.Ca
    public final void a(long j, com.apollodevelopments.GNW.b.d.Cl cl) {
        super.a(j, cl);
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public void a(com.apollodevelopments.GNW.a.Cd cd) {
        com.apollodevelopments.GNW.b.Cb cb = cd.b;
        cb.e--;
        if (cb.e < 0) {
            cb.e = 0;
        }
        this.c.a(cd);
    }
}
