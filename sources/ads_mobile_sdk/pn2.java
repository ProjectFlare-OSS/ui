package ads_mobile_sdk;

import defpackage.as4;
import defpackage.d25;
import defpackage.pk4;
import defpackage.pl3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pn2 implements d25 {
    public final String a;
    public final String b;
    public final int c;
    public final String d;
    public final boolean e;
    public final boolean f;

    public pn2(String str, String str2, int i, String str3, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
        this.e = z;
        this.f = z2;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        pl3Var.I0 = this.a;
        pl3Var.K0 = true;
        pl3Var.L0 = this.b;
        pl3Var.M0 = Integer.valueOf(this.c);
        pl3Var.N0 = this.d;
        pl3Var.O0.a = Boolean.valueOf(this.e);
        pl3Var.O0.b = this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pn2)) {
            return false;
        }
        pn2 pn2Var = (pn2) obj;
        return defpackage.um1.d(this.a, pn2Var.a) && defpackage.um1.d(this.b, pn2Var.b) && this.c == pn2Var.c && defpackage.um1.d(this.d, pn2Var.d) && this.e == pn2Var.e && this.f == pn2Var.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        int iC = defpackage.rd.c(this.d, as4.b(this.c, defpackage.rd.c(this.b, this.a.hashCode() * 31)));
        boolean z = this.e;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iC + r1) * 31;
        boolean z2 = this.f;
        return i + (z2 ? 1 : z2);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        int i = this.c;
        String str3 = this.d;
        boolean z = this.e;
        boolean z2 = this.f;
        StringBuilder sbT = pk4.t("SdkEnvironmentSignal(afmaVersion=", str, ", additionalCapabilities=", str2, ", targetApi=");
        sbT.append(i);
        sbT.append(", externalVersion=");
        sbT.append(str3);
        sbT.append(", isInstantApp=");
        sbT.append(z);
        sbT.append(", isPrivilegedProcess=");
        sbT.append(z2);
        sbT.append(")");
        return sbT.toString();
    }
}
