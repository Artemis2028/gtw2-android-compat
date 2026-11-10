package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
public final class Caf extends com.apollodevelopments.GNW.c.Cb {
    com.apollodevelopments.GNW.a.Cg p;

    public Caf(com.apollodevelopments.GNW.Ca ca) {
        super(ca);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void c() {
        super.c();
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void a(java.lang.Object... objArr) {
        super.a(objArr);
        if (objArr != null && (objArr[0] instanceof com.apollodevelopments.GNW.a.Cg)) {
            this.p = (com.apollodevelopments.GNW.a.Cg) objArr[0];
            this.o.d();
            com.badlogic.gdx.f.a.a.Ce ce = new com.badlogic.gdx.f.a.a.Ce();
            ce.J = true;
            com.badlogic.gdx.f.a.a.Cc.Ia ia = new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s73), com.apollodevelopments.GNW.b.e.Cg.s37.h);
            com.badlogic.gdx.f.a.a.Cc.Ia ia2 = new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s73), com.badlogic.gdx.graphics.Cb.y);
            com.badlogic.gdx.f.a.Cb cb = ce.c(new com.apollodevelopments.GNW.c.a.Cc(500, 120, "DEFCON " + this.p.c, com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).m().a(4).w;
            ce.i();
            ce.c(new com.badlogic.gdx.f.a.a.Cc("Losses:", ia)).a(4).m().h().g();
            ce.i();
            for (com.apollodevelopments.GNW.a.Ci ci : this.p.b) {
                com.apollodevelopments.GNW.stats.MatchStats stats = com.apollodevelopments.GNW.stats.MatchStats.of(ci);
                ce.c(new com.badlogic.gdx.f.a.a.Cc("", ia)).a(300.0f).h().g();
                ce.c(new com.badlogic.gdx.f.a.a.Cc(stats.name, ia)).m().j().f(30.0f);
                com.badlogic.gdx.f.a.a.Cc cc = new com.badlogic.gdx.f.a.a.Cc("", ia2);
                if (stats.defeated) {
                    cc.a("Defated");
                }
                ce.c(cc).m().l().g(15.0f);
                ce.c(new com.badlogic.gdx.f.a.a.Cc("", ia)).a(300.0f).h().g();
                ce.i();
                com.badlogic.gdx.f.a.a.Cc.Ia ia3 = new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s36), com.apollodevelopments.GNW.b.e.Cg.s37.h);
                a(ce, ia3, "Launches", stats.launchesLabel());
                a(ce, ia3, "Casualties", stats.casualtiesLabel());
                a(ce, ia3, "Cities", stats.citiesLabel());
                a(ce, ia3, "Silos", stats.silosLabel());
                a(ce, ia3, "Submarines", stats.subsLabel());
                a(ce, ia3, "Bombers", stats.bombersLabel());
            }
            if (this.p.a().g()) {
                com.apollodevelopments.GNW.c.a.Cc cc2 = new com.apollodevelopments.GNW.c.a.Cc(100, 100, "<", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h);
                cc2.a(new com.apollodevelopments.GNW.c.Cag(this));
                ce.c(cc2).m().j().f(20.0f).d().b(150.0f).a(4);
            } else {
                com.apollodevelopments.GNW.c.a.Cc cc3 = new com.apollodevelopments.GNW.c.a.Cc(100, 100, ">", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h);
                cc3.a(new com.apollodevelopments.GNW.c.Cah(this));
                ce.c(cc3).m().l().g(20.0f).d().b(150.0f).a(4);
            }
            this.o.a(ce);
            return;
        }
        throw new java.lang.IllegalArgumentException("No new game bean");
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void b(float f) {
        super.b(f);
    }

    private static void a(com.badlogic.gdx.f.a.a.Ce table, com.badlogic.gdx.f.a.a.Cc.Ia style, java.lang.String label, java.lang.String value) {
        table.c(new com.badlogic.gdx.f.a.a.Cc("", style)).a(300.0f).h().g();
        table.c(new com.badlogic.gdx.f.a.a.Cc(label, style)).m().j().f(60.0f);
        table.c(new com.badlogic.gdx.f.a.a.Cc(value, style)).m().l().g(15.0f);
        table.c(new com.badlogic.gdx.f.a.a.Cc("", style)).a(300.0f).h().g();
        table.i();
    }

    static void a(com.apollodevelopments.GNW.c.Caf caf) {
        if (!caf.p.a().g()) {
            caf.p.c++;
        }
        com.apollodevelopments.GNW.a.Cg cg = caf.p;
        if (cg.a != null) {
            java.util.Iterator<com.apollodevelopments.GNW.b.d.Cb> it = cg.a.iterator();
            while (it.hasNext()) {
                it.next().e();
            }
        }
        cg.c();
        java.util.Iterator<com.apollodevelopments.GNW.a.Ci> it2 = cg.b.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
        // Original save point (end of round): now the selected slot + the autosave slot.
        com.apollodevelopments.GNW.saves.SaveSlots.saveCurrent(caf.p);
        caf.e.a(com.apollodevelopments.GNW.common.e.Ca.game2, caf.p);
    }
}
