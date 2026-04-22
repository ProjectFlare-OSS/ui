package ads_mobile_sdk;

import defpackage.a44;
import defpackage.d25;
import defpackage.n95;
import defpackage.pk4;
import defpackage.pl3;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tp implements d25 {
    public final String a;
    public final String b;
    public final defpackage.fq1 c;
    public final long d;

    public tp(String str, String str2, defpackage.fq1 fq1Var, long j) {
        this.a = str;
        this.b = str2;
        this.c = fq1Var;
        this.d = j;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        defpackage.pp1 pp1Var;
        pl3Var.getClass();
        String str = this.a;
        pl3Var.h0 = str;
        pl3Var.j0 = this.b;
        pl3Var.k0 = this.c;
        pl3Var.g0 = this.d;
        if (str != null) {
            try {
                defpackage.fq1 fq1Var = (defpackage.fq1) new com.google.gson.a().d(this.a, new a44(defpackage.fq1.class));
                pp1Var = new defpackage.pp1();
                pp1Var.t(fq1Var);
            } catch (Exception e) {
                List list = n95.a(e, e).s;
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getName();
                }
                list.add(message);
                pp1Var = null;
            }
            pl3Var.i0 = pp1Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tp)) {
            return false;
        }
        tp tpVar = (tp) obj;
        return defpackage.um1.d(this.a, tpVar.a) && defpackage.um1.d(this.b, tpVar.b) && defpackage.um1.d(this.c, tpVar.c) && this.d == tpVar.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        defpackage.fq1 fq1Var = this.c;
        return Long.hashCode(this.d) + ((iHashCode2 + (fq1Var != null ? fq1Var.a.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        defpackage.fq1 fq1Var = this.c;
        long j = this.d;
        StringBuilder sbT = pk4.t("CldSignal(adUnitRequestSignals=", str, ", commonCldSignals=", str2, ", commonCldObject=");
        sbT.append(fq1Var);
        sbT.append(", timeSinceCldUpdateInMs=");
        sbT.append(j);
        sbT.append(")");
        return sbT.toString();
    }
}
