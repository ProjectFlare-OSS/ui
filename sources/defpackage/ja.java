package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ja extends w7 {
    public final int a;
    public final u8 b;

    public ja(int i, u8 u8Var) {
        this.a = i;
        this.b = u8Var;
    }

    public static ly2 b() {
        ly2 ly2Var = new ly2(7, false);
        ly2Var.b = null;
        ly2Var.c = u8.j;
        return ly2Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.b != u8.j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ja)) {
            return false;
        }
        ja jaVar = (ja) obj;
        return jaVar.a == this.a && jaVar.b == this.b;
    }

    public final int hashCode() {
        return Objects.hash(ja.class, Integer.valueOf(this.a), this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesGcmSiv Parameters (variant: ");
        sb.append(this.b);
        sb.append(", ");
        return pk4.n(sb, this.a, "-byte key)");
    }
}
