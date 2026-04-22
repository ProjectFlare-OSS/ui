package ads_mobile_sdk;

import defpackage.d25;
import defpackage.pl3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d32 implements d25 {
    public final c32 a;

    public d32(c32 c32Var) {
        this.a = c32Var;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        dt0 dt0Var;
        String str;
        pl3Var.getClass();
        c32 c32Var = this.a;
        if (c32Var == null || (dt0Var = c32Var.a) == null || (str = dt0Var.a) == null) {
            return;
        }
        long j = dt0Var.b;
        if (j > 0) {
            defpackage.os2 os2Var = pl3Var.S;
            os2Var.f = str;
            os2Var.g = Long.valueOf(j);
            os2Var.i = Boolean.valueOf(this.a.b);
            os2Var.h = Boolean.valueOf(this.a.b);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d32) && defpackage.um1.d(this.a, ((d32) obj).a);
    }

    public final int hashCode() {
        c32 c32Var = this.a;
        if (c32Var == null) {
            return 0;
        }
        return c32Var.hashCode();
    }

    public final String toString() {
        return "PerAppIdV2Signal(paidV2=" + this.a + ")";
    }
}
