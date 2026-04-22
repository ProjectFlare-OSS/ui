package ads_mobile_sdk;

import defpackage.as4;
import defpackage.pk4;
import defpackage.y25;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qs {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final defpackage.fq1 e;
    public final defpackage.fq1 f;
    public final an g;
    public final String h;
    public final defpackage.fq1 i;
    public final boolean j;
    public final long k;
    public final int l;
    public final List m;
    public final long n;
    public final long o;
    public final int p;
    public final defpackage.fq1 q;
    public final String r;

    public qs(String str, String str2, String str3, String str4, defpackage.fq1 fq1Var, defpackage.fq1 fq1Var2, an anVar, String str5, defpackage.fq1 fq1Var3, boolean z, long j, int i, ArrayList arrayList, long j2, long j3, int i2, defpackage.fq1 fq1Var4, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        fq1Var.getClass();
        fq1Var2.getClass();
        str5.getClass();
        fq1Var3.getClass();
        arrayList.getClass();
        fq1Var4.getClass();
        str6.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = fq1Var;
        this.f = fq1Var2;
        this.g = anVar;
        this.h = str5;
        this.i = fq1Var3;
        this.j = z;
        this.k = j;
        this.l = i;
        this.m = arrayList;
        this.n = j2;
        this.o = j3;
        this.p = i2;
        this.q = fq1Var4;
        this.r = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qs)) {
            return false;
        }
        qs qsVar = (qs) obj;
        return defpackage.um1.d(this.a, qsVar.a) && defpackage.um1.d(this.b, qsVar.b) && defpackage.um1.d(this.c, qsVar.c) && defpackage.um1.d(this.d, qsVar.d) && defpackage.um1.d(this.e, qsVar.e) && defpackage.um1.d(this.f, qsVar.f) && defpackage.um1.d(this.g, qsVar.g) && defpackage.um1.d(this.h, qsVar.h) && defpackage.um1.d(this.i, qsVar.i) && this.j == qsVar.j && this.k == qsVar.k && this.l == qsVar.l && defpackage.um1.d(this.m, qsVar.m) && defpackage.es0.d(this.n, qsVar.n) && defpackage.es0.d(this.o, qsVar.o) && this.p == qsVar.p && defpackage.um1.d(this.q, qsVar.q) && defpackage.um1.d(this.r, qsVar.r);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    public final int hashCode() {
        int iHashCode = (this.f.a.hashCode() + ((this.e.a.hashCode() + defpackage.rd.c(this.d, defpackage.rd.c(this.c, defpackage.rd.c(this.b, this.a.hashCode() * 31)))) * 31)) * 31;
        an anVar = this.g;
        int iHashCode2 = (this.i.a.hashCode() + defpackage.rd.c(this.h, (iHashCode + (anVar == null ? 0 : anVar.hashCode())) * 31)) * 31;
        boolean z = this.j;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iC = y25.c(as4.b(this.l, pk4.h((iHashCode2 + r0) * 31, this.k, 31)), this.m);
        long j = this.n;
        int i = defpackage.es0.d;
        return this.r.hashCode() + ((this.q.a.hashCode() + as4.b(this.p, pk4.h(pk4.h(iC, j, 31), this.o, 31))) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        defpackage.fq1 fq1Var = this.e;
        defpackage.fq1 fq1Var2 = this.f;
        an anVar = this.g;
        String str5 = this.h;
        defpackage.fq1 fq1Var3 = this.i;
        boolean z = this.j;
        long j = this.k;
        int i = this.l;
        List list = this.m;
        String strK = defpackage.es0.k(this.n);
        String strK2 = defpackage.es0.k(this.o);
        int i2 = this.p;
        defpackage.fq1 fq1Var4 = this.q;
        String str6 = this.r;
        StringBuilder sbT = pk4.t("CommonConfiguration(adapterResponseReplacementKey=", str, ", adRequestPostBody=", str2, ", adRequestUrl=");
        pk4.u(sbT, str3, ", adResponseBody=", str4, ", adResponseHeaders=");
        sbT.append(fq1Var);
        sbT.append(", biddingData=");
        sbT.append(fq1Var2);
        sbT.append(", bowResponseError=");
        sbT.append(anVar);
        sbT.append(", gwsQueryId=");
        sbT.append(str5);
        sbT.append(", inspectorExtras=");
        sbT.append(fq1Var3);
        sbT.append(", isIdless=");
        sbT.append(z);
        sbT.append(", latency=");
        sbT.append(j);
        sbT.append(", maxParallelRenderers=");
        sbT.append(i);
        sbT.append(", noFillUrls=");
        sbT.append(list);
        sbT.append(", refreshInterval=");
        sbT.append(strK);
        sbT.append(", proactiveRefreshLoadDelayInterval=");
        sbT.append(strK2);
        sbT.append(", responseCode=");
        sbT.append(i2);
        sbT.append(", responseInfoExtras=");
        sbT.append(fq1Var4);
        sbT.append(", scionQueryEventId=");
        sbT.append(str6);
        sbT.append(")");
        return sbT.toString();
    }
}
