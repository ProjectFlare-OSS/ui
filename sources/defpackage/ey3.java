package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ey3 {
    public static final /* synthetic */ int c = 0;
    public final long a;
    public final long b;

    static {
        a74.q(0);
        a74.q(0);
    }

    public ey3(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ey3)) {
            return false;
        }
        ey3 ey3Var = (ey3) obj;
        return ty3.a(this.a, ey3Var.a) && ty3.a(this.b, ey3Var.b);
    }

    public final int hashCode() {
        uy3[] uy3VarArr = ty3.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) ty3.d(this.a)) + ", restLine=" + ((Object) ty3.d(this.b)) + ')';
    }
}
