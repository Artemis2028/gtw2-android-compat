package com.apollodevelopments.GNW.b.d;

/* loaded from: classes.dex */
public final class Ce extends com.apollodevelopments.GNW.b.d.Cb {
    final float b = 48.0f;
    final float c = 13.872f;
    com.badlogic.gdx.graphics.a.Ce d;

    @Override // com.apollodevelopments.GNW.b.d.Cb
    protected final void c() {
        super.c();
        this.d = com.apollodevelopments.GNW.b.a.Ca.a().a(com.apollodevelopments.GNW.b.a.Ca.Ia.city);
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public final java.lang.Class a() {
        return com.apollodevelopments.GNW.b.Cd.class;
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public final void a(com.apollodevelopments.GNW.b.Ca ca) {
        com.badlogic.gdx.graphics.a.Cg cg = new com.badlogic.gdx.graphics.a.Cg(this.d);
        cg.g = ca;
        cg.f.a(-24.0f, 0.0f, -13.872f);
        cg.f.b(ca.b);
        this.a.add(cg);
    }
}
