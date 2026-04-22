package ads_mobile_sdk;

import defpackage.as4;
import defpackage.d25;
import defpackage.pk4;
import defpackage.pl3;
import defpackage.y25;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vw2 implements d25 {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final List h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final long m;
    public final boolean n;
    public final String o;
    public final boolean p;
    public final int q;
    public final boolean r;
    public final boolean s;

    public vw2(boolean z, boolean z2, String str, String str2, boolean z3, boolean z4, String str3, List list, String str4, String str5, String str6, String str7, long j, boolean z5, String str8, boolean z6, int i, boolean z7, boolean z8) {
        str.getClass();
        str3.getClass();
        list.getClass();
        str6.getClass();
        str7.getClass();
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = str2;
        this.e = z3;
        this.f = z4;
        this.g = str3;
        this.h = list;
        this.i = str4;
        this.j = str5;
        this.k = str6;
        this.l = str7;
        this.m = j;
        this.n = z5;
        this.o = str8;
        this.p = z6;
        this.q = i;
        this.r = z7;
        this.s = z8;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        pl3Var.P0 = Boolean.valueOf(this.a);
        pl3Var.Q0 = Boolean.valueOf(this.b);
        pl3Var.R0 = this.c;
        pl3Var.S0 = this.d;
        pl3Var.T0 = Boolean.valueOf(this.e);
        pl3Var.U0 = this.f;
        pl3Var.V0 = this.g;
        pl3Var.W0.addAll(this.h);
        pl3Var.X0 = this.i;
        pl3Var.Y0 = this.j;
        pl3Var.Z0 = this.k;
        defpackage.jo0 jo0Var = pl3Var.f0;
        jo0Var.g = this.l;
        jo0Var.h = Long.valueOf(this.m);
        pl3Var.f0.b.a = Boolean.valueOf(this.n);
        pl3Var.f0.f.a = this.o;
        if (this.p) {
            pl3Var.a1 = Boolean.TRUE;
        }
        pl3Var.b1 = Integer.valueOf(this.q);
        pl3Var.h1 = Boolean.valueOf(this.r);
        pl3Var.K1 = Integer.valueOf(this.s ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw2)) {
            return false;
        }
        vw2 vw2Var = (vw2) obj;
        return this.a == vw2Var.a && this.b == vw2Var.b && defpackage.um1.d(this.c, vw2Var.c) && defpackage.um1.d(this.d, vw2Var.d) && this.e == vw2Var.e && this.f == vw2Var.f && defpackage.um1.d(this.g, vw2Var.g) && defpackage.um1.d(this.h, vw2Var.h) && defpackage.um1.d(this.i, vw2Var.i) && defpackage.um1.d(this.j, vw2Var.j) && defpackage.um1.d(this.k, vw2Var.k) && defpackage.um1.d(this.l, vw2Var.l) && this.m == vw2Var.m && this.n == vw2Var.n && defpackage.um1.d(this.o, vw2Var.o) && this.p == vw2Var.p && this.q == vw2Var.q && this.r == vw2Var.r && this.s == vw2Var.s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v21, types: [int] */
    /* JADX WARN: Type inference failed for: r3v24, types: [int] */
    /* JADX WARN: Type inference failed for: r3v27, types: [int] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.b;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int iC = defpackage.rd.c(this.c, (i + r3) * 31);
        String str = this.d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        boolean z3 = this.e;
        ?? r32 = z3;
        if (z3) {
            r32 = 1;
        }
        int i2 = (iHashCode + r32) * 31;
        boolean z4 = this.f;
        ?? r33 = z4;
        if (z4) {
            r33 = 1;
        }
        int iC2 = y25.c(defpackage.rd.c(this.g, (i2 + r33) * 31), this.h);
        String str2 = this.i;
        int iHashCode2 = (iC2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iH = pk4.h(defpackage.rd.c(this.l, defpackage.rd.c(this.k, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)), this.m, 31);
        boolean z5 = this.n;
        ?? r34 = z5;
        if (z5) {
            r34 = 1;
        }
        int i3 = (iH + r34) * 31;
        String str4 = this.o;
        int iHashCode3 = (i3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        boolean z6 = this.p;
        ?? r35 = z6;
        if (z6) {
            r35 = 1;
        }
        int iB = as4.b(this.q, (iHashCode3 + r35) * 31);
        boolean z7 = this.r;
        ?? r36 = z7;
        if (z7) {
            r36 = 1;
        }
        int i4 = (iB + r36) * 31;
        boolean z8 = this.s;
        return i4 + (z8 ? 1 : z8);
    }

    public final String toString() {
        boolean z = this.a;
        boolean z2 = this.b;
        String str = this.c;
        String str2 = this.d;
        boolean z3 = this.e;
        boolean z4 = this.f;
        String str3 = this.g;
        List list = this.h;
        String str4 = this.i;
        String str5 = this.j;
        String str6 = this.k;
        String str7 = this.l;
        long j = this.m;
        boolean z5 = this.n;
        String str8 = this.o;
        boolean z6 = this.p;
        int i = this.q;
        boolean z7 = this.r;
        boolean z8 = this.s;
        StringBuilder sb = new StringBuilder("StaticDeviceSignal(canOpenGeo=");
        sb.append(z);
        sb.append(", canOpenHttp=");
        sb.append(z2);
        sb.append(", countryCode=");
        pk4.u(sb, str, ", deviceCountryCode=", str2, ", isEmulator=");
        sb.append(z3);
        sb.append(", isLatchskyDevice=");
        sb.append(z4);
        sb.append(", languageCode=");
        sb.append(str3);
        sb.append(", languageCodeList=");
        sb.append(list);
        sb.append(", deviceLanguageCode=");
        pk4.u(sb, str4, ", marketVersion=", str5, ", submodel=");
        pk4.u(sb, str6, ", buildName=", str7, ", remainingDataPartitionSpaceKilobytes=");
        sb.append(j);
        sb.append(", isDefaultBrowserCustomTabsCapable=");
        sb.append(z5);
        sb.append(", playStoreVersion=");
        sb.append(str8);
        sb.append(", isBattlestarDevice=");
        sb.append(z6);
        sb.append(", buildApiLevel=");
        sb.append(i);
        sb.append(", isTransparentBackgroundSupported=");
        sb.append(z7);
        sb.append(", isHsdpSupported=");
        sb.append(z8);
        sb.append(")");
        return sb.toString();
    }
}
