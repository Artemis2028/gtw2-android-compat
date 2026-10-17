package com.apollodevelopments.GNW.common.e;

/* loaded from: classes.dex */
public final class Cb {
    public java.util.List<com.apollodevelopments.GNW.common.e.Cc> a = new java.util.ArrayList();
    public com.apollodevelopments.GNW.common.e.Cc b;
    com.badlogic.gdx.Ce c;

    public Cb(com.badlogic.gdx.Ce ce) {
        this.c = ce;
    }

    public final void a(com.apollodevelopments.GNW.common.e.Cc cc) {
        this.a.add(cc);
    }

    public final void a(java.lang.Enum<?> r4, java.lang.Object... objArr) {
        for (com.apollodevelopments.GNW.common.e.Cc cc : this.a) {
            if (cc.a.equals(r4)) {
                this.b = cc;
                cc.c.a(objArr);
                this.c.a(cc.c);
                return;
            }
        }
    }
}
