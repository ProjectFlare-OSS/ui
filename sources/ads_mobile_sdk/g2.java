package ads_mobile_sdk;

import defpackage.d25;
import defpackage.pl3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g2 implements d25 {
    public final defpackage.r7 a;

    public g2(defpackage.r7 r7Var) {
        this.a = r7Var;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        defpackage.r7 r7Var = this.a;
        if (r7Var != null) {
            defpackage.os2 os2Var = pl3Var.S;
            os2Var.j = r7Var.a;
            os2Var.k = Boolean.valueOf(r7Var.b);
            os2Var.l = "adid";
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g2) && defpackage.um1.d(this.a, ((g2) obj).a);
    }

    public final int hashCode() {
        defpackage.r7 r7Var = this.a;
        if (r7Var == null) {
            return 0;
        }
        return r7Var.hashCode();
    }

    public final String toString() {
        return "AdIdInfoSignal(adIdInfo=" + this.a + ")";
    }
}
