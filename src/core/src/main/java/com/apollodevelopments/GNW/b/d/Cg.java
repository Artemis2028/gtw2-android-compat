package com.apollodevelopments.GNW.b.d;

/* loaded from: classes.dex */
public final class Cg extends com.apollodevelopments.GNW.b.d.Cb {
    com.apollodevelopments.GNW.a.Cf b;

    @Override // com.apollodevelopments.GNW.b.d.Cb
    protected final void c() {
        super.c();
        java.util.List<com.badlogic.gdx.graphics.a.Ce> listD = com.apollodevelopments.GNW.b.a.Ca.a().d();
        java.util.Map<java.lang.String, com.apollodevelopments.GNW.b.Cf> mapB = com.apollodevelopments.GNW.b.a.Ca.a().b();
        for (com.badlogic.gdx.graphics.a.Ce ce : listD) {
            com.apollodevelopments.GNW.b.Cf cf = mapB.get(((com.badlogic.gdx.graphics.a.c.Cb) ce.e.a(java.lang.Object.class)[0]).a);
            com.badlogic.gdx.graphics.a.Cg cg = new com.badlogic.gdx.graphics.a.Cg(ce);
            cg.g = cf;
            this.a.add(cg);
        }
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public final void d() {
        java.util.Iterator<com.badlogic.gdx.graphics.a.Cg> it = this.a.iterator();
        while (it.hasNext()) {
            ((com.apollodevelopments.GNW.b.Cf) it.next().g).c = null;
        }
        if (this.a == null) {
        }
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public final java.lang.Class a() {
        return com.apollodevelopments.GNW.b.Cf.class;
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public final void a(com.apollodevelopments.GNW.b.Ca ca) {
        com.apollodevelopments.GNW.b.Cf cf = (com.apollodevelopments.GNW.b.Cf) ca;
        for (com.badlogic.gdx.graphics.a.Cg cg : this.a) {
            if (cg.g.equals(cf)) {
                ((com.apollodevelopments.GNW.b.Cf) cg.g).c = cf.c;
            }
        }
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb, com.apollodevelopments.GNW.b.c.Ca
    public final void a(com.badlogic.gdx.graphics.a.Cf cf, com.apollodevelopments.GNW.d.Ca ca) {
        if (this.a != null) {
            for (com.badlogic.gdx.graphics.a.Cg cg : this.a) {
                com.apollodevelopments.GNW.b.Cf cf2 = (com.apollodevelopments.GNW.b.Cf) cg.g;
                if (com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA.equals(cf2.c)) {
                    cf.a(cg, ca.a(com.apollodevelopments.GNW.d.Ca.Ia.russiaBorder));
                } else if (com.apollodevelopments.GNW.a.Ci.Ia.USA.equals(cf2.c)) {
                    cf.a(cg, ca.a(com.apollodevelopments.GNW.d.Ca.Ia.usaBorder));
                } else if (com.apollodevelopments.GNW.a.Ci.Ia.CHINA.equals(cf2.c)) {
                    cf.a(cg, ca.a(com.apollodevelopments.GNW.d.Ca.Ia.chinaBorder));
                } else {
                    cf.a(cg, ca.a(com.apollodevelopments.GNW.d.Ca.Ia.defaultBorder));
                }
            }
        }
    }

    public final java.util.List<com.badlogic.gdx.math.Cl> a(com.apollodevelopments.GNW.b.Cf.Ib ib) {
        java.lang.String strValueOf = java.lang.String.valueOf(ib);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<com.badlogic.gdx.graphics.a.Cg> it = this.a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.badlogic.gdx.graphics.a.Cg next = it.next();
            if (strValueOf.equals(((com.apollodevelopments.GNW.b.Cf) next.g).e)) {
                arrayList.addAll(((com.apollodevelopments.GNW.b.Cf) next.g).i);
                break;
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new java.lang.IllegalArgumentException(strValueOf);
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public final boolean a(com.badlogic.gdx.graphics.Ca ca, com.badlogic.gdx.graphics.a.Cg cg) {
        return false;
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public final void b() {
        java.util.Collections.sort(this.a, new com.apollodevelopments.GNW.b.d.Ch(this));
    }
}
