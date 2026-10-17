package com.apollodevelopments.GNW.b.d;

/* loaded from: classes.dex */
public final class Cl {
    public java.util.Map<java.lang.Class, com.apollodevelopments.GNW.b.d.Cb> a;
    com.apollodevelopments.GNW.a.Cf b;
    com.apollodevelopments.GNW.b.d.Ck c;
    com.apollodevelopments.GNW.b.d.Ca d;
    com.apollodevelopments.GNW.b.d.Cn e;
    java.util.List<com.apollodevelopments.GNW.b.c.Ca> f = new java.util.ArrayList();
    com.badlogic.gdx.graphics.a.Cg g;

    public Cl(java.util.List<com.apollodevelopments.GNW.b.d.Cb> list) {
        this.a = new java.util.HashMap(list.size());
        b(list);
        this.e = new com.apollodevelopments.GNW.b.d.Cn();
        a(this.e);
        c();
    }

    public final void a(com.apollodevelopments.GNW.a.Ci ci) {
        this.b = (com.apollodevelopments.GNW.a.Cf) ci;
        if (!this.a.containsKey(com.apollodevelopments.GNW.b.Cf.class)) {
            return;
        }
        ((com.apollodevelopments.GNW.b.d.Cg) this.a.get(com.apollodevelopments.GNW.b.Cf.class)).b = (com.apollodevelopments.GNW.a.Cf) ci;
    }

    public final void a(com.apollodevelopments.GNW.b.d.Ck ck) {
        this.c = ck;
        a((com.apollodevelopments.GNW.b.c.Ca) ck);
        ((com.apollodevelopments.GNW.b.d.Cm) this.a.get(com.apollodevelopments.GNW.b.Ch.class)).d = ck;
        ((com.apollodevelopments.GNW.b.d.Cd) this.a.get(com.apollodevelopments.GNW.b.Cc.class)).c = ck;
    }

    public final void a(com.apollodevelopments.GNW.b.d.Ca ca) {
        this.d = ca;
        ca.b = (com.apollodevelopments.GNW.b.d.Cd) this.a.get(com.apollodevelopments.GNW.b.Cc.class);
        ca.a = (com.apollodevelopments.GNW.b.d.Cm) this.a.get(com.apollodevelopments.GNW.b.Ch.class);
    }

    private void b(java.util.List<com.apollodevelopments.GNW.b.d.Cb> list) {
        for (com.apollodevelopments.GNW.b.d.Cb cb : list) {
            this.a.put(cb.a(), cb);
            a(cb);
        }
    }

    private void a(com.apollodevelopments.GNW.b.c.Ca ca) {
        this.f.add(ca);
    }

    private void c() {
        java.util.Iterator<com.apollodevelopments.GNW.b.d.Cb> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    public final void a(java.util.List<com.apollodevelopments.GNW.b.Ca> list) {
        for (com.apollodevelopments.GNW.b.Ca ca : list) {
            this.a.get(ca.getClass()).a(ca);
        }
        java.util.Iterator<com.apollodevelopments.GNW.b.d.Cb> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public final void a(com.badlogic.gdx.graphics.a.Cf cf, com.apollodevelopments.GNW.d.Ca ca) {
        for (com.apollodevelopments.GNW.b.c.Ca ca2 : this.f) {
            ca2.a(cf, ca);
            if (ca2 instanceof com.apollodevelopments.GNW.b.d.Cg) {
                cf.a();
            }
        }
    }

    public final void a(com.badlogic.gdx.graphics.g2d.Ch ch, com.badlogic.gdx.graphics.Ca ca) {
        java.util.Iterator<com.apollodevelopments.GNW.b.c.Ca> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().a(ch, ca);
        }
    }

    public final void a(long j) {
        for (com.apollodevelopments.GNW.b.c.Ca ca : this.f) {
            if (ca.a(j)) {
                ca.a(j, this);
            }
        }
    }

    public final void a(boolean z) {
        java.util.Iterator<com.apollodevelopments.GNW.b.d.Cb> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().a(z);
        }
    }

