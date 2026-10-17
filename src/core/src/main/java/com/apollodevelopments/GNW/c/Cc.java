package com.apollodevelopments.GNW.c;

/* "Choose player" screen. Layout shared with the opponent screen, see nations.NationPicker. */
public final class Cc extends com.apollodevelopments.GNW.c.Cb {
    java.util.Map<com.apollodevelopments.GNW.a.Ci.Ia, java.util.List<com.badlogic.gdx.graphics.a.Cg>> r;

    public Cc(com.apollodevelopments.GNW.Ca ca) {
        super(ca);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void c() {
        super.c();
        this.r = com.apollodevelopments.GNW.nations.NationPicker.previews();
    }

    @Override // com.apollodevelopments.GNW.c.Ca
    public final void a(java.lang.Object... objArr) {
        super.a(objArr);
        this.o.d();
        this.o.a(com.apollodevelopments.GNW.nations.NationPicker.table("Choose player:", null, new com.apollodevelopments.GNW.nations.NationPicker.Callback() {
            @Override
            public void picked(com.apollodevelopments.GNW.a.Ci.Ia ia) {
                com.apollodevelopments.GNW.c.Cc.a(com.apollodevelopments.GNW.c.Cc.this, ia);
            }
        }));
    }

    @Override // com.apollodevelopments.GNW.c.Cb, com.apollodevelopments.GNW.c.Ca
    public final void b(float f) {
        super.b(f);
        this.j.a(this.f);
        com.apollodevelopments.GNW.nations.NationPicker.render(this.j, this.k, this.r, null);
        this.j.c();
    }

    static void a(com.apollodevelopments.GNW.c.Cc cc, com.apollodevelopments.GNW.a.Ci.Ia ia) {
        com.apollodevelopments.GNW.Ca ca = cc.e;
        com.apollodevelopments.GNW.common.e.Ca ca2 = com.apollodevelopments.GNW.common.e.Ca.game1;
        com.apollodevelopments.GNW.a.Cg cg = new com.apollodevelopments.GNW.a.Cg();
        cg.c();
        cg.a(ia, com.apollodevelopments.GNW.nations.Nations.home(ia), true);
        ca.a(ca2, cg);
    }
}
