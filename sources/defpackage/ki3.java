package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ki3 {
    public static final /* synthetic */ int d = 0;
    public final long a;
    public final long b;
    public final float c;

    static {
        wx4.c(4278190080L);
    }

    public ki3(long j, long j2, float f) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ki3)) {
            return false;
        }
        ki3 ki3Var = (ki3) obj;
        return s50.c(this.a, ki3Var.a) && hh2.a(this.b, ki3Var.b) && this.c == ki3Var.c;
    }

    public final int hashCode() {
        int i = s50.g;
        return Float.hashCode(this.c) + pk4.h(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        return "Shadow(color=" + ((Object) s50.i(this.a)) + ", offset=" + ((Object) hh2.d(this.b)) + ", blurRadius=" + this.c + ')';
    }
}
