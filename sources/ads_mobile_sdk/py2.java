package ads_mobile_sdk;

import defpackage.as4;
import defpackage.d25;
import defpackage.pl3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class py2 implements d25 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;

    public py2(String str, int i, int i2, int i3, boolean z, int i4) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
        this.f = i4;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        pl3Var.c1 = this.a;
        pl3Var.d1 = Integer.valueOf(this.b);
        pl3Var.e1 = Integer.valueOf(this.c);
        pl3Var.f1 = Integer.valueOf(this.d);
        defpackage.jo0 jo0Var = pl3Var.f0;
        jo0Var.e.b = Boolean.valueOf(this.e);
        jo0Var.e.a = Integer.valueOf(this.f);
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof py2)) {
            return false;
        }
        py2 py2Var = (py2) obj;
        return defpackage.um1.d(this.a, py2Var.a) && this.b == py2Var.b && this.c == py2Var.c && this.d == py2Var.d && this.e == py2Var.e && this.f == py2Var.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final int hashCode() {
        int iB = as4.b(this.d, as4.b(this.c, as4.b(this.b, this.a.hashCode() * 31)));
        boolean z = this.e;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return Integer.hashCode(this.f) + ((iB + r1) * 31);
    }

    public final String toString() {
        return "TelephonySignal(carrierCode=" + this.a + ", networkTypeCoarse=" + this.b + ", networkTypeFine=" + this.c + ", phoneType=" + this.d + ", isActiveNetworkMetered=" + this.e + ", activeNetworkState=" + this.f + ")";
    }

    public final int a() {
        return this.c;
    }
}
