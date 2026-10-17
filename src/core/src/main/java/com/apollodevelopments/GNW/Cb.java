package com.apollodevelopments.GNW;

/**
 * Difficulty. The original game had a global EASY/HARD setting (prefs key "v1_level", default EASY).
 * NORMAL was added in between. The level used by the game in progress is {@link #c}: it is set from
 * the new-game picker, or from the save slot on Continue; when unset the global setting applies.
 */
public final class Cb {
    static com.apollodevelopments.GNW.Cb a;
    com.apollodevelopments.GNW.Cc b = com.apollodevelopments.GNW.Cc.a();
    com.apollodevelopments.GNW.Cb.Ia c;

    public enum Ia {
        EASY,
        HARD,
        NORMAL;

        public static com.apollodevelopments.GNW.Cb.Ia parse(java.lang.String s, com.apollodevelopments.GNW.Cb.Ia def) {
            if (s != null) {
                for (com.apollodevelopments.GNW.Cb.Ia ia : values()) {
                    if (ia.name().equals(s)) {
                        return ia;
                    }
                }
            }
            return def;
        }

        /** EASY -> NORMAL -> HARD -> EASY */
        public com.apollodevelopments.GNW.Cb.Ia next() {
            return this == EASY ? NORMAL : this == NORMAL ? HARD : EASY;
        }
    }

    /** Global setting (default for new games). Missing key = EASY, as in the original. */
    public final com.apollodevelopments.GNW.Cb.Ia d() {
        return this.b.a("level") ? com.apollodevelopments.GNW.Cb.Ia.parse(this.b.c("level"), com.apollodevelopments.GNW.Cb.Ia.EASY) : com.apollodevelopments.GNW.Cb.Ia.EASY;
    }

    /** Level of the game in progress. */
    public final com.apollodevelopments.GNW.Cb.Ia e() {
        return this.c != null ? this.c : d();
    }

    /** Sets the level of the game in progress (not persisted here; the save slot stores it). */
    public final void b(com.apollodevelopments.GNW.Cb.Ia ia) {
        this.c = ia;
    }

    /** Original API: true when the game in progress is EASY. */
    public final boolean a() {
        return e() == com.apollodevelopments.GNW.Cb.Ia.EASY;
    }

    /** Original API: stores the global setting. */
    public final void a(com.apollodevelopments.GNW.Cb.Ia ia) {
        this.b.a("level", ia.name());
        this.b.b();
    }

    public static com.apollodevelopments.GNW.Cb b() {
        if (a == null) {
            a = new com.apollodevelopments.GNW.Cb();
        }
        return a;
    }
}
