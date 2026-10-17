package com.apollodevelopments.GNW.c.a;

/* loaded from: classes.dex */
final class Cd extends com.badlogic.gdx.f.a.Cg {
    final /* synthetic */ com.apollodevelopments.GNW.c.a.Cc a;

    Cd(com.apollodevelopments.GNW.c.a.Cc cc) {
        this.a = cc;
    }

    @Override // com.badlogic.gdx.f.a.Cg
    public final void a(com.badlogic.gdx.f.a.Cf cf, float f, float f2, int i, int i2) {
        super.a(cf, f, f2, i, i2);
        this.a.M = false;
    }

    @Override // com.badlogic.gdx.f.a.Cg
    public final boolean a() {
        this.a.M = true;
        if (com.apollodevelopments.GNW.c.a.Cc.a(this.a)) {
            com.apollodevelopments.GNW.b.d.Cp.a();
            com.apollodevelopments.GNW.b.d.Cp.b();
        }
        return true;
    }
}
