package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ec1 {
    public ArrayList a;
    public final z2 b;
    public long c;

    public ec1(ArrayList arrayList, z2 z2Var, long j) {
        arrayList.getClass();
        z2Var.getClass();
        this.a = arrayList;
        this.b = z2Var;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec1)) {
            return false;
        }
        ec1 ec1Var = (ec1) obj;
        return um1.d(this.a, ec1Var.a) && this.b == ec1Var.b && this.c == ec1Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        ArrayList arrayList = this.a;
        long j = this.c;
        StringBuilder sb = new StringBuilder("GradientData(colors=");
        sb.append(arrayList);
        sb.append(", gradientType=");
        sb.append(this.b);
        sb.append(", animSpeed=");
        return pk4.o(sb, j, ")");
    }
}
