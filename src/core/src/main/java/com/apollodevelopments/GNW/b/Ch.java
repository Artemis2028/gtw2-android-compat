package com.apollodevelopments.GNW.b;

/* loaded from: classes.dex */
public class Ch extends com.apollodevelopments.GNW.b.Ca {
    public com.apollodevelopments.GNW.a.Cd e;
    public com.apollodevelopments.GNW.common.b.Ca f;

    @Override // com.apollodevelopments.GNW.b.Ca
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        if (!super.equals(obj)) {
            return false;
        }
        com.apollodevelopments.GNW.b.Ch ch = (com.apollodevelopments.GNW.b.Ch) obj;
        if (this.e == null ? ch.e != null : !this.e.equals(ch.e)) {
            return false;
        }
        if (this.f != null) {
            if (this.f.equals(ch.f)) {
                return true;
            }
        } else if (ch.f == null) {
            return true;
        }
        return false;
    }

    @Override // com.apollodevelopments.GNW.b.Ca
    public int hashCode() {
        return (((this.e != null ? this.e.hashCode() : 0) + (super.hashCode() * 31)) * 31) + (this.f != null ? this.f.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "Rocket{attackBean=" + this.e.toString() + '}';
    }

    public Ch(com.apollodevelopments.GNW.a.Cd cd, com.apollodevelopments.GNW.common.b.Ca ca) {
        super(cd.b.b);
        this.e = cd;
        this.f = ca;
    }
}
