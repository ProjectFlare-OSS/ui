package ads_mobile_sdk;

import android.os.Bundle;
import defpackage.a44;
import defpackage.e73;
import defpackage.eq1;
import defpackage.g72;
import defpackage.js4;
import defpackage.kz4;
import defpackage.mr4;
import defpackage.n6;
import defpackage.n95;
import defpackage.yc2;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d01 implements js4, kz4 {
    public final t11 a;
    public final rh2 b;
    public final Optional c;
    public final String d;
    public final boolean e;
    public final mr4 f;
    public final com.google.gson.a g;
    public String h;
    public final yc2 i;
    public vz0 j;
    public boolean k;
    public boolean l;
    public defpackage.fq1 m;
    public String n;
    public String o;
    public String p;
    public defpackage.fq1 q;
    public defpackage.fq1 r;
    public ip0 s;
    public e73 t;
    public long u;
    public volatile boolean v;

    public d01(t11 t11Var, rh2 rh2Var, Optional optional, String str, boolean z, mr4 mr4Var, com.google.gson.a aVar) {
        t11Var.getClass();
        rh2Var.getClass();
        optional.getClass();
        str.getClass();
        mr4Var.getClass();
        aVar.getClass();
        this.a = t11Var;
        this.b = rh2Var;
        this.c = optional;
        this.d = str;
        this.e = z;
        this.f = mr4Var;
        this.g = aVar;
        this.i = defpackage.ll0.a();
        this.j = vz0.AD_REQUESTED;
        this.m = new defpackage.fq1();
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = new defpackage.fq1();
        this.r = new defpackage.fq1();
        int i = defpackage.es0.d;
        this.u = 0L;
    }

    public final defpackage.fq1 a(e73 e73Var) {
        defpackage.xp1 xp1Var;
        defpackage.xp1 fq1Var;
        defpackage.fq1 fq1Var2 = new defpackage.fq1();
        fq1Var2.w("winningAdapterClassName", e73Var.a);
        long j = this.u;
        int i = defpackage.es0.d;
        fq1Var2.u(Long.valueOf(defpackage.es0.j(j, defpackage.gs0.SECONDS)), "responseSecsSinceEpoch");
        fq1Var2.w("responseId", e73Var.b);
        fq1Var2.w("adRequestUrl", this.n);
        fq1Var2.w("postBody", this.p);
        fq1Var2.w("adResponseBody", this.o);
        fq1Var2.v("hasExceededMemoryLimit", Boolean.valueOf(this.k));
        fq1Var2.t("adResponseHeaders", this.r);
        fq1Var2.t("transactionExtras", this.q);
        fq1Var2.t("biddingData", this.m);
        defpackage.pp1 pp1Var = new defpackage.pp1();
        List list = e73Var.e;
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            xp1Var = eq1.a;
            if (!zHasNext) {
                break;
            }
            n6 n6Var = (n6) it.next();
            defpackage.fq1 fq1Var3 = new defpackage.fq1();
            fq1Var3.w("adapterClassName", n6Var.a);
            fq1Var3.u(Long.valueOf(n6Var.b), "latencyMillis");
            Bundle bundle = n6Var.d;
            try {
                com.google.gson.a aVar = this.g;
                fq1Var = (defpackage.fq1) aVar.d(aVar.i(bundle), new a44(defpackage.fq1.class));
            } catch (Exception e) {
                List list2 = n95.a(e, e).s;
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getName();
                }
                list2.add(message);
                fq1Var = null;
            }
            if (fq1Var == null) {
                fq1Var = new defpackage.fq1();
            }
            fq1Var3.t("credentials", fq1Var);
            g72 g72Var = n6Var.c;
            if (g72Var != null) {
                defpackage.fq1 fq1Var4 = new defpackage.fq1();
                fq1Var4.w("errorDomain", g72Var.m);
                fq1Var4.u(Integer.valueOf(g72Var.k), "errorCode");
                fq1Var4.w("errorDescription", g72Var.l);
                fq1Var4.t("underlyingError", xp1Var);
                xp1Var = fq1Var4;
            }
            fq1Var3.t("error", xp1Var);
            pp1Var.t(fq1Var3);
        }
        fq1Var2.t("adNetworks", pp1Var);
        ip0 ip0Var = this.s;
        if (list.isEmpty() && ip0Var != null) {
            defpackage.pp1 pp1Var2 = new defpackage.pp1();
            defpackage.fq1 fq1Var5 = new defpackage.fq1();
            fq1Var5.w("errorDomain", "com.google.android.libraries.ads.mobile.sdk");
            fq1Var5.w("errorCode", ip0Var.a().a().name());
            fq1Var5.w("errorDescription", defpackage.nl1.e(ip0Var));
            fq1Var5.t("underlyingError", xp1Var);
            pp1Var2.t(fq1Var5);
            fq1Var2.t("errors", pp1Var2);
        }
        return fq1Var2;
    }

    @Override // defpackage.js4
    public final Object b(defpackage.ee0 ee0Var) {
        return a(this, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ads_mobile_sdk.b01
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.b01 r0 = (ads_mobile_sdk.b01) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.b01 r0 = new ads_mobile_sdk.b01
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.d01 r0 = r0.a
            defpackage.wx4.L(r5)
            r5 = r4
            r4 = r0
            goto L46
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L32:
            defpackage.wx4.L(r5)
            yc2 r5 = r4.i
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            ads_mobile_sdk.vz0 r4 = r4.j     // Catch: java.lang.Throwable -> L56
            ads_mobile_sdk.vz0 r0 = ads_mobile_sdk.vz0.AD_REQUESTED     // Catch: java.lang.Throwable -> L56
            if (r4 == r0) goto L4d
            goto L4e
        L4d:
            r2 = 0
        L4e:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L56
            r5.c(r3)
            return r4
        L56:
            r4 = move-exception
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.d01.c(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.c01
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.c01 r0 = (ads_mobile_sdk.c01) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.c01 r0 = new ads_mobile_sdk.c01
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r5 = r0.b
            ads_mobile_sdk.d01 r0 = r0.a
            defpackage.wx4.L(r6)
            r6 = r5
            r5 = r0
            goto L46
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r3
        L32:
            defpackage.wx4.L(r6)
            yc2 r6 = r5.i
            r0.a = r5
            r0.b = r6
            r0.e = r2
            java.lang.Object r0 = r6.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            fq1 r0 = new fq1     // Catch: java.lang.Throwable -> L83
            r0.<init>()     // Catch: java.lang.Throwable -> L83
            java.lang.String r1 = "state"
            ads_mobile_sdk.vz0 r2 = r5.j     // Catch: java.lang.Throwable -> L83
            java.lang.String r2 = r2.name()     // Catch: java.lang.Throwable -> L83
            r0.w(r1, r2)     // Catch: java.lang.Throwable -> L83
            java.lang.String r1 = "format"
            ads_mobile_sdk.rh2 r2 = r5.b     // Catch: java.lang.Throwable -> L83
            java.lang.String r2 = r2.a     // Catch: java.lang.Throwable -> L83
            java.util.Locale r4 = java.util.Locale.ROOT     // Catch: java.lang.Throwable -> L83
            java.lang.String r2 = r2.toUpperCase(r4)     // Catch: java.lang.Throwable -> L83
            r2.getClass()     // Catch: java.lang.Throwable -> L83
            r0.w(r1, r2)     // Catch: java.lang.Throwable -> L83
            java.lang.String r1 = "isOutOfContext"
            boolean r2 = r5.e     // Catch: java.lang.Throwable -> L83
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L83
            r0.v(r1, r2)     // Catch: java.lang.Throwable -> L83
            boolean r1 = r5.e     // Catch: java.lang.Throwable -> L83
            if (r1 == 0) goto L85
            java.lang.String r1 = "shown"
            boolean r2 = r5.l     // Catch: java.lang.Throwable -> L83
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L83
            r0.v(r1, r2)     // Catch: java.lang.Throwable -> L83
            goto L85
        L83:
            r5 = move-exception
            goto L96
        L85:
            e73 r1 = r5.t     // Catch: java.lang.Throwable -> L83
            if (r1 == 0) goto L92
            java.lang.String r2 = "responseInfo"
            fq1 r5 = r5.a(r1)     // Catch: java.lang.Throwable -> L83
            r0.t(r2, r5)     // Catch: java.lang.Throwable -> L83
        L92:
            r6.c(r3)
            return r0
        L96:
            r6.c(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.d01.d(ee0):java.lang.Object");
    }

    @Override // defpackage.kz4
    public final Object a(ip0 ip0Var, e73 e73Var, defpackage.ee0 ee0Var) {
        return a(this, ip0Var, e73Var, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.d01 r7, ads_mobile_sdk.ip0 r8, defpackage.e73 r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof ads_mobile_sdk.xz0
            if (r0 == 0) goto L13
            r0 = r10
            ads_mobile_sdk.xz0 r0 = (ads_mobile_sdk.xz0) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ads_mobile_sdk.xz0 r0 = new ads_mobile_sdk.xz0
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.e
            lf0 r1 = defpackage.lf0.a
            int r2 = r0.g
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L48
            if (r2 == r5) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2e
            defpackage.wx4.L(r10)
            return r10
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r6
        L34:
            ads_mobile_sdk.d01 r7 = r0.a
            defpackage.wx4.L(r10)
            goto L9a
        L3a:
            yc2 r7 = r0.d
            e73 r9 = r0.c
            ads_mobile_sdk.ip0 r8 = r0.b
            ads_mobile_sdk.d01 r2 = r0.a
            defpackage.wx4.L(r10)
            r10 = r7
            r7 = r2
            goto L65
        L48:
            defpackage.wx4.L(r10)
            boolean r10 = r7.v
            if (r10 != 0) goto L52
            y44 r7 = defpackage.y44.a
            return r7
        L52:
            yc2 r10 = r7.i
            r0.a = r7
            r0.b = r8
            r0.c = r9
            r0.d = r10
            r0.g = r5
            java.lang.Object r2 = r10.b(r0)
            if (r2 != r1) goto L65
            goto La6
        L65:
            ads_mobile_sdk.vz0 r2 = ads_mobile_sdk.vz0.AD_LOAD_FAILED     // Catch: java.lang.Throwable -> Lae
            r7.j = r2     // Catch: java.lang.Throwable -> Lae
            r7.s = r8     // Catch: java.lang.Throwable -> Lae
            r7.t = r9     // Catch: java.lang.Throwable -> Lae
            int r8 = defpackage.es0.d     // Catch: java.lang.Throwable -> Lae
            mr4 r8 = r7.f     // Catch: java.lang.Throwable -> Lae
            r8.getClass()     // Catch: java.lang.Throwable -> Lae
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lae
            gs0 r2 = defpackage.gs0.MILLISECONDS     // Catch: java.lang.Throwable -> Lae
            long r8 = defpackage.as4.H(r8, r2)     // Catch: java.lang.Throwable -> Lae
            r7.u = r8     // Catch: java.lang.Throwable -> Lae
            r10.c(r6)
            ads_mobile_sdk.t11 r8 = r7.a
            java.lang.String r9 = r7.h
            if (r9 == 0) goto La8
            r0.a = r7
            r0.b = r6
            r0.c = r6
            r0.d = r6
            r0.g = r4
            java.lang.Object r8 = r8.a(r9, r7, r0)
            if (r8 != r1) goto L9a
            goto La6
        L9a:
            ads_mobile_sdk.t11 r7 = r7.a
            r0.a = r6
            r0.g = r3
            java.lang.Object r7 = r7.m(r0)
            if (r7 != r1) goto La7
        La6:
            return r1
        La7:
            return r7
        La8:
            java.lang.String r7 = "adUnitId"
            defpackage.um1.w(r7)
            throw r6
        Lae:
            r7 = move-exception
            r10.c(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.d01.a(ads_mobile_sdk.d01, ads_mobile_sdk.ip0, e73, ee0):java.lang.Object");
    }

    @Override // defpackage.kz4
    public final Object a(co2 co2Var, h1 h1Var, e73 e73Var, defpackage.ee0 ee0Var) {
        return a(this, e73Var, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.d01 r9, defpackage.e73 r10, defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            boolean r0 = r11 instanceof ads_mobile_sdk.yz0
            if (r0 == 0) goto L13
            r0 = r11
            ads_mobile_sdk.yz0 r0 = (ads_mobile_sdk.yz0) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.yz0 r0 = new ads_mobile_sdk.yz0
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.d
            lf0 r1 = defpackage.lf0.a
            int r2 = r0.f
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L46
            if (r2 == r5) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2e
            defpackage.wx4.L(r11)
            return r11
        L2e:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r9)
            return r6
        L34:
            ads_mobile_sdk.d01 r9 = r0.a
            defpackage.wx4.L(r11)
            goto L92
        L3a:
            yc2 r9 = r0.c
            e73 r10 = r0.b
            ads_mobile_sdk.d01 r2 = r0.a
            defpackage.wx4.L(r11)
            r11 = r9
            r9 = r2
            goto L61
        L46:
            defpackage.wx4.L(r11)
            boolean r11 = r9.v
            if (r11 != 0) goto L50
            y44 r9 = defpackage.y44.a
            return r9
        L50:
            yc2 r11 = r9.i
            r0.a = r9
            r0.b = r10
            r0.c = r11
            r0.f = r5
            java.lang.Object r2 = r11.b(r0)
            if (r2 != r1) goto L61
            goto L9e
        L61:
            ads_mobile_sdk.vz0 r2 = ads_mobile_sdk.vz0.AD_LOADED     // Catch: java.lang.Throwable -> La6
            r9.j = r2     // Catch: java.lang.Throwable -> La6
            r9.t = r10     // Catch: java.lang.Throwable -> La6
            int r10 = defpackage.es0.d     // Catch: java.lang.Throwable -> La6
            mr4 r10 = r9.f     // Catch: java.lang.Throwable -> La6
            r10.getClass()     // Catch: java.lang.Throwable -> La6
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> La6
            gs0 r10 = defpackage.gs0.MILLISECONDS     // Catch: java.lang.Throwable -> La6
            long r7 = defpackage.as4.H(r7, r10)     // Catch: java.lang.Throwable -> La6
            r9.u = r7     // Catch: java.lang.Throwable -> La6
            r11.c(r6)
            ads_mobile_sdk.t11 r10 = r9.a
            java.lang.String r11 = r9.h
            if (r11 == 0) goto La0
            r0.a = r9
            r0.b = r6
            r0.c = r6
            r0.f = r4
            java.lang.Object r10 = r10.a(r11, r9, r0)
            if (r10 != r1) goto L92
            goto L9e
        L92:
            ads_mobile_sdk.t11 r9 = r9.a
            r0.a = r6
            r0.f = r3
            java.lang.Object r9 = r9.m(r0)
            if (r9 != r1) goto L9f
        L9e:
            return r1
        L9f:
            return r9
        La0:
            java.lang.String r9 = "adUnitId"
            defpackage.um1.w(r9)
            throw r6
        La6:
            r9 = move-exception
            r11.c(r6)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.d01.a(ads_mobile_sdk.d01, e73, ee0):java.lang.Object");
    }

    @Override // defpackage.js4
    public final Object a(co2 co2Var, defpackage.ee0 ee0Var) {
        return a(this, co2Var, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:30:0x00a0, B:32:0x00a8, B:33:0x00b5), top: B:40:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:30:0x00a0, B:32:0x00a8, B:33:0x00b5), top: B:40:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.d01 r10, ads_mobile_sdk.co2 r11, defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            y44 r0 = defpackage.y44.a
            boolean r1 = r12 instanceof ads_mobile_sdk.zz0
            if (r1 == 0) goto L15
            r1 = r12
            ads_mobile_sdk.zz0 r1 = (ads_mobile_sdk.zz0) r1
            int r2 = r1.f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f = r2
            goto L1a
        L15:
            ads_mobile_sdk.zz0 r1 = new ads_mobile_sdk.zz0
            r1.<init>(r10, r12)
        L1a:
            java.lang.Object r12 = r1.d
            lf0 r2 = defpackage.lf0.a
            int r3 = r1.f
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L49
            if (r3 == r5) goto L3d
            if (r3 != r4) goto L37
            yc2 r10 = r1.c
            ads_mobile_sdk.co2 r11 = r1.b
            ads_mobile_sdk.d01 r1 = r1.a
            defpackage.wx4.L(r12)     // Catch: java.lang.Throwable -> L34
            goto La0
        L34:
            r11 = move-exception
            goto Lbd
        L37:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r10)
            return r6
        L3d:
            yc2 r10 = r1.c
            ads_mobile_sdk.co2 r11 = r1.b
            ads_mobile_sdk.d01 r3 = r1.a
            defpackage.wx4.L(r12)
            r12 = r10
            r10 = r3
            goto L62
        L49:
            defpackage.wx4.L(r12)
            boolean r12 = r10.v
            if (r12 != 0) goto L51
            return r0
        L51:
            yc2 r12 = r10.i
            r1.a = r10
            r1.b = r11
            r1.c = r12
            r1.f = r5
            java.lang.Object r3 = r12.b(r1)
            if (r3 != r2) goto L62
            goto L9b
        L62:
            ads_mobile_sdk.yn2 r3 = r11.b     // Catch: java.lang.Throwable -> Lbb
            ads_mobile_sdk.qs r3 = r3.b     // Catch: java.lang.Throwable -> Lbb
            fq1 r7 = r3.f     // Catch: java.lang.Throwable -> Lbb
            r10.m = r7     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r7 = r3.c     // Catch: java.lang.Throwable -> Lbb
            r10.n = r7     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r7 = r3.b     // Catch: java.lang.Throwable -> Lbb
            r10.p = r7     // Catch: java.lang.Throwable -> Lbb
            fq1 r7 = r3.i     // Catch: java.lang.Throwable -> Lbb
            r10.q = r7     // Catch: java.lang.Throwable -> Lbb
            ads_mobile_sdk.t11 r7 = r10.a     // Catch: java.lang.Throwable -> Lbb
            fq1 r3 = r3.e     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Lbb
            int r3 = r3.length()     // Catch: java.lang.Throwable -> Lbb
            ads_mobile_sdk.yn2 r8 = r11.b     // Catch: java.lang.Throwable -> Lbb
            ads_mobile_sdk.qs r8 = r8.b     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r8 = r8.d     // Catch: java.lang.Throwable -> Lbb
            int r8 = r8.length()     // Catch: java.lang.Throwable -> Lbb
            int r3 = r3 + r8
            r1.a = r10     // Catch: java.lang.Throwable -> Lbb
            r1.b = r11     // Catch: java.lang.Throwable -> Lbb
            r1.c = r12     // Catch: java.lang.Throwable -> Lbb
            r1.f = r4     // Catch: java.lang.Throwable -> Lbb
            java.lang.Object r1 = r7.a(r3, r1)     // Catch: java.lang.Throwable -> Lbb
            if (r1 != r2) goto L9c
        L9b:
            return r2
        L9c:
            r9 = r1
            r1 = r10
            r10 = r12
            r12 = r9
        La0:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Throwable -> L34
            boolean r12 = r12.booleanValue()     // Catch: java.lang.Throwable -> L34
            if (r12 == 0) goto Lb5
            ads_mobile_sdk.yn2 r11 = r11.b     // Catch: java.lang.Throwable -> L34
            ads_mobile_sdk.qs r11 = r11.b     // Catch: java.lang.Throwable -> L34
            fq1 r12 = r11.e     // Catch: java.lang.Throwable -> L34
            r1.r = r12     // Catch: java.lang.Throwable -> L34
            java.lang.String r11 = r11.d     // Catch: java.lang.Throwable -> L34
            r1.o = r11     // Catch: java.lang.Throwable -> L34
            goto Lb7
        Lb5:
            r1.k = r5     // Catch: java.lang.Throwable -> L34
        Lb7:
            r10.c(r6)
            return r0
        Lbb:
            r11 = move-exception
            r10 = r12
        Lbd:
            r10.c(r6)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.d01.a(ads_mobile_sdk.d01, ads_mobile_sdk.co2, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.d01 r5, defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof ads_mobile_sdk.a01
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.a01 r0 = (ads_mobile_sdk.a01) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.a01 r0 = new ads_mobile_sdk.a01
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.c
            lf0 r1 = defpackage.lf0.a
            int r2 = r0.e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2c
            java.lang.String r5 = r0.b
            ads_mobile_sdk.d01 r0 = r0.a
            defpackage.wx4.L(r6)
            goto L57
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r3
        L32:
            defpackage.wx4.L(r6)
            java.util.Optional r6 = r5.c
            java.lang.Object r6 = defpackage.ow.w(r6)
            rr r6 = (defpackage.rr) r6
            if (r6 == 0) goto L43
            java.lang.String r3 = r6.e()
        L43:
            ads_mobile_sdk.t11 r6 = r5.a
            r0.a = r5
            r0.b = r3
            r0.e = r4
            r6.getClass()
            java.lang.Object r6 = ads_mobile_sdk.t11.a(r6, r0)
            if (r6 != r1) goto L55
            return r1
        L55:
            r0 = r5
            r5 = r3
        L57:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L65
            if (r5 == 0) goto L65
            r0.h = r5
            r0.v = r4
        L65:
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.d01.a(ads_mobile_sdk.d01, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ads_mobile_sdk.wz0
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.wz0 r0 = (ads_mobile_sdk.wz0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.wz0 r0 = new ads_mobile_sdk.wz0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.d01 r0 = r0.a
            defpackage.wx4.L(r5)
            r5 = r4
            r4 = r0
            goto L46
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L32:
            defpackage.wx4.L(r5)
            yc2 r5 = r4.i
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            r4.l = r2     // Catch: java.lang.Throwable -> L4e
            y44 r4 = defpackage.y44.a     // Catch: java.lang.Throwable -> L4e
            r5.c(r3)
            return r4
        L4e:
            r4 = move-exception
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.d01.a(ee0):java.lang.Object");
    }
}
