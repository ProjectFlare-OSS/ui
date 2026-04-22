package ads_mobile_sdk;

import defpackage.as4;
import defpackage.pk4;
import defpackage.y25;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h32 {
    public Integer A;
    public kq2 B;
    public w52 C;
    public final Boolean D;
    public final Integer E;
    public final Integer F;
    public y93 G;
    public n42 H;
    public t31 I;
    public q8 J;
    public int K;
    public int L;
    public int a;
    public final e33 b;
    public final iq0 c;
    public final List d;
    public final UUID e;
    public final int f;
    public final int g;
    public final long h;
    public final long i;
    public final long j;
    public final boolean k;
    public kq0 l;
    public boolean m;
    public Throwable n;
    public Throwable o;
    public long p;
    public long q;
    public long r;
    public final List s;
    public ps2 t;
    public jm2 u;
    public st0 v;
    public ci1 w;
    public mq0 x;
    public wc1 y;
    public String z;

    public h32(int i, e33 e33Var, iq0 iq0Var, List list, UUID uuid, int i2, int i3, long j, long j2, long j3, boolean z, kq0 kq0Var, boolean z2, Throwable th, Throwable th2, long j4, long j5, long j6, List list2, ps2 ps2Var, jm2 jm2Var, st0 st0Var, ci1 ci1Var, mq0 mq0Var, wc1 wc1Var, String str, Integer num, kq2 kq2Var, w52 w52Var, Boolean bool, Integer num2, Integer num3, y93 y93Var, n42 n42Var, t31 t31Var, q8 q8Var, int i4, int i5) {
        e33Var.getClass();
        iq0Var.getClass();
        list.getClass();
        uuid.getClass();
        list2.getClass();
        mq0Var.getClass();
        this.a = i;
        this.b = e33Var;
        this.c = iq0Var;
        this.d = list;
        this.e = uuid;
        this.f = i2;
        this.g = i3;
        this.h = j;
        this.i = j2;
        this.j = j3;
        this.k = z;
        this.l = kq0Var;
        this.m = z2;
        this.n = th;
        this.o = th2;
        this.p = j4;
        this.q = j5;
        this.r = j6;
        this.s = list2;
        this.t = ps2Var;
        this.u = jm2Var;
        this.v = st0Var;
        this.w = ci1Var;
        this.x = mq0Var;
        this.y = wc1Var;
        this.z = str;
        this.A = num;
        this.B = kq2Var;
        this.C = w52Var;
        this.D = bool;
        this.E = num2;
        this.F = num3;
        this.G = y93Var;
        this.H = n42Var;
        this.I = t31Var;
        this.J = q8Var;
        this.K = i4;
        this.L = i5;
    }

    public final long a() {
        return this.r;
    }

    public final long b() {
        return this.q;
    }

    public final long c() {
        return this.p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h32)) {
            return false;
        }
        h32 h32Var = (h32) obj;
        return this.a == h32Var.a && defpackage.um1.d(this.b, h32Var.b) && this.c == h32Var.c && defpackage.um1.d(this.d, h32Var.d) && defpackage.um1.d(this.e, h32Var.e) && this.f == h32Var.f && this.g == h32Var.g && this.h == h32Var.h && this.i == h32Var.i && this.j == h32Var.j && this.k == h32Var.k && this.l == h32Var.l && this.m == h32Var.m && defpackage.um1.d(this.n, h32Var.n) && defpackage.um1.d(this.o, h32Var.o) && defpackage.es0.d(this.p, h32Var.p) && defpackage.es0.d(this.q, h32Var.q) && defpackage.es0.d(this.r, h32Var.r) && defpackage.um1.d(this.s, h32Var.s) && defpackage.um1.d(this.t, h32Var.t) && defpackage.um1.d(this.u, h32Var.u) && defpackage.um1.d(this.v, h32Var.v) && defpackage.um1.d(this.w, h32Var.w) && this.x == h32Var.x && defpackage.um1.d(this.y, h32Var.y) && defpackage.um1.d(this.z, h32Var.z) && defpackage.um1.d(this.A, h32Var.A) && defpackage.um1.d(this.B, h32Var.B) && defpackage.um1.d(this.C, h32Var.C) && defpackage.um1.d(this.D, h32Var.D) && defpackage.um1.d(this.E, h32Var.E) && defpackage.um1.d(this.F, h32Var.F) && defpackage.um1.d(this.G, h32Var.G) && defpackage.um1.d(this.H, h32Var.H) && defpackage.um1.d(this.I, h32Var.I) && defpackage.um1.d(this.J, h32Var.J) && this.K == h32Var.K && this.L == h32Var.L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int iH = pk4.h(pk4.h(pk4.h(as4.b(this.g, as4.b(this.f, (this.e.hashCode() + y25.c((this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31)) * 31, this.d)) * 31)), this.h, 31), this.i, 31), this.j, 31);
        boolean z = this.k;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iH + r2) * 31;
        kq0 kq0Var = this.l;
        int iHashCode = (i + (kq0Var == null ? 0 : kq0Var.hashCode())) * 31;
        boolean z2 = this.m;
        int i2 = (iHashCode + (z2 ? 1 : z2)) * 31;
        Throwable th = this.n;
        int iHashCode2 = (i2 + (th == null ? 0 : th.hashCode())) * 31;
        Throwable th2 = this.o;
        int iHashCode3 = (iHashCode2 + (th2 == null ? 0 : th2.hashCode())) * 31;
        long j = this.p;
        int i3 = defpackage.es0.d;
        int iC = y25.c(pk4.h(pk4.h(pk4.h(iHashCode3, j, 31), this.q, 31), this.r, 31), this.s);
        ps2 ps2Var = this.t;
        int iHashCode4 = (iC + (ps2Var == null ? 0 : ps2Var.hashCode())) * 31;
        jm2 jm2Var = this.u;
        int iHashCode5 = (iHashCode4 + (jm2Var == null ? 0 : jm2Var.hashCode())) * 31;
        st0 st0Var = this.v;
        int iHashCode6 = (iHashCode5 + (st0Var == null ? 0 : st0Var.hashCode())) * 31;
        ci1 ci1Var = this.w;
        int iHashCode7 = (this.x.hashCode() + ((iHashCode6 + (ci1Var == null ? 0 : ci1Var.hashCode())) * 31)) * 31;
        wc1 wc1Var = this.y;
        int iHashCode8 = (iHashCode7 + (wc1Var == null ? 0 : wc1Var.hashCode())) * 31;
        String str = this.z;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.A;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        kq2 kq2Var = this.B;
        int iHashCode11 = (iHashCode10 + (kq2Var == null ? 0 : kq2Var.hashCode())) * 31;
        w52 w52Var = this.C;
        int iHashCode12 = (iHashCode11 + (w52Var == null ? 0 : w52Var.hashCode())) * 31;
        Boolean bool = this.D;
        int iHashCode13 = (iHashCode12 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.E;
        int iHashCode14 = (iHashCode13 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.F;
        int iHashCode15 = (iHashCode14 + (num3 == null ? 0 : num3.hashCode())) * 31;
        y93 y93Var = this.G;
        int iHashCode16 = (iHashCode15 + (y93Var == null ? 0 : y93Var.hashCode())) * 31;
        n42 n42Var = this.H;
        int iHashCode17 = (iHashCode16 + (n42Var == null ? 0 : n42Var.hashCode())) * 31;
        t31 t31Var = this.I;
        int iHashCode18 = (iHashCode17 + (t31Var == null ? 0 : t31Var.hashCode())) * 31;
        q8 q8Var = this.J;
        return Integer.hashCode(this.L) + as4.b(this.K, (iHashCode18 + (q8Var != null ? q8Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        int i = this.a;
        e33 e33Var = this.b;
        iq0 iq0Var = this.c;
        List list = this.d;
        UUID uuid = this.e;
        int i2 = this.f;
        int i3 = this.g;
        long j = this.h;
        long j2 = this.i;
        long j3 = this.j;
        boolean z = this.k;
        kq0 kq0Var = this.l;
        boolean z2 = this.m;
        Throwable th = this.n;
        Throwable th2 = this.o;
        String strK = defpackage.es0.k(this.p);
        String strK2 = defpackage.es0.k(this.q);
        String strK3 = defpackage.es0.k(this.r);
        List list2 = this.s;
        ps2 ps2Var = this.t;
        jm2 jm2Var = this.u;
        st0 st0Var = this.v;
        ci1 ci1Var = this.w;
        mq0 mq0Var = this.x;
        wc1 wc1Var = this.y;
        String str = this.z;
        Integer num = this.A;
        kq2 kq2Var = this.B;
        w52 w52Var = this.C;
        Boolean bool = this.D;
        Integer num2 = this.E;
        Integer num3 = this.F;
        y93 y93Var = this.G;
        n42 n42Var = this.H;
        t31 t31Var = this.I;
        q8 q8Var = this.J;
        int i4 = this.K;
        int i5 = this.L;
        StringBuilder sb = new StringBuilder("PerTraceMeta(id=");
        sb.append(i);
        sb.append(", traceMetaSet=");
        sb.append(e33Var);
        sb.append(", cuiName=");
        sb.append(iq0Var);
        sb.append(", tags=");
        sb.append(list);
        sb.append(", rootTraceId=");
        sb.append(uuid);
        sb.append(", parentTraceId=");
        sb.append(i2);
        sb.append(", traceDepth=");
        sb.append(i3);
        sb.append(", startTimeMillis=");
        sb.append(j);
        sb.append(", timeSinceSdkInitStartMillis=");
        sb.append(j2);
        sb.append(", timeSinceSdkInitCompleteMillis=");
        sb.append(j3);
        sb.append(", useAsyncAndroidTrace=");
        sb.append(z);
        sb.append(", gmsgName=");
        sb.append(kq0Var);
        sb.append(", isSuccess=");
        sb.append(z2);
        sb.append(", exception=");
        sb.append(th);
        sb.append(", causingException=");
        sb.append(th2);
        pk4.u(sb, ", latency=", strK, ", cpuTime=", strK2);
        sb.append(", childCpuTime=");
        sb.append(strK3);
        sb.append(", errorMessages=");
        sb.append(list2);
        sb.append(", signalMeta=");
        sb.append(ps2Var);
        sb.append(", scarCacheEvictionData=");
        sb.append(jm2Var);
        sb.append(", h5Data=");
        sb.append(st0Var);
        sb.append(", mraidData=");
        sb.append(ci1Var);
        sb.append(", processState=");
        sb.append(mq0Var);
        sb.append(", jsEngineData=");
        sb.append(wc1Var);
        sb.append(", cronetProvider=");
        sb.append(str);
        sb.append(", customTabsNavigationEvent=");
        sb.append(num);
        sb.append(", signalCacheData=");
        sb.append(kq2Var);
        sb.append(", preloadData=");
        sb.append(w52Var);
        sb.append(", hasNetworkConnectivity=");
        sb.append(bool);
        sb.append(", networkType=");
        sb.append(num2);
        sb.append(", networkTypeCoarse=");
        sb.append(num3);
        sb.append(", webViewData=");
        sb.append(y93Var);
        sb.append(", postClickLifecycleMonitoringData=");
        sb.append(n42Var);
        sb.append(", installReferrerDetails=");
        sb.append(t31Var);
        sb.append(", adapterInitializationData=");
        sb.append(q8Var);
        sb.append(", previousAppExitReason=");
        sb.append(i4);
        sb.append(", previousAppExitSignal=");
        sb.append(i5);
        sb.append(")");
        return sb.toString();
    }

    public final void a(long j) {
        this.r = j;
    }

    public final void b(long j) {
        this.q = j;
    }

    public /* synthetic */ h32(int i, e33 e33Var, iq0 iq0Var, List list, UUID uuid, int i2, int i3, long j, long j2, long j3, boolean z, kq0 kq0Var, boolean z2, Throwable th, Throwable th2, long j4, long j5, long j6, List list2, ps2 ps2Var, jm2 jm2Var, st0 st0Var, ci1 ci1Var, mq0 mq0Var, wc1 wc1Var, String str, Integer num, kq2 kq2Var, w52 w52Var, Boolean bool, Integer num2, Integer num3, y93 y93Var, n42 n42Var, t31 t31Var, q8 q8Var, int i4, int i5, int i6) {
        this(i, e33Var, iq0Var, list, uuid, i2, i3, j, j2, j3, z, kq0Var, z2, th, th2, j4, j5, j6, list2, ps2Var, jm2Var, st0Var, ci1Var, mq0Var, wc1Var, str, num, kq2Var, w52Var, bool, num2, num3, y93Var, n42Var, t31Var, q8Var, i4, i5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ h32(int i, e33 e33Var, iq0 iq0Var, List list, UUID uuid, int i2, int i3, long j, long j2, long j3, boolean z, Boolean bool, Integer num, Integer num2, int i4) {
        int i5 = defpackage.es0.d;
        defpackage.gs0 gs0Var = defpackage.gs0.SECONDS;
        this(i, e33Var, iq0Var, list, uuid, i2, i3, j, j2, j3, z, null, true, null, null, as4.G(0, gs0Var), as4.G(0, gs0Var), as4.G(0, gs0Var), new ArrayList(), null, null, null, null, mq0.PROCESS_STATE_UNKNOWN, null, null, null, null, null, (i4 & 536870912) != 0 ? null : bool, (i4 & 1073741824) != 0 ? null : num, (i4 & Integer.MIN_VALUE) != 0 ? null : num2, null, null, null, null, -1, -1, 0);
    }
}
