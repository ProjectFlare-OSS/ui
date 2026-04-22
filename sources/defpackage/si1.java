package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class si1 {
    public final int a;
    public final String b;
    public final int[] c;
    public final ut3 d;

    public si1(int i, String str, int[] iArr, ut3 ut3Var) {
        iArr.getClass();
        this.a = i;
        this.b = str;
        this.c = iArr;
        this.d = ut3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof si1)) {
            return false;
        }
        si1 si1Var = (si1) obj;
        return this.a == si1Var.a && this.b.equals(si1Var.b) && um1.d(this.c, si1Var.c) && this.d == si1Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((Arrays.hashCode(this.c) + s82.k(Integer.hashCode(this.a) * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        return "IconStyleData(viewType=" + this.a + ", title=" + this.b + ", iconResIds=" + Arrays.toString(this.c) + ", style=" + this.d + ")";
    }
}
