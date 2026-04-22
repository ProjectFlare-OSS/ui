package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d04 {
    public static final c04 Companion = new c04();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ d04(long j, long j2, long j3, int i) {
        if (1 != (i & 1)) {
            q74.Y(i, 1, b04.a.d());
            throw null;
        }
        this.a = j;
        this.b = (i & 2) == 0 ? j * 1000 : j2;
        if ((i & 4) == 0) {
            this.c = j / 1000;
        } else {
            this.c = j3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d04) && this.a == ((d04) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public d04(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
