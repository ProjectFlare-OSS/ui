package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jl1 {

    @wg3("appInfo")
    public final fq1 a;

    @wg3("sdkVersion")
    public final String b;

    @wg3("gesture")
    public final String c;

    @wg3("isGamRegisteredTestDevice")
    public final boolean d;

    @wg3("isSimulator")
    public final boolean e;

    @wg3("adapters")
    public final pp1 f;

    @wg3("networkExtras")
    public final String g;

    @wg3("serverData")
    public final fq1 h;

    @wg3("cld")
    public final fq1 i;

    @wg3("uiStorage")
    public final fq1 j;

    @wg3("userDisk")
    public final fq1 k;

    @wg3("openAction")
    public final String l;

    @wg3("adSlots")
    public final fq1 m;

    @wg3("applicationVolume")
    public final float n;

    @wg3("applicationMuted")
    public final boolean o;

    @wg3("maxAdContentRating")
    public final String p;

    @wg3("publisherFirstPartyIdEnabled")
    public final int q;

    @wg3("privacy")
    public final fq1 r;

    @wg3("internalSdkVersion")
    public final String s;

    @wg3("decagonVersion")
    public final String t;

    @wg3("platform")
    public final String u;

    @wg3("osVersion")
    public final String v;

    public jl1(fq1 fq1Var, String str, String str2, boolean z, boolean z2, pp1 pp1Var, String str3, fq1 fq1Var2, fq1 fq1Var3, fq1 fq1Var4, fq1 fq1Var5, String str4, fq1 fq1Var6, float f, boolean z3, String str5, int i, fq1 fq1Var7) {
        fq1Var.getClass();
        str.getClass();
        str2.getClass();
        pp1Var.getClass();
        str3.getClass();
        fq1Var2.getClass();
        fq1Var5.getClass();
        str4.getClass();
        fq1Var6.getClass();
        fq1Var7.getClass();
        this.a = fq1Var;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = z2;
        this.f = pp1Var;
        this.g = str3;
        this.h = fq1Var2;
        this.i = fq1Var3;
        this.j = fq1Var4;
        this.k = fq1Var5;
        this.l = str4;
        this.m = fq1Var6;
        this.n = f;
        this.o = z3;
        this.p = str5;
        this.q = i;
        this.r = fq1Var7;
        this.s = str;
        this.t = str;
        this.u = "ANDROID";
        String str6 = Build.VERSION.RELEASE;
        str6.getClass();
        this.v = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jl1)) {
            return false;
        }
        jl1 jl1Var = (jl1) obj;
        return um1.d(this.a, jl1Var.a) && um1.d(this.b, jl1Var.b) && um1.d(this.c, jl1Var.c) && this.d == jl1Var.d && this.e == jl1Var.e && um1.d(this.f, jl1Var.f) && um1.d(this.g, jl1Var.g) && um1.d(this.h, jl1Var.h) && um1.d(this.i, jl1Var.i) && um1.d(this.j, jl1Var.j) && um1.d(this.k, jl1Var.k) && um1.d(this.l, jl1Var.l) && um1.d(this.m, jl1Var.m) && Float.compare(this.n, jl1Var.n) == 0 && this.o == jl1Var.o && um1.d(this.p, jl1Var.p) && this.q == jl1Var.q && um1.d(this.r, jl1Var.r);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int iC = rd.c(this.c, rd.c(this.b, this.a.a.hashCode() * 31));
        boolean z = this.d;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iC + r2) * 31;
        boolean z2 = this.e;
        ?? r22 = z2;
        if (z2) {
            r22 = 1;
        }
        int iJ = s82.j((this.m.a.hashCode() + rd.c(this.l, (this.k.a.hashCode() + ((this.j.a.hashCode() + ((this.i.a.hashCode() + ((this.h.a.hashCode() + rd.c(this.g, (this.f.a.hashCode() + ((i + r22) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, this.n, 31);
        boolean z3 = this.o;
        return this.r.a.hashCode() + as4.b(this.q, rd.c(this.p, (iJ + (z3 ? 1 : z3)) * 31));
    }

    public final String toString() {
        return "InspectorData(appInfo=" + this.a + ", sdkVersion=" + this.b + ", gesture=" + this.c + ", isGamRegisteredTestDevice=" + this.d + ", isSimulator=" + this.e + ", adapterData=" + this.f + ", networkExtras=" + this.g + ", serverData=" + this.h + ", cldData=" + this.i + ", uiStorage=" + this.j + ", userStorage=" + this.k + ", openAction=" + this.l + ", adSlotData=" + this.m + ", applicationVolume=" + this.n + ", applicationMuted=" + this.o + ", maxAdContentRating=" + this.p + ", publisherFirstPartyIdEnabled=" + this.q + ", privacy=" + this.r + ")";
    }
}
