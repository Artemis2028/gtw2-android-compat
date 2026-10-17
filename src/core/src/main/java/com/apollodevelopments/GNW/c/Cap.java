package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
final class Cap extends com.badlogic.gdx.f.a.Cg {
    final /* synthetic */ com.apollodevelopments.GNW.c.Can a;

    Cap(com.apollodevelopments.GNW.c.Can can) {
        this.a = can;
    }

    @Override // com.badlogic.gdx.f.a.Cg
    public final boolean a() {
        if (com.apollodevelopments.GNW.Cc.a().b.d("v1_player.0")) {
            com.apollodevelopments.GNW.Ca ca = this.a.e;
            com.apollodevelopments.GNW.common.e.Ca ca2 = com.apollodevelopments.GNW.common.e.Ca.game2;
            com.apollodevelopments.GNW.a.Cg cg = new com.apollodevelopments.GNW.a.Cg();
            cg.c();
            com.apollodevelopments.GNW.a.Cf cf = new com.apollodevelopments.GNW.a.Cf();
            cf.a(com.apollodevelopments.GNW.Cc.a(), 0);
            cg.a(cf);
            com.apollodevelopments.GNW.a.Ca ca3 = new com.apollodevelopments.GNW.a.Ca();
            ca3.a(com.apollodevelopments.GNW.Cc.a(), 1);
            cg.a(ca3);
            cg.c = com.apollodevelopments.GNW.Cc.a().b("defcon");
            ca.a(ca2, cg);
        } else {
            this.a.e.a(com.apollodevelopments.GNW.common.e.Ca.game0, new java.lang.Object[0]);
        }
        return true;
    }
}
