package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
final class Cau extends com.badlogic.gdx.f.a.Cg {
    final /* synthetic */ com.badlogic.gdx.f.a.a.Cc a;
    final /* synthetic */ com.apollodevelopments.GNW.c.Cas b;

    Cau(com.apollodevelopments.GNW.c.Cas cas, com.badlogic.gdx.f.a.a.Cc cc) {
        this.b = cas;
        this.a = cc;
    }

    @Override // com.badlogic.gdx.f.a.Cg
    public final boolean a() {
        if (com.apollodevelopments.GNW.Cb.b().a()) {
            com.apollodevelopments.GNW.Cb.b().a(com.apollodevelopments.GNW.Cb.Ia.HARD);
            this.a.a("Level: HARD");
            return true;
        }
        com.apollodevelopments.GNW.Cb.b().a(com.apollodevelopments.GNW.Cb.Ia.EASY);
        this.a.a("Level: EASY");
        return true;
    }
}
