package ads_mobile_sdk;

import defpackage.d25;
import defpackage.pl3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ag implements d25 {
    public final defpackage.yk a;

    public ag(defpackage.yk ykVar) {
        this.a = ykVar;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        defpackage.yk ykVar = this.a;
        if (ykVar != null) {
            defpackage.os2 os2Var = pl3Var.S;
            os2Var.a = ykVar.a;
            os2Var.b = Integer.valueOf(ykVar.b);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ag) && defpackage.um1.d(this.a, ((ag) obj).a);
    }

    public final int hashCode() {
        defpackage.yk ykVar = this.a;
        if (ykVar == null) {
            return 0;
        }
        return ykVar.hashCode();
    }

    public final String toString() {
        return "AppSetIdInfoSignal(appSetIdInfo=" + this.a + ")";
    }
}
