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
            // Autosave the round setup (arsenal/alliances) before the round starts.
            com.apollodevelopments.GNW.saves.SaveSlots.save(cgB, com.apollodevelopments.GNW.saves.SaveSlots.AUTOSAVE);
            cgB.d = new java.util.ArrayList();
            if (com.apollodevelopments.GNW.b.e.Ca.a == null) {
                com.apollodevelopments.GNW.b.e.Ca.a = new com.apollodevelopments.GNW.b.e.Ca();
            }
            com.apollodevelopments.GNW.b.e.Ca ca3 = com.apollodevelopments.GNW.b.e.Ca.a;
            ca3.a(cgB.c, cgB.b());
            ca3.a(cgB.b());
            if (cgB.a().i.a()) {
                ca3.a(cgB.a());
                cgB.d.add("Your arsenal has been automatically deployed.");
            }
            java.util.List<com.badlogic.gdx.math.Cl> list = com.apollodevelopments.GNW.b.a.Ca.a().b().get("submarine").i;
            java.util.Collections.shuffle(list);
            java.util.Iterator<com.badlogic.gdx.math.Cl> it = list.iterator();
            for (com.apollodevelopments.GNW.a.Ci ci : cgB.b) {
                boolean zEquals = cgB.a().equals(ci);
                com.apollodevelopments.GNW.b.e.Ce.a(ci, (com.apollodevelopments.GNW.b.d.Cg) cgB.a.get(0), zEquals);
                com.apollodevelopments.GNW.a.Cj cj = ci.i.i;
                com.apollodevelopments.GNW.b.e.Ce.a(5, cj.a / 5, ci, it, zEquals);
                com.apollodevelopments.GNW.b.e.Ce.a(10, cj.b / 10, ci, it, zEquals);
                com.apollodevelopments.GNW.b.e.Ce.a(15, cj.c / 15, ci, it, zEquals);
            }
            cgB.d();
            objArr[0] = cgB;
            ca.a(ca2, objArr);
        }
        return true;
    }
}
