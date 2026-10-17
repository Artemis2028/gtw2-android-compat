package com.apollodevelopments.GNW.a;

/* loaded from: classes.dex */
public final class Ce {
    public float d;
    public float e;
    public java.util.List<com.apollodevelopments.GNW.a.Ci> a = new java.util.ArrayList();
    public java.util.List<java.lang.String> c = new java.util.ArrayList();
    public java.util.Map<com.apollodevelopments.GNW.a.Ci.Ia, com.apollodevelopments.GNW.a.Ci> b = new java.util.EnumMap(com.apollodevelopments.GNW.a.Ci.Ia.class);

    public final void a(java.lang.String str) {
        this.c.add(str);
        if (this.c.size() > 5) {
            this.c.remove(0);
        }
    }

    public final void a(com.apollodevelopments.GNW.a.Ci ci) {
        this.a.add(ci);
        this.b.put(ci.e, ci);
    }

    public final com.apollodevelopments.GNW.a.Ci a(com.apollodevelopments.GNW.a.Ci.Ia ia) {
        return this.b.get(ia);
    }

    public final boolean a() {
        return this.d >= 0.0f;
    }
}
