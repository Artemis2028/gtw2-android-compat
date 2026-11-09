package com.apollodevelopments.GNW.a;

/* loaded from: classes.dex */
public class Ci {
    public com.apollodevelopments.GNW.a.Ci.Ia e;
    public int g;
    public int h;
    public com.apollodevelopments.GNW.a.Cb k;
    public java.util.List<com.apollodevelopments.GNW.b.Ca> d = new java.util.ArrayList();
    java.util.Set<com.apollodevelopments.GNW.b.Ca> c = new java.util.HashSet();
    int a = b();
    public int f = 0;
    boolean b = true;
    public com.apollodevelopments.GNW.a.Cb i = new com.apollodevelopments.GNW.a.Cb();
    public com.apollodevelopments.GNW.a.Cb j = new com.apollodevelopments.GNW.a.Cb();

    public enum Ia {
        USA,
        RUSSIA,
        CHINA,
        // Added sides (see com.apollodevelopments.GNW.nations.Nations). Appended so the
        // ordinals of the original three stay unchanged; saves store name().
        EUROPE,
        AFRICA,
        SOUTH_AMERICA
    }

    public void a() {
        this.c = new java.util.HashSet();
        this.a = b();
        this.f = 0;
        this.b = true;
        this.j = new com.apollodevelopments.GNW.a.Cb();
        if (this.i.j) {
            this.i = new com.apollodevelopments.GNW.a.Cb();
            for (com.apollodevelopments.GNW.b.Ca ca : this.d) {
                if (ca instanceof com.apollodevelopments.GNW.b.Cf) {
                    this.i.a((com.apollodevelopments.GNW.b.Cf) ca);
                    ((com.apollodevelopments.GNW.b.Cf) ca).c = this.e;
                }
            }
        } else {
            this.i = this.k.e();
        }
        this.g = 0;
        this.h = 0;
        for (com.apollodevelopments.GNW.b.Ca ca2 : this.d) {
            if ((ca2 instanceof com.apollodevelopments.GNW.b.Cf) && !com.apollodevelopments.GNW.nations.Nations.isHome(this.e, ((com.apollodevelopments.GNW.b.Cf) ca2).e)) {
                this.a += 2;
            }
        }
        h();
    }

    private void h() {
        java.util.Iterator<com.apollodevelopments.GNW.b.Ca> it = this.d.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof com.apollodevelopments.GNW.b.Cf)) {
                it.remove();
            }
        }
    }

    public final void c(com.apollodevelopments.GNW.b.Ca ca) {
        this.d.add(ca);
        if (ca instanceof com.apollodevelopments.GNW.b.Cd) {
            this.g += ((com.apollodevelopments.GNW.b.Cd) ca).e;
            return;
        }
        if (ca instanceof com.apollodevelopments.GNW.b.Ci) {
            this.h = (((com.apollodevelopments.GNW.b.Ci) ca).f * ((com.apollodevelopments.GNW.b.Cb) ((com.apollodevelopments.GNW.b.Ci) ca)).e) + this.h;
            return;
        }
        if ((ca instanceof com.apollodevelopments.GNW.b.Cf) && !com.apollodevelopments.GNW.nations.Nations.isHome(this.e, ((com.apollodevelopments.GNW.b.Cf) ca).e)) {
            this.a += 2;
            ((com.apollodevelopments.GNW.b.Cf) ca).c = this.e;
            this.i.a((com.apollodevelopments.GNW.b.Cf) ca);
            return;
        }
        if (ca instanceof com.apollodevelopments.GNW.b.Cc) {
            this.h += ((com.apollodevelopments.GNW.b.Cc) ca).f;
        } else if (ca instanceof com.apollodevelopments.GNW.b.Cf) {
            this.i.a((com.apollodevelopments.GNW.b.Cf) ca);
        }
    }

    public final void a(int i) {
        this.h -= i;
    }

    public final boolean c() {
        return this.f >= this.a;
    }

    /** Launch budget for this round ({@code a} in {@code [used/budget]}). */
    public final int launchBudget() {
        return this.a;
    }

    public final java.util.List<com.apollodevelopments.GNW.b.Cf> e() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (com.apollodevelopments.GNW.b.Ca ca : this.d) {
            if (ca instanceof com.apollodevelopments.GNW.b.Cf) {
                arrayList.add((com.apollodevelopments.GNW.b.Cf) ca);
            }
        }
        return arrayList;
    }

    public final int f() {
        return e().size();
    }

    public final boolean g() {
        if (!this.b) {
            return true;
        }
        if (this.g != 0 && this.h != 0) {
            return false;
        }
        this.b = false;
        com.apollodevelopments.GNW.b.Ce ceD = d();
        if (ceD != null) {
            ceD.d = true;
        }
        return true;
    }

    public final void a(com.apollodevelopments.GNW.Cc cc, int i) {
        this.e = com.apollodevelopments.GNW.a.Ci.Ia.valueOf(cc.c("player." + i));
        this.i.b(i + "." + this.e.name(), cc);
        for (java.lang.String str : cc.c("player." + i + ".country").split(",")) {
            com.apollodevelopments.GNW.b.Cf cf = com.apollodevelopments.GNW.b.a.Ca.a().b().get(str.toLowerCase());
            cf.c = this.e;
            c(cf);
        }
    }

    protected int b() {
        return 4;
    }

    public java.lang.String toString() {
        return java.lang.String.format("%-8s [%d/%d][Silo: %s MT Population: %s mln] Points: %d", this.e.name(), java.lang.Integer.valueOf(this.f), java.lang.Integer.valueOf(this.a), java.lang.Integer.valueOf(this.h), java.lang.Integer.valueOf(this.g), java.lang.Integer.valueOf(this.i.e));
    }

    public final com.apollodevelopments.GNW.b.Ce d() {
        for (com.apollodevelopments.GNW.b.Ca ca : this.d) {
            if (ca instanceof com.apollodevelopments.GNW.b.Ce) {
                return (com.apollodevelopments.GNW.b.Ce) ca;
            }
        }
        return null;
    }
}
