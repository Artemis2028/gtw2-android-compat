package com.apollodevelopments.GNW.c;

/* "Choose your opponent" screen. Layout shared with the player screen, see nations.NationPicker. */
public final class Cg extends com.apollodevelopments.GNW.c.Cb {
    com.apollodevelopments.GNW.a.Cg r;
    com.apollodevelopments.GNW.a.Ci.Ia s;
    java.util.Map<com.apollodevelopments.GNW.a.Ci.Ia, java.util.List<com.badlogic.gdx.graphics.a.Cg>> t;

    public Cg(com.apollodevelopments.GNW.Ca ca) {
        super(ca);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void c() {
        super.c();
        this.t = com.apollodevelopments.GNW.nations.NationPicker.previews();
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void a(java.lang.Object... objArr) {
        super.a(objArr);
        if (objArr != null && (objArr[0] instanceof com.apollodevelopments.GNW.a.Cg)) {
            this.r = (com.apollodevelopments.GNW.a.Cg) objArr[0];
            this.o.d();
            this.s = this.r.b.get(0).e;
            this.o.a(com.apollodevelopments.GNW.nations.NationPicker.table("Choose your opponent:", this.s, new com.apollodevelopments.GNW.nations.NationPicker.Callback() {
                @Override
                public void picked(com.apollodevelopments.GNW.a.Ci.Ia ia) {
                    com.apollodevelopments.GNW.c.Cg.a(com.apollodevelopments.GNW.c.Cg.this, ia);
                }
            }));
            return;
        }
        throw new java.lang.IllegalArgumentException("No new game bean");
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void b(float f) {
        super.b(f);
        this.j.a(this.f);
        com.apollodevelopments.GNW.nations.NationPicker.render(this.j, this.k, this.t, this.s);
        this.j.c();
    }

    static void a(com.apollodevelopments.GNW.c.Cg cg, com.apollodevelopments.GNW.a.Ci.Ia ia) {
        cg.r.a(ia, com.apollodevelopments.GNW.a.Cg.a(ia), false);
        cg.e.a(com.apollodevelopments.GNW.common.e.Ca.game2, cg.r);
    }
}
