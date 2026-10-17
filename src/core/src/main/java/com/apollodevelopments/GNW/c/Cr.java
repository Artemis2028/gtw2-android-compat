package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
final class Cr extends com.badlogic.gdx.f.a.Cg {
    final /* synthetic */ com.apollodevelopments.GNW.c.a.Ce a;
    final /* synthetic */ com.apollodevelopments.GNW.c.Cp b;

    Cr(com.apollodevelopments.GNW.c.Cp cp, com.apollodevelopments.GNW.c.a.Ce ce) {
        this.b = cp;
        this.a = ce;
    }

    @Override // com.badlogic.gdx.f.a.Cg
    public final boolean a() {
        com.apollodevelopments.GNW.b.Cf cf = (com.apollodevelopments.GNW.b.Cf) this.a.p;
        if (com.apollodevelopments.GNW.c.Cp.a(this.b) > com.apollodevelopments.GNW.c.Cp.b(this.b).c || com.apollodevelopments.GNW.c.Cp.b(this.b).a().d.contains(cf)) {
            return true;
        }
        cf.c = com.apollodevelopments.GNW.c.Cp.b(this.b).a().e;
        com.apollodevelopments.GNW.c.Cp.b(this.b).a().c(cf);
        com.apollodevelopments.GNW.c.Cp.c(this.b);
        com.apollodevelopments.GNW.c.Cp.d(this.b).a();
        if (!com.apollodevelopments.GNW.c.Cp.b(this.b).e()) {
            com.apollodevelopments.GNW.c.Cp.e(this.b).a("Alliances map");
            return true;
        }
        return true;
    }
}
