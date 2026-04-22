package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ty3 {
    public static final uy3[] b = {new uy3(0), new uy3(4294967296L), new uy3(8589934592L)};
    public static final long c = a74.v(0, Float.NaN);
    public final long a;

    public /* synthetic */ ty3(long j) {
        this.a = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final long b(long j) {
        return b[(int) ((j & 1095216660480L) >>> 32)].a;
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static String d(long j) {
        long jB = b(j);
        if (uy3.a(jB, 0L)) {
            return "Unspecified";
        }
        if (uy3.a(jB, 4294967296L)) {
            return c(j) + ".sp";
        }
        if (!uy3.a(jB, 8589934592L)) {
            return "Invalid";
        }
        return c(j) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ty3) {
            return this.a == ((ty3) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d(this.a);
    }
}
