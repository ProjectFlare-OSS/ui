package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kh3 {
    public static final jh3 Companion = new jh3();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ kh3(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            q74.Y(i, 15, ih3.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kh3)) {
            return false;
        }
        kh3 kh3Var = (kh3) obj;
        return um1.d(this.a, kh3Var.a) && um1.d(this.b, kh3Var.b) && this.c == kh3Var.c && this.d == kh3Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + pk4.e(this.c, s82.k(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public kh3(String str, String str2, int i, long j) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
