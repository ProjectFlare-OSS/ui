package ads_mobile_sdk;

import defpackage.as4;
import defpackage.pk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e91 {
    public String a;
    public String b;
    public int c;
    public nq0 d;
    public int e;

    public e91(String str, String str2, int i, nq0 nq0Var, int i2) {
        str.getClass();
        str2.getClass();
        nq0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = nq0Var;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e91)) {
            return false;
        }
        e91 e91Var = (e91) obj;
        return defpackage.um1.d(this.a, e91Var.a) && defpackage.um1.d(this.b, e91Var.b) && this.c == e91Var.c && this.d == e91Var.d && this.e == e91Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ((this.d.hashCode() + as4.b(this.c, defpackage.rd.c(this.b, this.a.hashCode() * 31))) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        int i = this.c;
        nq0 nq0Var = this.d;
        int i2 = this.e;
        StringBuilder sbT = pk4.t("InternalRequestTraceMeta(internalRequestId=", str, ", gwsQueryId=", str2, ", sequenceNumber=");
        sbT.append(i);
        sbT.append(", scarRequestType=");
        sbT.append(nq0Var);
        sbT.append(", mediationChainLength=");
        return pk4.n(sbT, i2, ")");
    }

    public /* synthetic */ e91() {
        this("", "", 0, nq0.SCAR_REQUEST_TYPE_UNSPECIFIED, 0);
    }
}
