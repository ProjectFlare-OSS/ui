package ads_mobile_sdk;

import defpackage.as4;
import defpackage.d25;
import defpackage.pk4;
import defpackage.pl3;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g4 implements d25 {
    public final defpackage.rr a;
    public final long b;
    public final defpackage.b63 c;
    public final defpackage.c63 d;
    public final defpackage.z53 e;
    public final boolean f;
    public final rh2 g;
    public final int h;
    public final boolean i;
    public final boolean j;
    public final cm0 k;
    public final long l;
    public final boolean m;

    public g4(defpackage.rr rrVar, long j, defpackage.b63 b63Var, defpackage.c63 c63Var, defpackage.z53 z53Var, boolean z, rh2 rh2Var, int i, boolean z2, boolean z3, cm0 cm0Var, long j2, boolean z4) {
        rrVar.getClass();
        b63Var.getClass();
        c63Var.getClass();
        z53Var.getClass();
        rh2Var.getClass();
        cm0Var.getClass();
        this.a = rrVar;
        this.b = j;
        this.c = b63Var;
        this.d = c63Var;
        this.e = z53Var;
        this.f = z;
        this.g = rh2Var;
        this.h = i;
        this.i = z2;
        this.j = z3;
        this.k = cm0Var;
        this.l = j2;
        this.m = z4;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        pl3Var.r = this.b;
        pl3Var.o = this.a.e();
        defpackage.rr rrVar = this.a;
        pl3Var.G = rrVar.c;
        if (!rrVar.d.isEmpty() || !this.a.b.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.a.d);
            if (!this.a.b.isEmpty()) {
                linkedHashMap.put("excl_cat", defpackage.l50.T(this.a.b, ",", null, null, 0, null, 62));
            }
            pl3Var.I = linkedHashMap;
        }
        defpackage.rr rrVar2 = this.a;
        pl3Var.k1 = rrVar2.e;
        if (!rrVar2.f.isEmpty()) {
            pl3Var.s = new ArrayList<>(this.a.f);
        }
        if (!this.a.g.isEmpty()) {
            pl3Var.H = defpackage.l50.h0(this.a.g);
        }
        pl3Var.F = this.a.i;
        pl3Var.J = null;
        pl3Var.B = this.c.a == 1 ? 1 : 0;
        pl3Var.K = this.d.a == 1 ? 1 : 0;
        if (this.e.a.length() > 0) {
            pl3Var.L = this.e.a;
        }
        pl3Var.D = this.f;
        pl3Var.J1 = Integer.valueOf(this.h);
        rh2 rh2Var = this.g;
        if (rh2Var == rh2.j) {
            pl3Var.p = Boolean.TRUE;
        }
        if (rh2Var == rh2.k) {
            pl3Var.q = Boolean.TRUE;
        }
        pl3Var.E = this.i;
        if (this.j) {
            pl3Var.M1 = Boolean.TRUE;
        }
        cm0 cm0Var = this.k;
        cm0Var.getClass();
        if (((Boolean) cm0Var.a("gads:enable_time_since_sdk_init:enabled", Boolean.FALSE, vl.b)).booleanValue()) {
            pl3Var.a(Long.valueOf(this.l));
        }
        if (this.m) {
            pl3Var.b();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g4)) {
            return false;
        }
        g4 g4Var = (g4) obj;
        return defpackage.um1.d(this.a, g4Var.a) && this.b == g4Var.b && this.c == g4Var.c && this.d == g4Var.d && this.e == g4Var.e && this.f == g4Var.f && this.g == g4Var.g && this.h == g4Var.h && this.i == g4Var.i && this.j == g4Var.j && defpackage.um1.d(this.k, g4Var.k) && this.l == g4Var.l && this.m == g4Var.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + pk4.h(this.a.hashCode() * 31, this.b, 31)) * 31)) * 31)) * 31;
        boolean z = this.f;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iB = as4.b(this.h, (this.g.hashCode() + ((iHashCode + r0) * 31)) * 31);
        boolean z2 = this.i;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i = (iB + r2) * 31;
        boolean z3 = this.j;
        ?? r22 = z3;
        if (z3) {
            r22 = 1;
        }
        int iH = pk4.h((this.k.hashCode() + ((i + r22) * 31)) * 31, this.l, 31);
        boolean z4 = this.m;
        return iH + (z4 ? 1 : z4);
    }

    public final String toString() {
        return "AdRequestSignal(adRequest=" + this.a + ", timestamp=" + this.b + ", tfcd=" + this.c + ", tfuac=" + this.d + ", maxAdContentRating=" + this.e + ", isTestRequest=" + this.f + ", requestType=" + this.g + ", publisherPrivacyPersonalizationState=" + this.h + ", manualImpressionsRequested=" + this.i + ", isPrefetchRequest=" + this.j + ", flags=" + this.k + ", timeSinceSdkInitMs=" + this.l + ", isS2SRecursiveRequest=" + this.m + ")";
    }
}
