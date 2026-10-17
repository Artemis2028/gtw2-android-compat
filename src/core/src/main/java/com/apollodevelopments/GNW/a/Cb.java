package com.apollodevelopments.GNW.a;

/* loaded from: classes.dex */
public final class Cb {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public com.apollodevelopments.GNW.a.Cj f = new com.apollodevelopments.GNW.a.Cj(com.apollodevelopments.GNW.a.Cj.Ia.CITY);
    public com.apollodevelopments.GNW.a.Cj g = new com.apollodevelopments.GNW.a.Cj(com.apollodevelopments.GNW.a.Cj.Ia.SILO);
    public com.apollodevelopments.GNW.a.Cj h = new com.apollodevelopments.GNW.a.Cj(com.apollodevelopments.GNW.a.Cj.Ia.BOMBER);
    public com.apollodevelopments.GNW.a.Cj i = new com.apollodevelopments.GNW.a.Cj(com.apollodevelopments.GNW.a.Cj.Ia.SUBMARINE);
    public boolean j;

    public final java.lang.Object clone() {
        return e();
    }

    public final boolean a() {
        return this.e <= 0;
    }

    public final boolean b() {
        return this.f.b() <= 0;
    }

    public final boolean c() {
        return this.g.b() <= 0 && this.h.b() <= 0 && this.i.b() <= 0;
    }

    public final boolean d() {
        if (a()) {
            return true;
        }
        return (b() || c()) ? false : true;
    }

    public final void a(int i, com.apollodevelopments.GNW.a.Cj cj) {
        if (this.e + i <= this.d) {
            if (!(com.apollodevelopments.GNW.a.Cj.Ia.SUBMARINE.equals(cj.d) && cj.c() + 1 > this.c)) {
                if (!(com.apollodevelopments.GNW.a.Cj.Ia.SILO.equals(cj.d) && com.apollodevelopments.GNW.a.Cj.Ia.BOMBER.equals(cj.d) && cj.c() + 1 > this.b)) {
                    this.e += i;
                    if (i == 5) {
                        cj.a(i);
                    } else if (i == 10) {
                        cj.b(i);
                    } else if (i == 15) {
                        cj.c(i);
                    }
                }
            }
        }
    }

    public final com.apollodevelopments.GNW.a.Cb e() {
        com.apollodevelopments.GNW.a.Cb cb = new com.apollodevelopments.GNW.a.Cb();
        cb.h = this.h.a();
        cb.f = this.f.a();
        cb.g = this.g.a();
        cb.i = this.i.a();
        cb.a = this.a;
        cb.b = this.b;
        cb.c = this.c;
        cb.d = this.d;
        cb.e = this.e;
        return cb;
    }

    public final void a(java.lang.String str, com.apollodevelopments.GNW.Cc cc) {
        java.lang.String str2 = str + ".AB";
        com.apollodevelopments.GNW.a.Cj[] cjArr = {this.f, this.g, this.h, this.i};
        for (int i = 0; i < 4; i++) {
            com.apollodevelopments.GNW.a.Cj cj = cjArr[i];
            cc.a(str2 + "." + cj.d.name() + ".m5", cj.a);
            cc.a(str2 + "." + cj.d.name() + ".m10", cj.b);
            cc.a(str2 + "." + cj.d.name() + ".m15", cj.c);
        }
        cc.a(str + ".populationCount", this.a);
        cc.a(str + ".siloCount", this.b);
        cc.a(str + ".submarineCount", this.c);
        cc.a(str + ".maxPoints", this.d);
        cc.a(str + ".points", this.e);
    }

    public final void b(java.lang.String str, com.apollodevelopments.GNW.Cc cc) {
        java.lang.String str2 = str + ".AB";
        com.apollodevelopments.GNW.a.Cj.Ia[] iaArr = {com.apollodevelopments.GNW.a.Cj.Ia.CITY, com.apollodevelopments.GNW.a.Cj.Ia.SILO, com.apollodevelopments.GNW.a.Cj.Ia.BOMBER, com.apollodevelopments.GNW.a.Cj.Ia.SUBMARINE};
        for (int i = 0; i < 4; i++) {
            com.apollodevelopments.GNW.a.Cj.Ia ia = iaArr[i];
            switch (com.apollodevelopments.GNW.a.Cc.a[ia.ordinal()]) {
                case 1:
                    this.h.a(cc.b(str2 + "." + ia.name() + ".m5"));
                    this.h.b(cc.b(str2 + "." + ia.name() + ".m10"));
                    this.h.c(cc.b(str2 + "." + ia.name() + ".m15"));
                    break;
                case 2:
                    this.f.a(cc.b(str2 + "." + ia.name() + ".m5"));
                    this.f.b(cc.b(str2 + "." + ia.name() + ".m10"));
                    this.f.c(cc.b(str2 + "." + ia.name() + ".m15"));
                    break;
                case 3:
                    this.g.a(cc.b(str2 + "." + ia.name() + ".m5"));
                    this.g.b(cc.b(str2 + "." + ia.name() + ".m10"));
                    this.g.c(cc.b(str2 + "." + ia.name() + ".m15"));
                    break;
                case 4:
                    this.i.a(cc.b(str2 + "." + ia.name() + ".m5"));
                    this.i.b(cc.b(str2 + "." + ia.name() + ".m10"));
                    this.i.c(cc.b(str2 + "." + ia.name() + ".m15"));
                    break;
            }
        }
        this.e = cc.b(str + ".points");
    }

    public final void a(com.apollodevelopments.GNW.b.Cf cf) {
        com.apollodevelopments.GNW.b.Cf.Ia iaA = com.apollodevelopments.GNW.b.e.Cc.a(com.apollodevelopments.GNW.b.Cf.Ib.valueOf(cf.e));
        this.a += iaA.c;
        this.f.a(this.a * 5);
        this.b += iaA.a;
        this.c += iaA.b;
        this.d = (iaA.b * 5) + (iaA.a * 5) + this.d;
    }

    public final void b(int i, com.apollodevelopments.GNW.a.Cj cj) {
        if (!(com.apollodevelopments.GNW.a.Cj.Ia.CITY.equals(cj.d) && cj.c() <= this.a) && cj.c() != 0) {
            if (i != 5 || cj.a <= 0) {
                if (i != 10 || cj.b <= 0) {
                    if (i != 15 || cj.c <= 0) {
                        return;
                    }
                    cj.c -= i;
                    this.e -= i;
                    return;
                }
                cj.b -= i;
                this.e -= i;
                return;
            }
            cj.a -= i;
            this.e -= i;
        }
    }
}
