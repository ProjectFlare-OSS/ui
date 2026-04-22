package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class al {

    @wg3("seq_num")
    public final String a;

    @wg3("preqs")
    public final int b;

    @wg3("preqs_in_session")
    public final int c;

    @wg3("time_in_session")
    public final long d;

    public al(int i, int i2, long j, String str) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof al)) {
            return false;
        }
        al alVar = (al) obj;
        return um1.d(this.a, alVar.a) && this.b == alVar.b && this.c == alVar.c && this.d == alVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + as4.b(this.c, as4.b(this.b, this.a.hashCode() * 31));
    }

    public final String toString() {
        return "AppStats(sequenceNumber=" + this.a + ", priorRequestCount=" + this.b + ", priorRequestInSessionCount=" + this.c + ", timeInSessionMilliseconds=" + this.d + ")";
    }
}
