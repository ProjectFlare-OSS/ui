package ads_mobile_sdk;

import defpackage.bs3;
import defpackage.d25;
import defpackage.pl3;
import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kh0 implements d25 {
    public final String a;

    public kh0(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        if (bs3.U(this.a)) {
            return;
        }
        pl3Var.g1 = this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kh0) && defpackage.um1.d(this.a, ((kh0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return s82.q("ExperimentIdsSignal(experimentIds=", this.a, ")");
    }
}
