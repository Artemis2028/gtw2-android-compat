package com.apollodevelopments.GNW;

/* loaded from: classes.dex */
public final class Ca extends com.badlogic.gdx.Ce {
    public com.apollodevelopments.GNW.common.e.Cb b;
    public com.apollodevelopments.GNW.common.a.Ca c;

    public Ca(com.apollodevelopments.GNW.common.a.Ca ca) {
        this.c = ca;
    }

    public final void a(java.lang.Enum<?> r2, java.lang.Object... objArr) {
        this.b.a(r2, objArr);
    }

    @Override // com.badlogic.gdx.Ce, com.badlogic.gdx.Cb
    public final void c() {
        java.util.Iterator<com.apollodevelopments.GNW.common.e.Cc> it = this.b.a.iterator();
        while (it.hasNext()) {
            it.next().c.b();
        }
        com.apollodevelopments.GNW.b.d.Cj.a().b();
        com.apollodevelopments.GNW.b.d.Cp cpA = com.apollodevelopments.GNW.b.d.Cp.a();
        cpA.b.entrySet();
        java.util.Iterator<java.util.Map.Entry<com.apollodevelopments.GNW.b.d.Cp.Ia, com.badlogic.gdx.b.Cb>> it2 = cpA.b.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().b();
        }
        com.apollodevelopments.GNW.b.d.Cp.a = null;
        com.apollodevelopments.GNW.b.a.Ca.a();
        com.apollodevelopments.GNW.b.a.Ca.a = null;
        com.apollodevelopments.GNW.Cc.a();
        com.apollodevelopments.GNW.Cc.a = null;
    }

    @Override // com.badlogic.gdx.Cb
    public final void a() {
        this.b = new com.apollodevelopments.GNW.common.e.Cb(this);
        this.b.a(new com.apollodevelopments.GNW.common.e.Cc(com.apollodevelopments.GNW.common.e.Ca.loading, com.apollodevelopments.GNW.common.e.Ca.exit, new com.apollodevelopments.GNW.c.Cai(this)));
        this.b.a(com.apollodevelopments.GNW.common.e.Ca.loading, new java.lang.Object[0]);
    }
}
