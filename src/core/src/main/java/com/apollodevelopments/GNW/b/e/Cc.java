package com.apollodevelopments.GNW.b.e;

/* loaded from: classes.dex */
public final class Cc {
    static com.apollodevelopments.GNW.b.e.Cc a;
    java.util.Map<com.apollodevelopments.GNW.a.Ci.Ia, java.util.Map<java.lang.Integer, java.util.List<com.apollodevelopments.GNW.b.Cf.Ib>>> b;

    private Cc() {
        b();
    }

    public static com.apollodevelopments.GNW.b.e.Cc a() {
        if (a == null) {
            a = new com.apollodevelopments.GNW.b.e.Cc();
        }
        return a;
    }

    private static boolean b(com.apollodevelopments.GNW.b.Cf.Ib ib) {
        return com.apollodevelopments.GNW.b.Cf.Ib.china.equals(ib) || com.apollodevelopments.GNW.b.Cf.Ib.russia.equals(ib) || com.apollodevelopments.GNW.b.Cf.Ib.usa.equals(ib);
    }

    private void b() {
        this.b = new java.util.HashMap(3);
        com.apollodevelopments.GNW.a.Ci.Ia ia = com.apollodevelopments.GNW.a.Ci.Ia.USA;
        java.util.HashMap map = new java.util.HashMap();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (com.apollodevelopments.GNW.b.Cf.Ib ib : com.apollodevelopments.GNW.b.Cf.Ib.values()) {
            if (!b(ib)) {
                arrayList.add(ib);
            }
        }
        map.put(0, arrayList);
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        arrayList2.add(com.apollodevelopments.GNW.b.Cf.Ib.china);
        arrayList2.add(com.apollodevelopments.GNW.b.Cf.Ib.russia);
        map.put(9, arrayList2);
        this.b.put(ia, map);
        com.apollodevelopments.GNW.a.Ci.Ia ia2 = com.apollodevelopments.GNW.a.Ci.Ia.RUSSIA;
        java.util.HashMap map2 = new java.util.HashMap();
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        for (com.apollodevelopments.GNW.b.Cf.Ib ib2 : com.apollodevelopments.GNW.b.Cf.Ib.values()) {
            if (!b(ib2)) {
                arrayList3.add(ib2);
            }
        }
        map2.put(0, arrayList3);
        java.util.ArrayList arrayList4 = new java.util.ArrayList();
        arrayList4.add(com.apollodevelopments.GNW.b.Cf.Ib.china);
        arrayList4.add(com.apollodevelopments.GNW.b.Cf.Ib.usa);
        map2.put(9, arrayList4);
        this.b.put(ia2, map2);
        com.apollodevelopments.GNW.a.Ci.Ia ia3 = com.apollodevelopments.GNW.a.Ci.Ia.CHINA;
        java.util.HashMap map3 = new java.util.HashMap();
        java.util.ArrayList arrayList5 = new java.util.ArrayList();
        for (com.apollodevelopments.GNW.b.Cf.Ib ib3 : com.apollodevelopments.GNW.b.Cf.Ib.values()) {
            if (!b(ib3)) {
                arrayList5.add(ib3);
            }
        }
        map3.put(0, arrayList5);
        java.util.ArrayList arrayList6 = new java.util.ArrayList();
        arrayList6.add(com.apollodevelopments.GNW.b.Cf.Ib.usa);
        arrayList6.add(com.apollodevelopments.GNW.b.Cf.Ib.russia);
        map3.put(9, arrayList6);
        this.b.put(ia3, map3);
        for (com.apollodevelopments.GNW.a.Ci.Ia added : new com.apollodevelopments.GNW.a.Ci.Ia[]{com.apollodevelopments.GNW.a.Ci.Ia.EUROPE, com.apollodevelopments.GNW.a.Ci.Ia.AFRICA, com.apollodevelopments.GNW.a.Ci.Ia.SOUTH_AMERICA}) {
            java.util.HashMap map4 = new java.util.HashMap();
            java.util.ArrayList arrayList7 = new java.util.ArrayList();
            for (com.apollodevelopments.GNW.b.Cf.Ib ib4 : com.apollodevelopments.GNW.b.Cf.Ib.values()) {
                if (!b(ib4) && !com.apollodevelopments.GNW.nations.Nations.isHome(added, ib4.name())) {
                    arrayList7.add(ib4);
                }
            }
            map4.put(0, arrayList7);
            java.util.ArrayList arrayList8 = new java.util.ArrayList();
            arrayList8.add(com.apollodevelopments.GNW.b.Cf.Ib.usa);
            arrayList8.add(com.apollodevelopments.GNW.b.Cf.Ib.russia);
            arrayList8.add(com.apollodevelopments.GNW.b.Cf.Ib.china);
            map4.put(9, arrayList8);
            this.b.put(added, map4);
        }
    }

