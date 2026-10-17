package com.apollodevelopments.GNW.c.b;

/* loaded from: classes.dex */
public final class Ca {
    public static com.badlogic.gdx.graphics.a.Cj a(com.apollodevelopments.GNW.a.Ci.Ia ia, com.apollodevelopments.GNW.d.Ca ca) {
        switch (ia) {
            case USA:
                return ca.a(com.apollodevelopments.GNW.d.Ca.Ia.usaBorder);
            case RUSSIA:
                return ca.a(com.apollodevelopments.GNW.d.Ca.Ia.russiaBorder);
            case CHINA:
                return ca.a(com.apollodevelopments.GNW.d.Ca.Ia.chinaBorder);
            default:
                return ca.a(com.apollodevelopments.GNW.d.Ca.Ia.defaultBorder);
        }
    }
}
