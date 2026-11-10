package com.apollodevelopments.GNW.d;

/* loaded from: classes.dex */
public final class Ca {
    static com.apollodevelopments.GNW.d.Ca a;
    java.util.Map<com.apollodevelopments.GNW.d.Ca.Ia, com.badlogic.gdx.graphics.a.Cj> b;

    public enum Ia {
        defaultBorder,
        russiaBorder,
        usaBorder,
        chinaBorder,
        russiaMapObject,
        usaMapObject,
        chinaMapObject,
        defaultMapObject,
        explosionObject,
        pointer,
        background,
        russiaInactiveMapObject,
        usaInactiveMapObject,
        chinaInactiveMapObject,
        europeBorder,
        africaBorder,
        southAmericaBorder,
        europeMapObject,
        africaMapObject,
        southAmericaMapObject,
        europeInactiveMapObject,
        africaInactiveMapObject,
        southAmericaInactiveMapObject
    }

    public static com.apollodevelopments.GNW.d.Ca a() {
        if (a == null) {
            a = new com.apollodevelopments.GNW.d.Ca();
        }
        return a;
    }

    private Ca() {
        c();
    }

    private void c() {
        this.b = new java.util.HashMap(com.apollodevelopments.GNW.d.Ca.Ia.values().length);
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.defaultBorder, new com.apollodevelopments.GNW.common.d.Ca(new com.badlogic.gdx.graphics.Cb(0.2f, 0.2f, 0.2f, 0.5f)));
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.defaultMapObject, new com.apollodevelopments.GNW.common.d.Ca(com.badlogic.gdx.graphics.Cb.c));
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.explosionObject, new com.apollodevelopments.GNW.common.d.Ca(com.badlogic.gdx.graphics.Cb.c, "rocketobject"));
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.pointer, new com.apollodevelopments.GNW.common.d.Ca(com.badlogic.gdx.graphics.Cb.c, "pointer"));
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.russiaBorder, new com.apollodevelopments.GNW.common.d.Ca(com.badlogic.gdx.graphics.Cb.y));
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.usaBorder, new com.apollodevelopments.GNW.common.d.Ca(com.badlogic.gdx.graphics.Cb.h));
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.chinaBorder, new com.apollodevelopments.GNW.common.d.Ca(com.badlogic.gdx.graphics.Cb.l));
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.russiaMapObject, new com.apollodevelopments.GNW.common.d.Ca(new com.badlogic.gdx.graphics.Cb(1.0f, 0.37f, 0.0f, 0.5f), "mapobject"));
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.usaMapObject, new com.apollodevelopments.GNW.common.d.Ca(new com.badlogic.gdx.graphics.Cb(0.0f, 0.5f, 1.0f, 0.5f), "mapobject"));
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.chinaMapObject, new com.apollodevelopments.GNW.common.d.Ca(new com.badlogic.gdx.graphics.Cb(0.0f, 1.0f, 0.5f, 0.5f), "mapobject"));
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.russiaInactiveMapObject, new com.apollodevelopments.GNW.common.d.Ca(new com.badlogic.gdx.graphics.Cb(0.5f, 0.185f, 0.0f, 0.5f), "mapobject"));
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.usaInactiveMapObject, new com.apollodevelopments.GNW.common.d.Ca(new com.badlogic.gdx.graphics.Cb(0.0f, 0.25f, 0.5f, 0.5f), "mapobject"));
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.chinaInactiveMapObject, new com.apollodevelopments.GNW.common.d.Ca(new com.badlogic.gdx.graphics.Cb(0.0f, 0.5f, 0.25f, 0.5f), "mapobject"));
        a(com.apollodevelopments.GNW.a.Ci.Ia.EUROPE, com.apollodevelopments.GNW.d.Ca.Ia.europeBorder, com.apollodevelopments.GNW.d.Ca.Ia.europeMapObject, com.apollodevelopments.GNW.d.Ca.Ia.europeInactiveMapObject);
        a(com.apollodevelopments.GNW.a.Ci.Ia.AFRICA, com.apollodevelopments.GNW.d.Ca.Ia.africaBorder, com.apollodevelopments.GNW.d.Ca.Ia.africaMapObject, com.apollodevelopments.GNW.d.Ca.Ia.africaInactiveMapObject);
        a(com.apollodevelopments.GNW.a.Ci.Ia.SOUTH_AMERICA, com.apollodevelopments.GNW.d.Ca.Ia.southAmericaBorder, com.apollodevelopments.GNW.d.Ca.Ia.southAmericaMapObject, com.apollodevelopments.GNW.d.Ca.Ia.southAmericaInactiveMapObject);
        this.b.put(com.apollodevelopments.GNW.d.Ca.Ia.background, new com.apollodevelopments.GNW.common.d.Ca(com.badlogic.gdx.graphics.Cb.c, "background"));
        for (com.badlogic.gdx.graphics.a.Cj cj : this.b.values()) {
            cj.a();
            ((com.apollodevelopments.GNW.common.d.Ca) cj).h = new com.badlogic.gdx.math.Ck(2880.0f, 1920.0f);
        }
    }

    /** Materials of an added side, built like the originals: opaque border, 0.5-alpha units, half-bright inactive units. */
    private void a(com.apollodevelopments.GNW.a.Ci.Ia side, com.apollodevelopments.GNW.d.Ca.Ia border, com.apollodevelopments.GNW.d.Ca.Ia mapObject, com.apollodevelopments.GNW.d.Ca.Ia inactive) {
        float[] c = com.apollodevelopments.GNW.nations.Nations.rgb(side);
        this.b.put(border, new com.apollodevelopments.GNW.common.d.Ca(new com.badlogic.gdx.graphics.Cb(c[0], c[1], c[2], 1.0f)));
        this.b.put(mapObject, new com.apollodevelopments.GNW.common.d.Ca(new com.badlogic.gdx.graphics.Cb(c[0], c[1], c[2], 0.5f), "mapobject"));
        this.b.put(inactive, new com.apollodevelopments.GNW.common.d.Ca(new com.badlogic.gdx.graphics.Cb(c[0] * 0.5f, c[1] * 0.5f, c[2] * 0.5f, 0.5f), "mapobject"));
    }

    public final com.badlogic.gdx.graphics.a.Cj a(com.apollodevelopments.GNW.d.Ca.Ia ia) {
        return this.b.get(ia);
    }

    public final void b() {
        java.util.Iterator<com.badlogic.gdx.graphics.a.Cj> it = this.b.values().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        a = null;
    }
}