    public final void a(com.badlogic.gdx.math.Cl cl) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<com.apollodevelopments.GNW.b.d.Cb> it = this.a.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().a(cl));
        }
        java.util.Collections.sort(arrayList);
        java.util.Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            com.apollodevelopments.GNW.a.Ck ck = (com.apollodevelopments.GNW.a.Ck) it2.next();
            if (!a(ck.a) || !(ck.a.g instanceof com.apollodevelopments.GNW.b.Cd)) {
                com.badlogic.gdx.graphics.a.Cg cg = ck.a;
                if (this.g == null && a(cg)) {
                    this.g = cg;
                    this.e.a(this.g);
                    return;
                }
                if (this.g != cg) {
                    boolean zEquals = (this.g == null || this.g.g == null || cg == null || cg.g == null) ? false : ((com.apollodevelopments.GNW.b.Ca) this.g.g).c.equals(((com.apollodevelopments.GNW.b.Ca) cg.g).c);
                    if (zEquals) {
                        this.g = cg;
                    }
                    if (d()) {
                        com.apollodevelopments.GNW.b.Cb cb = (com.apollodevelopments.GNW.b.Cb) this.g.g;
                        this.e.a(this.g);
                        if (this.c.b.a()) {
                            this.c.a(java.lang.String.format(com.apollodevelopments.GNW.b.e.Cj.X_SEC_TO_START.f, java.lang.Float.valueOf(this.c.b.d)));
                            return;
                        }
                        if (this.b.c()) {
                            this.c.a(java.lang.String.format(com.apollodevelopments.GNW.b.e.Cj.TOO_MUCH_ICBM.f, java.lang.Integer.valueOf(this.b.f)));
                            return;
                        }
                        a(new com.apollodevelopments.GNW.a.Cd(cb, (com.apollodevelopments.GNW.b.Ca) cg.g));
                        if (!cb.a()) {
                            return;
                        }
                        this.e.a();
                        this.g = null;
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    private boolean d() {
        return this.g != null && (this.g.g instanceof com.apollodevelopments.GNW.b.Cb);
    }

    private boolean a(com.badlogic.gdx.graphics.a.Cg cg) {
        return ((com.apollodevelopments.GNW.b.Ca) cg.g).c.equals(this.b.e);
    }

    public final boolean a() {
        java.util.Iterator<com.apollodevelopments.GNW.a.Ci> it = this.c.b.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            i = it.next().g() ? i + 1 : i;
        }
        return i > 0;
    }

    public final void b() {
        this.c.a.b();
        java.util.Iterator<com.apollodevelopments.GNW.b.d.Cb> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    public final boolean a(com.apollodevelopments.GNW.a.Cd cd) {
        if (!cd.b.a(cd.a)) {
            return false;
        }
        this.a.get(cd.b.getClass()).a(cd);
        return true;
    }

    public final void b(com.apollodevelopments.GNW.a.Cd cd) {
        com.apollodevelopments.GNW.b.Cb cb = cd.b;
        com.apollodevelopments.GNW.b.Ca ca = cd.a;
        if (((cb instanceof com.apollodevelopments.GNW.b.Cc) || !cb.d) && !ca.d) {
            if (cd.b instanceof com.apollodevelopments.GNW.b.Ci) {
                com.apollodevelopments.GNW.b.Ci ci = (com.apollodevelopments.GNW.b.Ci) cd.b;
                java.util.Iterator<com.apollodevelopments.GNW.b.Ch> it = ci.h.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.apollodevelopments.GNW.b.Ch next = it.next();
                    if (next.e.equals(cd)) {
                        ci.h.remove(next);
                        break;
                    }
                }
            }
            this.a.get(ca.getClass()).b(cd);
            this.a.get(com.apollodevelopments.GNW.b.Cg.class).a(new com.apollodevelopments.GNW.b.Cg(cb, ca));
            if ((ca instanceof com.apollodevelopments.GNW.b.Cb) && !ca.d) {
                throw new java.lang.IllegalStateException("target instanceof BaseUnitModel && !target.isDestroyed() " + cb + " " + ca);
            }
            this.c.a(cd);
            this.d.a(cd);
        }
        if (!d() || !cd.a.d || !cd.a.equals(this.g.g)) {
            return;
        }
        this.e.a();
        this.g = null;
    }
}
