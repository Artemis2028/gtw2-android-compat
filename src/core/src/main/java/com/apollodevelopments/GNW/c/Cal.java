package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
final class Cal extends com.badlogic.gdx.f.a.Cg {
    final /* synthetic */ com.apollodevelopments.GNW.c.a.Cc a;
    final /* synthetic */ com.apollodevelopments.GNW.c.Caj b;

    Cal(com.apollodevelopments.GNW.c.Caj caj, com.apollodevelopments.GNW.c.a.Cc cc) {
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
        this.b.a(4);
        this.b.quitToMenu();
        return true;
    }
}
