package defpackage;

import android.app.PendingIntent;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h25 extends x73 {
    public final PendingIntent a;
    public final boolean b;

    public h25(PendingIntent pendingIntent, boolean z) {
        if (pendingIntent == null) {
            ki4.q("Null pendingIntent");
            throw null;
        }
        this.a = pendingIntent;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x73) {
            h25 h25Var = (h25) ((x73) obj);
            if (this.a.equals(h25Var.a) && this.b == h25Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.b ? 1237 : 1231) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return s82.u(pk4.s("ReviewInfo{pendingIntent=", this.a.toString(), ", isNoOp="), this.b, "}");
    }
}
