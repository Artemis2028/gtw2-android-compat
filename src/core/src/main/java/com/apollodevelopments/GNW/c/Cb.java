package com.apollodevelopments.GNW.c;

/* loaded from: classes.dex */
public abstract class Cb extends com.apollodevelopments.GNW.c.Ca {
    protected com.badlogic.gdx.graphics.a.Cf j;
    protected com.apollodevelopments.GNW.d.Ca k;
    public com.apollodevelopments.GNW.b.d.Cj l;
    protected com.apollodevelopments.GNW.b.a.Ca m;
    protected com.badlogic.gdx.graphics.a.Cg n;
    public com.badlogic.gdx.f.a.Ci o;

    public Cb(com.apollodevelopments.GNW.Ca ca) {
        super(ca);
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public void c() {
        super.c();
        this.m = com.apollodevelopments.GNW.b.a.Ca.a();
        this.j = new com.badlogic.gdx.graphics.a.Cf((byte) 0);
        this.n = new com.badlogic.gdx.graphics.a.Cg(com.apollodevelopments.GNW.b.a.Ca.a().b.a(5760.0f, 0.01f, 3840.0f, com.apollodevelopments.GNW.b.a.Ca.a().c));
        this.k = com.apollodevelopments.GNW.d.Ca.a();
        this.l = com.apollodevelopments.GNW.b.d.Cj.a();
        this.o = new com.badlogic.gdx.f.a.Ci();
        this.o.b = new com.badlogic.gdx.utils.c.Cb(c, d);
    }

    @Override // com.badlogic.gdx.Co
    public final void a(int i, int i2) {
        this.o.b.a(i, i2);
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public void b(float f) {
        this.j.a(this.f);
        this.j.a(this.n, this.k.a(com.apollodevelopments.GNW.d.Ca.Ia.background));
        this.j.a();
        this.j.c();
        this.o.a(f);
        this.o.a();
    }

    @Override // com.badlogic.gdx.Co
    public void b() {
        this.o.b();
    }

    @Override // com.apollodevelopments.GNW.c.Ca, com.badlogic.gdx.Co
    public void a() {
        super.a();
        this.h.a(this.o);
    }
}
