package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q6 {
    public final ou2 a;
    public final long b;
    public final String c;

    public q6(ou2 ou2Var, long j, String str) {
        ou2Var.getClass();
        str.getClass();
        this.a = ou2Var;
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q6)) {
            return false;
        }
        q6 q6Var = (q6) obj;
        return this.a == q6Var.a && this.b == q6Var.b && um1.d(this.c, q6Var.c);
    }
}
