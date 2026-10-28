package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
final class Cak extends com.badlogic.gdx.f.a.Cg {
    final /* synthetic */ com.apollodevelopments.GNW.c.a.Cc a;
    final /* synthetic */ com.apollodevelopments.GNW.c.Caj b;

    Cak(com.apollodevelopments.GNW.c.Caj caj, com.apollodevelopments.GNW.c.a.Cc cc) {
        this.b = caj;
        this.a = cc;
    }

    @Override // com.badlogic.gdx.f.a.Cg
    public final boolean a() {
        if (!this.b.pause().isPaused()) {
            this.a.U = false;
            return false;
        }
        this.a.U = true;
        this.b.resumeBattle();
        return true;
    }
}
