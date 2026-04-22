package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ry3 {
    public static final long b = vl5.e(0, 0);
    public static final /* synthetic */ int c = 0;
    public final long a;

    public /* synthetic */ ry3(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ry3) {
            return this.a == ((ry3) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextRange(");
        long j = this.a;
        sb.append((int) (j >> 32));
        sb.append(", ");
        return s82.s(sb, (int) (j & 4294967295L), ')');
    }
}
