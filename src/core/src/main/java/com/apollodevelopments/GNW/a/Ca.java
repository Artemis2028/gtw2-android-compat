package com.apollodevelopments.GNW.a;

/* loaded from: classes.dex */
public final class Ca extends com.apollodevelopments.GNW.a.Ci {
    public java.util.List<com.apollodevelopments.GNW.a.Cd> c = new java.util.ArrayList();
    java.util.List<com.apollodevelopments.GNW.a.Cd> b = new java.util.ArrayList();
    public java.util.List<com.apollodevelopments.GNW.a.Cd> a = new java.util.ArrayList();

    @Override // com.apollodevelopments.GNW.a.Ci
    public final void a() {
        super.a();
        this.c = new java.util.ArrayList();
        this.b = new java.util.ArrayList();
        this.a = new java.util.ArrayList();
    }

    public final void a(com.apollodevelopments.GNW.a.Cd cd) {
        for (com.apollodevelopments.GNW.a.Cd cd2 : this.c) {
            if (cd2.equals(cd)) {
                this.c.remove(cd2);
                if (cd.a.d) {
                    this.a.remove(cd2);
                    return;
                }
                return;
            }
        }
    }

    public final boolean a(com.apollodevelopments.GNW.b.Ca ca) {
        java.util.Iterator<com.apollodevelopments.GNW.a.Cd> it = this.c.iterator();
        while (it.hasNext()) {
            if (it.next().a == ca) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(com.apollodevelopments.GNW.b.Ca ca) {
        java.util.Iterator<com.apollodevelopments.GNW.a.Cd> it = this.c.iterator();
        while (it.hasNext()) {
            if (it.next().b == ca) {
                return true;
            }
        }
        return false;
    }
}
