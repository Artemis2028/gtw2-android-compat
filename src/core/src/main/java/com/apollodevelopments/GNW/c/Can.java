package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
public final class Can extends com.apollodevelopments.GNW.c.Cb {
    com.apollodevelopments.GNW.b.d.Cj p;

    public Can(com.apollodevelopments.GNW.Ca ca) {
        super(ca);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void c() {
        super.c();
        this.p = com.apollodevelopments.GNW.b.d.Cj.a();
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void a(java.lang.Object... objArr) {
        super.a(objArr);
        this.o.d();
        float f = c / 2.0f;
        com.badlogic.gdx.f.a.a.Ce ce = new com.badlogic.gdx.f.a.a.Ce();
        ce.J = true;
        com.badlogic.gdx.f.a.a.Cc.Ia ia = new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(com.apollodevelopments.GNW.b.e.Cg.s73), com.apollodevelopments.GNW.b.e.Cg.s37.h);
        ce.c(new com.badlogic.gdx.f.a.a.Cc("Global Thermonuclear War II", ia)).m().a(2).k();
        ce.i();
        ((com.apollodevelopments.GNW.c.a.Cc) ce.c(new com.apollodevelopments.GNW.c.a.Cc(600, 400, "New game", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).o().n().k().l().d(5.0f).w).a(new com.apollodevelopments.GNW.c.Cao(this));
        ((com.apollodevelopments.GNW.c.a.Cc) ce.c(new com.apollodevelopments.GNW.c.a.Cc(600, 400, "Continue game", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).o().k().j().d(5.0f).w).a(new com.apollodevelopments.GNW.c.Cap(this));
        ce.i();
        ((com.apollodevelopments.GNW.c.a.Cc) ce.c(new com.apollodevelopments.GNW.c.a.Cc(600, 400, "Settings", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).o().n().i().l().d(5.0f).w).a(new com.apollodevelopments.GNW.c.Caq(this));
        ((com.apollodevelopments.GNW.c.a.Cc) ce.c(new com.apollodevelopments.GNW.c.a.Cc(600, 400, "Help", com.apollodevelopments.GNW.b.e.Cg.s73, com.apollodevelopments.GNW.b.e.Cg.s37.h)).o().i().j().d(5.0f).a(600.0f).w).a(new com.apollodevelopments.GNW.c.Car(this));
        ce.i();
        ce.c(new com.badlogic.gdx.f.a.a.Cc("", ia)).a(f);
        ce.c(new com.badlogic.gdx.f.a.a.Cc("", ia)).a(f);
        this.o.a(ce);
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void b(float f) {
        super.b(f);
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.badlogic.gdx.Co
    public final void b() {
        this.o.b();
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca, com.badlogic.gdx.Co
    public final void a() {
        super.a();
        com.badlogic.gdx.Cf.d.a(this.o);
        com.badlogic.gdx.Cf.d.a(false);
    }
}
