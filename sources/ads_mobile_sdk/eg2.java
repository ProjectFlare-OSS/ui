package ads_mobile_sdk;

import defpackage.as4;
import defpackage.pk4;
import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eg2 {
    public String a;
    public int b;
    public String c;
    public String d;
    public String e;
    public Boolean f;
    public boolean g;

    public eg2(String str, int i, String str2, String str3, String str4, Boolean bool, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = bool;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eg2)) {
            return false;
        }
        eg2 eg2Var = (eg2) obj;
        return defpackage.um1.d(this.a, eg2Var.a) && this.b == eg2Var.b && defpackage.um1.d(this.c, eg2Var.c) && defpackage.um1.d(this.d, eg2Var.d) && defpackage.um1.d(this.e, eg2Var.e) && defpackage.um1.d(this.f, eg2Var.f) && this.g == eg2Var.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iC = defpackage.rd.c(this.e, defpackage.rd.c(this.d, defpackage.rd.c(this.c, as4.b(this.b, this.a.hashCode() * 31))));
        Boolean bool = this.f;
        int iHashCode = (iC + (bool == null ? 0 : bool.hashCode())) * 31;
        boolean z = this.g;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    public final String toString() {
        String str = this.a;
        int i = this.b;
        String str2 = this.c;
        String str3 = this.d;
        String str4 = this.e;
        Boolean bool = this.f;
        boolean z = this.g;
        StringBuilder sb = new StringBuilder("RenderTraceMeta(renderId=");
        sb.append(str);
        sb.append(", adConfigIndex=");
        sb.append(i);
        sb.append(", renderer=");
        pk4.u(sb, str2, ", adapterName=", str3, ", adapterVersion=");
        sb.append(str4);
        sb.append(", winningAd=");
        sb.append(bool);
        sb.append(", isOfflineAd=");
        return s82.u(sb, z, ")");
    }

    public /* synthetic */ eg2() {
        this("", 0, "", "", "", null, false);
    }
}
