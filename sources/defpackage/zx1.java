package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zx1 {
    public final io2 a;
    public final ArrayList b;

    public zx1(io2 io2Var, ArrayList arrayList) {
        io2Var.getClass();
        arrayList.getClass();
        this.a = io2Var;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zx1)) {
            return false;
        }
        zx1 zx1Var = (zx1) obj;
        return um1.d(this.a, zx1Var.a) && um1.d(this.b, zx1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ListItemDataSortFilter(listenerCallback=" + this.a + ", filters=" + this.b + ")";
    }
}
