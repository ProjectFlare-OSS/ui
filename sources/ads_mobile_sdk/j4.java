package ads_mobile_sdk;

import defpackage.d25;
import defpackage.pk4;
import defpackage.pl3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j4 implements d25 {
    public final int a;

    public j4(int i) {
        this.a = i;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        pl3Var.z1 = this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j4) && this.a == ((j4) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return pk4.l(this.a, "AdServicesExtensionVersionSignal(adServicesExtensionVersion=", ")");
    }
}