    public final java.util.List<com.apollodevelopments.GNW.b.Cf.Ib> a(com.apollodevelopments.GNW.a.Ci.Ia ia, int i) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.util.Map.Entry<java.lang.Integer, java.util.List<com.apollodevelopments.GNW.b.Cf.Ib>> entry : this.b.get(ia).entrySet()) {
            if (i >= entry.getKey().intValue()) {
                arrayList.addAll(entry.getValue());
            }
        }
        return arrayList;
    }

    public static com.apollodevelopments.GNW.b.Cf.Ia a(com.apollodevelopments.GNW.b.Cf.Ib ib) {
        switch (ib) {
            case usa:
                return new com.apollodevelopments.GNW.b.Cf.Ia(30, 26, 6);
            case russia:
                return new com.apollodevelopments.GNW.b.Cf.Ia(30, 26, 6);
            case china:
                return new com.apollodevelopments.GNW.b.Cf.Ia(30, 26, 6);
            case alaska:
                return new com.apollodevelopments.GNW.b.Cf.Ia(8, 11, 1);
            case canada:
                return new com.apollodevelopments.GNW.b.Cf.Ia(30, 37, 5);
            case mexico:
                return new com.apollodevelopments.GNW.b.Cf.Ia(15, 14, 4);
            case greenland:
                return new com.apollodevelopments.GNW.b.Cf.Ia(0, 27, 0);
            case europe:
                return new com.apollodevelopments.GNW.b.Cf.Ia(30, 25, 5);
            case easteurope:
                return new com.apollodevelopments.GNW.b.Cf.Ia(25, 22, 5);
            case brazil:
                return new com.apollodevelopments.GNW.b.Cf.Ia(20, 24, 5);
            case chile:
                return new com.apollodevelopments.GNW.b.Cf.Ia(15, 20, 3);
            case sahara:
                return new com.apollodevelopments.GNW.b.Cf.Ia(20, 24, 3);
            case egipt:
                return new com.apollodevelopments.GNW.b.Cf.Ia(20, 24, 4);
            case africa:
                return new com.apollodevelopments.GNW.b.Cf.Ia(30, 40, 3);
            case middleeast:
                return new com.apollodevelopments.GNW.b.Cf.Ia(10, 13, 3);
            case kazakhstan:
                return new com.apollodevelopments.GNW.b.Cf.Ia(8, 9, 2);
            case india:
                return new com.apollodevelopments.GNW.b.Cf.Ia(30, 29, 5);
            case indonesia:
                return new com.apollodevelopments.GNW.b.Cf.Ia(15, 14, 3);
            case australia:
                return new com.apollodevelopments.GNW.b.Cf.Ia(15, 24, 3);
            case cuba:
                return new com.apollodevelopments.GNW.b.Cf.Ia(2, 1, 1);
            case japan:
                return new com.apollodevelopments.GNW.b.Cf.Ia(4, 3, 1);
            default:
                throw new java.lang.IllegalArgumentException("no countrytype defined");
        }
    }
}
