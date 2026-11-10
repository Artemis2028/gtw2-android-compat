package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
public final class Ck extends com.apollodevelopments.GNW.c.Cb {
    com.apollodevelopments.GNW.a.Cg p;
    com.badlogic.gdx.f.a.a.Cc q;
    com.badlogic.gdx.f.a.a.Cc r;

    static com.apollodevelopments.GNW.a.Cg b(com.apollodevelopments.GNW.c.Ck ck) {
        return ck.p;
    }

    public Ck(com.apollodevelopments.GNW.Ca ca) {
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
        if (objArr == null || !(objArr[0] instanceof com.apollodevelopments.GNW.a.Cg)) {
            throw new java.lang.IllegalArgumentException("No new game bean");
        }
        this.p = (com.apollodevelopments.GNW.a.Cg) objArr[0];
        this.o.d();
        com.badlogic.gdx.f.a.a.Ce ce = new com.badlogic.gdx.f.a.a.Ce();
        ce.J = true;
        com.badlogic.gdx.f.a.a.Cc.Ia ia = new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s73), com.apollodevelopments.GNW.b.e.Cg.s37.h);
        com.badlogic.gdx.f.a.a.Cc.Ia ia2 = new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s30), com.apollodevelopments.GNW.b.e.Cg.s30.h);
        com.badlogic.gdx.f.a.a.Cc.Ia ia3 = new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s30), com.badlogic.gdx.graphics.Cb.y);
        this.q = new com.badlogic.gdx.f.a.a.Cc("", ia2);
        this.q.i();
        this.r = new com.badlogic.gdx.f.a.a.Cc("", ia3);
        this.r.i();
        java.lang.String strValueOf = null;
        java.util.Iterator<com.apollodevelopments.GNW.a.Ci> it = this.p.b.iterator();
        while (true) {
            java.lang.String str = strValueOf;
            if (!it.hasNext()) {
                ce.c(new com.badlogic.gdx.f.a.a.Cc(str, ia)).m().a(2);
                ce.i();
                ((com.apollodevelopments.GNW.c.a.Cc) ce.c(new com.apollodevelopments.GNW.c.a.Cc(500, 200, "Start\nDEFCON " + this.p.c, com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).m().a(2).w).a(new com.apollodevelopments.GNW.c.Cl(this));
                ce.i();
                ((com.apollodevelopments.GNW.c.a.Cc) ce.c(new com.apollodevelopments.GNW.c.a.Cc(400, 200, "Arsenal", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).m().l().g(10.0f).w).a(new com.apollodevelopments.GNW.c.Cm(this));
                ((com.apollodevelopments.GNW.c.a.Cc) ce.c(new com.apollodevelopments.GNW.c.a.Cc(400, 200, "Alliances", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).m().j().f(10.0f).w).a(new com.apollodevelopments.GNW.c.Cn(this));
                ce.i();
                ce.c(this.q).o().f().a(2);
                ce.i();
                ce.c(this.r).o().f().a(2);
                ce.i();
                com.apollodevelopments.GNW.c.a.Cc cc = new com.apollodevelopments.GNW.c.a.Cc(100, 100, "<", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h);
                cc.a(new com.apollodevelopments.GNW.c.Co(this));
                ce.c(cc).m().j().f(20.0f).d().b(150.0f).c(150.0f).k().a(2);
                this.o.a(ce);
                a(1);
                return;
            }
            com.apollodevelopments.GNW.a.Ci next = it.next();
            strValueOf = str == null ? com.apollodevelopments.GNW.nations.Nations.displayName(next.e) : str + " vs " + com.apollodevelopments.GNW.nations.Nations.displayName(next.e);
        }
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void b(float f) {
        super.b(f);
        com.apollodevelopments.GNW.a.Cb cb = this.p.a().i;
        this.r.a("");
        this.q.a("");
        if (cb.a()) {
            this.q.a("Nuclear arsenal is not defined. It'll be deployed automatically.");
        } else if (cb.b()) {
            this.q.a("Nuclear arsenal is defined but your population is 0. Add at least one city");
        } else if (cb.c()) {
            this.q.a("At least one city is added but there're no silos. Add at least on silo/bomber/submarine");
        } else {
            if (cb.e > 0 && cb.e < cb.d) {
                this.q.a("There're points avaiable for nuclear arsenal or cities.");
            }
        }
        if (this.p.e()) {
            this.q.a(((java.lang.Object) this.q.q) + "\nYou can choose new alliance.");
        }
        if (!cb.d()) {
            this.r.a("You cannot start a new DEFCON.");
        } else {
            this.r.a("");
        }
    }

    static boolean a(com.apollodevelopments.GNW.c.Ck ck) {
        return ck.p.a().i.d();
    }
}
