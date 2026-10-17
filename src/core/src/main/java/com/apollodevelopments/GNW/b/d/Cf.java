package com.apollodevelopments.GNW.b.d;

/* loaded from: classes.dex */
public final class Cf extends com.apollodevelopments.GNW.b.d.Cb {
    com.badlogic.gdx.graphics.a.Ce b;
    com.apollodevelopments.GNW.b.d.Cm c;

    public Cf(com.apollodevelopments.GNW.b.d.Cm cm) {
        this.c = cm;
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    protected final void c() {
        super.c();
        this.b = com.apollodevelopments.GNW.b.a.Ca.a().b.a(32.0f, 0.1f, 32.0f, com.apollodevelopments.GNW.b.a.Ca.a().c);
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public final java.lang.Class a() {
        return com.apollodevelopments.GNW.b.Ce.class;
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public final void a(com.apollodevelopments.GNW.b.Ca ca) {
        com.badlogic.gdx.graphics.a.Cg cg = new com.badlogic.gdx.graphics.a.Cg(this.b);
        cg.g = ca;
        cg.f.b(ca.b);
        this.a.add(cg);
    }

    @Override // com.apollodevelopments.GNW.b.d.Cb
    public final void b(com.apollodevelopments.GNW.a.Cd cd) {
        int i;
        com.apollodevelopments.GNW.b.d.Cm cm = this.c;
        com.apollodevelopments.GNW.b.Cb cb = cd.b;
        com.apollodevelopments.GNW.b.Ca ca = cd.a;
        if (cb.f == 15) {
            i = 6;
        } else if (cb.f == 10) {
            i = 4;
        } else if (cb.f != 5) {
            i = 0;
        } else {
            i = 2;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(i);
        for (com.apollodevelopments.GNW.b.Ch ch : cm.b) {
            if (ca == ch.e.b) {
                arrayList.add(ch);
                if (arrayList.size() == i) {
                    return;
                }
            }
        }
    }
}
