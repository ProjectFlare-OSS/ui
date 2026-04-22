package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ov1 {
    public final long a;
    public final String b;
    public final String c;

    public ov1(long j, String str, String str2) {
        nv1 nv1Var = nv1.READY_TO_PING;
        str.getClass();
        str2.getClass();
        nv1Var.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ov1)) {
            return false;
        }
        ov1 ov1Var = (ov1) obj;
        if (this.a != ov1Var.a || !defpackage.um1.d(this.b, ov1Var.b) || !defpackage.um1.d(this.c, ov1Var.c)) {
            return false;
        }
        nv1 nv1Var = nv1.READY_TO_PING;
        return true;
    }

    public final int hashCode() {
        return nv1.READY_TO_PING.hashCode() + defpackage.rd.c(this.c, defpackage.rd.c(this.b, Long.hashCode(this.a) * 31));
    }

    public final String toString() {
        return "OfflineBufferedPingRecord(timestamp=" + this.a + ", gwsQueryId=" + this.b + ", url=" + this.c + ", eventState=" + nv1.READY_TO_PING + ")";
    }
}
