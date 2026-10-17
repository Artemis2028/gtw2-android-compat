package com.apollodevelopments.GNW;

/* loaded from: classes.dex */
public final class Cb {
    static com.apollodevelopments.GNW.Cb a;
    com.apollodevelopments.GNW.Cc b = com.apollodevelopments.GNW.Cc.a();

    public enum Ia {
        EASY,
        HARD
    }

    public final boolean a() {
        if (this.b.a("level")) {
            return com.apollodevelopments.GNW.Cb.Ia.EASY.name().equals(this.b.c("level"));
        }
        return true;
    }

    public final void a(com.apollodevelopments.GNW.Cb.Ia ia) {
        this.b.a("level", ia.name());
        this.b.b();
    }

    public static com.apollodevelopments.GNW.Cb b() {
        if (a == null) {
            a = new com.apollodevelopments.GNW.Cb();
        }
        return a;
    }
}
