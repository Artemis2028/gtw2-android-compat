package com.apollodevelopments.GNW.c.a;

/* loaded from: classes.dex */
public class Cc extends com.badlogic.gdx.f.a.a.Ce {
    protected com.badlogic.gdx.graphics.Co K;
    protected com.badlogic.gdx.graphics.Co L;
    protected boolean M;
    protected com.apollodevelopments.GNW.b.d.Cj N;
    protected int O;
    protected int P;
    protected com.apollodevelopments.GNW.b.e.Cg Q;
    protected com.badlogic.gdx.graphics.Cb R;
    protected java.lang.String S;
    protected com.badlogic.gdx.f.a.a.Cc T;
    public boolean U;
    com.apollodevelopments.GNW.b.a.Ca V;
    com.apollodevelopments.GNW.b.a.Cb W;
    boolean X;

    static boolean a(com.apollodevelopments.GNW.c.a.Cc cc) {
        return cc.U;
    }

    public Cc(java.lang.String str, com.apollodevelopments.GNW.b.e.Cg cg, com.badlogic.gdx.graphics.Cb cb, com.badlogic.gdx.graphics.Cb cb2) {
        this(550, 250, str, cg, cb, cb2);
        this.X = false;
    }

    private Cc(int i, int i2, java.lang.String str, com.apollodevelopments.GNW.b.e.Cg cg, com.badlogic.gdx.graphics.Cb cb, com.badlogic.gdx.graphics.Cb cb2) {
        this.X = true;
        this.U = true;
        this.O = i;
        this.P = i2;
        this.S = str;
        this.Q = cg;
        this.R = cb;
        a(0.0f, 0.0f, i, i2);
        a(i, i2);
        this.N = com.apollodevelopments.GNW.b.d.Cj.a();
        this.W = com.apollodevelopments.GNW.b.a.Cb.a();
        this.V = com.apollodevelopments.GNW.b.a.Ca.a();
        this.K = com.apollodevelopments.GNW.b.a.Cb.a(i, i2, cb2);
        this.L = com.apollodevelopments.GNW.b.a.Cb.a(i, i2, new com.badlogic.gdx.graphics.Cb(0.0f, 0.5f, 1.0f, 0.6f));
        l();
    }

    public Cc(int i, int i2, java.lang.String str, com.apollodevelopments.GNW.b.e.Cg cg, com.badlogic.gdx.graphics.Cb cb) {
        this(i, i2, str, cg, cb, new com.badlogic.gdx.graphics.Cb(0.0f, 0.52f, 1.0f, 0.3f));
    }

    /** Update the visible label (used by the 1x/2x/4x speed toggle). */
    public void setCaption(java.lang.String str) {
        this.S = str;
        if (this.T != null) {
            this.T.a(str);
        }
    }

    protected void l() {
        this.T = new com.badlogic.gdx.f.a.a.Cc(this.S, new com.badlogic.gdx.f.a.a.Cc.Ia(com.apollodevelopments.GNW.b.d.Cj.a(this.Q), this.R));
        this.T.i();
        c(this.T).a((float) this.O).b((float) this.P).m().h().g();
        m();
    }

    protected final void m() {
        a(new com.apollodevelopments.GNW.c.a.Cd(this));
    }

    @Override // com.badlogic.gdx.f.a.a.Ce, com.badlogic.gdx.f.a.a.Cs, com.badlogic.gdx.f.a.Ce, com.badlogic.gdx.f.a.Cb
    public final void a(com.badlogic.gdx.graphics.g2d.Ca ca, float f) {
        c(ca, f);
        super.a(ca, f);
    }

    protected void c(com.badlogic.gdx.graphics.g2d.Ca ca, float f) {
        com.badlogic.gdx.graphics.Cb cb = this.o;
        ca.a(cb.H, cb.I, cb.J, cb.K * f);
        if (this.X && this.M) {
            ca.a(this.L, this.f + this.T.f, this.g + this.T.g);
        } else {
            ca.a(this.K, this.f + this.T.f, this.g + this.T.g);
        }
    }
}
