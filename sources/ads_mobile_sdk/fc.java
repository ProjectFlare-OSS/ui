package ads_mobile_sdk;

import defpackage.d25;
import defpackage.pl3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fc implements d25 {
    public final String a;
    public final Boolean b;

    public fc(String str, Boolean bool) {
        this.a = str;
        this.b = bool;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        String str = this.a;
        if (str != null) {
            defpackage.os2 os2Var = pl3Var.S;
            os2Var.n = str;
            os2Var.o = this.b;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc)) {
            return false;
        }
        fc fcVar = (fc) obj;
        return defpackage.um1.d(this.a, fcVar.a) && defpackage.um1.d(this.b, fcVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "AmazonFireAdIdSignal(advertisingId=" + this.a + ", limitAdTracking=" + this.b + ")";
    }
}
