package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n6 {
    public final String a;
    public final long b;
    public final g72 c;
    public final Bundle d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public n6(String str, long j, g72 g72Var, Bundle bundle, String str2, String str3, String str4, String str5) {
        str.getClass();
        bundle.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = j;
        this.c = g72Var;
        this.d = bundle;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n6)) {
            return false;
        }
        n6 n6Var = (n6) obj;
        return um1.d(this.a, n6Var.a) && this.b == n6Var.b && um1.d(this.c, n6Var.c) && um1.d(this.d, n6Var.d) && um1.d(this.e, n6Var.e) && um1.d(this.f, n6Var.f) && um1.d(this.g, n6Var.g) && um1.d(this.h, n6Var.h);
    }

    public final int hashCode() {
        int iH = pk4.h(this.a.hashCode() * 31, this.b, 31);
        g72 g72Var = this.c;
        return this.h.hashCode() + rd.c(this.g, rd.c(this.f, rd.c(this.e, (this.d.hashCode() + ((iH + (g72Var == null ? 0 : g72Var.hashCode())) * 31)) * 31)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdSourceResponseInfo(adapterClassName=");
        sb.append(this.a);
        sb.append(", latencyMillis=");
        sb.append(this.b);
        sb.append(", adError=");
        sb.append(this.c);
        sb.append(", credentials=");
        sb.append(this.d);
        pk4.u(sb, ", name=", this.e, ", id=", this.f);
        pk4.u(sb, ", instanceName=", this.g, ", instanceId=", this.h);
        sb.append(")");
        return sb.toString();
    }
}
