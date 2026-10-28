package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
final class Cl extends com.badlogic.gdx.f.a.Cg {
    final /* synthetic */ com.apollodevelopments.GNW.c.Ck a;

    Cl(com.apollodevelopments.GNW.c.Ck ck) {
        this.a = ck;
    }

    @Override // com.badlogic.gdx.f.a.Cg
    public final boolean a() {
        if (com.apollodevelopments.GNW.c.Ck.a(this.a)) {
            com.apollodevelopments.GNW.Ca ca = this.a.e;
            com.apollodevelopments.GNW.common.e.Ca ca2 = com.apollodevelopments.GNW.common.e.Ca.start;
            java.lang.Object[] objArr = new java.lang.Object[1];
            com.apollodevelopments.GNW.a.Cg cgB = com.apollodevelopments.GNW.c.Ck.b(this.a);
            // Save the round setup (arsenal/alliances) into the game's slot and the autosave before the round starts.
            com.apollodevelopments.GNW.saves.SaveSlots.saveCurrent(cgB);
            com.apollodevelopments.GNW.b.e.RoundSetup.deploy(cgB, (com.apollodevelopments.GNW.b.d.Cg) cgB.a.get(0));
            objArr[0] = cgB;
            ca.a(ca2, objArr);
        }
        return true;
    }
}
