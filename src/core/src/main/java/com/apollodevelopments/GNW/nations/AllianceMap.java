package com.apollodevelopments.GNW.nations;

import java.util.Collection;
import java.util.List;

/** Bounded lookups used by the Alliance screen (c/Cp). Every loop here terminates by construction. */
public final class AllianceMap {

    private AllianceMap() {
    }

    /** Index of the first owned-set containing {@code region}, or -1 (null/empty input included). */
    public static int ownerIndex(Object region, List<? extends Collection<?>> owned) {
        if (region == null || owned == null) {
            return -1;
        }
        for (int i = 0; i < owned.size(); i++) {
            Collection<?> c = owned.get(i);
            if (c != null && c.contains(region)) {
                return i;
            }
        }
        return -1;
    }

    /** The side owning {@code region} in this game, or null. */
    public static com.apollodevelopments.GNW.a.Ci owner(com.apollodevelopments.GNW.b.Cf region, List<com.apollodevelopments.GNW.a.Ci> sides) {
        if (region == null || sides == null) {
            return null;
        }
        java.util.List<java.util.List<com.apollodevelopments.GNW.b.Ca>> owned = new java.util.ArrayList<java.util.List<com.apollodevelopments.GNW.b.Ca>>(sides.size());
        for (com.apollodevelopments.GNW.a.Ci ci : sides) {
            owned.add(ci.d);
        }
        int i = ownerIndex(region, owned);
        return i < 0 ? null : sides.get(i);
    }
}
