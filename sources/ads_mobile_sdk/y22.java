package ads_mobile_sdk;

import defpackage.d25;
import defpackage.pl3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y22 implements d25 {
    public final dt0 a;

    public y22(dt0 dt0Var) {
        this.a = dt0Var;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        String str;
        pl3Var.getClass();
        dt0 dt0Var = this.a;
        if (dt0Var == null || (str = dt0Var.a) == null) {
            return;
        }
        long j = dt0Var.b;
        if (j > 0) {
            long j2 = (j - 978307200000L) / 1000;
            defpackage.os2 os2Var = pl3Var.S;
            os2Var.c = str;
            os2Var.d = Long.valueOf(j);
            os2Var.e = j2 < 0 ? 0L : Long.valueOf(j2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y22) && defpackage.um1.d(this.a, ((y22) obj).a);
    }

    public final int hashCode() {
        dt0 dt0Var = this.a;
        if (dt0Var == null) {
            return 0;
        }
        return dt0Var.hashCode();
    }

    public final String toString() {
        return "PerAppIdV1Signal(paidV1Info=" + this.a + ")";
    }
}
