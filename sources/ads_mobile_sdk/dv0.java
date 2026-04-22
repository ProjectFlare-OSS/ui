package ads_mobile_sdk;

import android.content.Context;
import defpackage.as4;
import defpackage.fp4;
import defpackage.o14;
import defpackage.uy4;
import defpackage.vl4;
import defpackage.y44;
import defpackage.yc2;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dv0 implements vl4 {
    public final cm0 a;
    public final uy4 b;
    public final jt c;
    public rp d;
    public fp4 e;
    public final yc2 f;
    public volatile defpackage.sh2 g;
    public defpackage.sh2 h;

    public dv0(cm0 cm0Var, kt ktVar, uy4 uy4Var, Context context) {
        ktVar.getClass();
        uy4Var.getClass();
        context.getClass();
        this.a = cm0Var;
        this.b = uy4Var;
        this.c = ktVar.a();
        this.f = defpackage.ll0.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e4, code lost:
    
        if (r7 == r11) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x019b, code lost:
    
        if (r6.a(r1, r3, r2) == r11) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a6 A[Catch: Exception -> 0x01ab, TRY_LEAVE, TryCatch #0 {Exception -> 0x01ab, blocks: (B:69:0x01a2, B:71:0x01a6), top: B:86:0x01a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.s53 r20, defpackage.sh2 r21, defpackage.ee0 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dv0.a(s53, sh2, ee0):java.lang.Object");
    }

    public final defpackage.sh2 a() {
        defpackage.sh2 sh2Var = this.g;
        if (sh2Var != null) {
            return sh2Var;
        }
        defpackage.um1.w("okHttpClient");
        throw null;
    }

    @Override // defpackage.vl4
    public final Object a(i71 i71Var) {
        long jG;
        defpackage.rh2 rh2Var = new defpackage.rh2();
        rh2Var.a = new o14(this.c);
        cm0 cm0Var = this.a;
        if (cm0Var != null) {
            jG = ((defpackage.es0) cm0Var.a("gads:http_url_connection_factory:timeout_millis", new defpackage.es0(cm0.y), vl.j)).a;
        } else {
            int i = defpackage.es0.d;
            jG = as4.G(20, defpackage.gs0.SECONDS);
        }
        rh2Var.a(defpackage.es0.e(jG));
        this.g = new defpackage.sh2(rh2Var);
        return y44.a;
    }

    @Override // defpackage.vl4
    public final Object a(int i, long j, d4 d4Var) {
        long jG;
        defpackage.rh2 rh2Var = new defpackage.rh2();
        rh2Var.a = new o14(this.c);
        cm0 cm0Var = this.a;
        if (cm0Var != null) {
            jG = ((defpackage.es0) cm0Var.a("gads:http_url_connection_factory:timeout_millis", new defpackage.es0(cm0.y), vl.j)).a;
        } else {
            int i2 = defpackage.es0.d;
            jG = as4.G(20, defpackage.gs0.SECONDS);
        }
        rh2Var.a(defpackage.es0.e(jG));
        rh2Var.b = new defpackage.te2(i, j);
        this.h = new defpackage.sh2(rh2Var);
        return y44.a;
    }

    @Override // defpackage.vl4
    public final void a(defpackage.lg0 lg0Var) {
        lg0Var.getClass();
        defpackage.rh2 rh2VarA = a().a();
        rh2VarA.c.add(lg0Var);
        this.g = new defpackage.sh2(rh2VarA);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r9, java.util.UUID r10, defpackage.fq1 r11, defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = "GoogleMobileAdsNetwork"
            java.lang.String r1 = "GMA Debug CONTENT "
            boolean r2 = r12 instanceof ads_mobile_sdk.ru0
            if (r2 == 0) goto L17
            r2 = r12
            ads_mobile_sdk.ru0 r2 = (ads_mobile_sdk.ru0) r2
            int r3 = r2.e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.e = r3
            goto L1c
        L17:
            ads_mobile_sdk.ru0 r2 = new ads_mobile_sdk.ru0
            r2.<init>(r8, r12)
        L1c:
            java.lang.Object r12 = r2.c
            int r3 = r2.e
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L34
            if (r3 != r4) goto L2e
            yc2 r8 = r2.b
            fq1 r9 = r2.a
            defpackage.wx4.L(r12)
            goto L81
        L2e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r5
        L34:
            defpackage.wx4.L(r12)
            fq1 r12 = new fq1
            r12.<init>()
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.Long r3 = new java.lang.Long
            r3.<init>(r6)
            java.lang.String r6 = "timestamp"
            r12.u(r3, r6)
            java.lang.String r3 = "event"
            r12.w(r3, r9)
            pp1 r9 = new pp1
            r9.<init>()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "network_request_"
            r3.<init>(r6)
            r3.append(r10)
            java.lang.String r10 = r3.toString()
            r9.u(r10)
            java.lang.String r10 = "components"
            r12.t(r10, r9)
            java.lang.String r9 = "params"
            r12.t(r9, r11)
            yc2 r8 = r8.f
            r2.a = r12
            r2.b = r8
            r2.e = r4
            java.lang.Object r9 = r8.b(r2)
            lf0 r10 = defpackage.lf0.a
            if (r9 != r10) goto L80
            return r10
        L80:
            r9 = r12
        L81:
            java.lang.String r10 = "GMA Debug BEGIN"
            r11 = 2
            ads_mobile_sdk.fp0.a(r10, r5, r0, r11)     // Catch: java.lang.Throwable -> La1
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La1
            r10.<init>(r1)     // Catch: java.lang.Throwable -> La1
            r10.append(r9)     // Catch: java.lang.Throwable -> La1
            java.lang.String r9 = r10.toString()     // Catch: java.lang.Throwable -> La1
            ads_mobile_sdk.fp0.a(r9, r5, r0, r11)     // Catch: java.lang.Throwable -> La1
            java.lang.String r9 = "GMA Debug FINISH"
            ads_mobile_sdk.fp0.a(r9, r5, r0, r11)     // Catch: java.lang.Throwable -> La1
            y44 r9 = defpackage.y44.a     // Catch: java.lang.Throwable -> La1
            r8.c(r5)
            return r9
        La1:
            r9 = move-exception
            r8.c(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dv0.a(java.lang.String, java.util.UUID, fq1, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ed, code lost:
    
        if (r0.a("onNetworkRequestError", r2, r3, r4) == r11) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.a73 r18, java.util.UUID r19, defpackage.ee0 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dv0.a(a73, java.util.UUID, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vl4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r10, java.util.Map r11, defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dv0.a(java.lang.String, java.util.Map, ee0):java.lang.Object");
    }

    @Override // defpackage.vl4
    public final Object a(uv0 uv0Var, defpackage.es0 es0Var, lu1 lu1Var) {
        return a(uv0Var, es0Var, (Map) null, true, (defpackage.ee0) lu1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.vl4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.net.URL r15, ads_mobile_sdk.wi0 r16, defpackage.ee0 r17) throws java.lang.Throwable {
        /*
            r14 = this;
            r0 = r17
            boolean r1 = r0 instanceof ads_mobile_sdk.uu0
            if (r1 == 0) goto L15
            r1 = r0
            ads_mobile_sdk.uu0 r1 = (ads_mobile_sdk.uu0) r1
            int r2 = r1.e
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.e = r2
            goto L1a
        L15:
            ads_mobile_sdk.uu0 r1 = new ads_mobile_sdk.uu0
            r1.<init>(r14, r0)
        L1a:
            java.lang.Object r0 = r1.c
            int r2 = r1.e
            r3 = 0
            r4 = 2
            r5 = 1
            lf0 r6 = defpackage.lf0.a
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L36
            java.lang.Object r14 = r1.b
            s53 r14 = (defpackage.s53) r14
            java.lang.Object r1 = r1.a
            sh2 r1 = (defpackage.sh2) r1
            defpackage.wx4.L(r0)
            goto Lb8
        L36:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r14)
            return r3
        L3c:
            java.lang.Object r14 = r1.b
            sh2 r14 = (defpackage.sh2) r14
            java.lang.Object r2 = r1.a
            ads_mobile_sdk.dv0 r2 = (ads_mobile_sdk.dv0) r2
            defpackage.wx4.L(r0)
            r13 = r2
            r2 = r14
            r14 = r13
            goto L97
        L4b:
            defpackage.wx4.L(r0)
            ads_mobile_sdk.cm0 r0 = r14.a
            if (r0 == 0) goto L5a
            ads_mobile_sdk.xi0 r2 = new ads_mobile_sdk.xi0
            r7 = r16
            r2.<init>(r7, r0)
            goto L5b
        L5a:
            r2 = r3
        L5b:
            if (r2 == 0) goto L70
            sh2 r0 = r14.a()
            rh2 r0 = r0.a()
            java.util.ArrayList r7 = r0.d
            r7.add(r2)
            sh2 r2 = new sh2
            r2.<init>(r0)
            goto L74
        L70:
            sh2 r2 = r14.a()
        L74:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r15.getClass()
            java.util.Map r10 = defpackage.y32.P(r0)
            ads_mobile_sdk.uv0 r7 = new ads_mobile_sdk.uv0
            java.lang.String r9 = "GET"
            r11 = 0
            r12 = 0
            r8 = r15
            r7.<init>(r8, r9, r10, r11, r12)
            r1.a = r14
            r1.b = r2
            r1.e = r5
            java.lang.Object r0 = r14.a(r7, r3, r1)
            if (r0 != r6) goto L97
            goto Lb3
        L97:
            ads_mobile_sdk.uv0 r0 = (ads_mobile_sdk.uv0) r0
            s53 r0 = r0.g()
            sp3 r3 = ads_mobile_sdk.fp0.a
            ads_mobile_sdk.vu0 r3 = new ads_mobile_sdk.vu0
            r3.<init>(r2, r0)
            ads_mobile_sdk.fp0.a(r3)
            r1.a = r2
            r1.b = r0
            r1.e = r4
            java.lang.Object r14 = r14.a(r0, r2, r1)
            if (r14 != r6) goto Lb4
        Lb3:
            return r6
        Lb4:
            r1 = r0
            r0 = r14
            r14 = r1
            r1 = r2
        Lb8:
            ev4 r0 = (defpackage.ev4) r0
            sp3 r2 = ads_mobile_sdk.fp0.a
            ads_mobile_sdk.wu0 r2 = new ads_mobile_sdk.wu0
            r2.<init>(r1, r14)
            ads_mobile_sdk.fp0.a(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dv0.a(java.net.URL, ads_mobile_sdk.wi0, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vl4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.net.URL r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof ads_mobile_sdk.xu0
            if (r0 == 0) goto L13
            r0 = r10
            ads_mobile_sdk.xu0 r0 = (ads_mobile_sdk.xu0) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.xu0 r0 = new ads_mobile_sdk.xu0
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.d
            int r1 = r0.f
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3e
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r10)
            return r10
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r4
        L31:
            java.lang.String r8 = r0.c
            r53 r9 = r0.b
            ads_mobile_sdk.dv0 r1 = r0.a
            defpackage.wx4.L(r10)
            r7 = r1
            r1 = r8
            r8 = r7
            goto L75
        L3e:
            defpackage.wx4.L(r10)
            r53 r10 = new r53
            r10.<init>()
            r9.getClass()
            java.lang.String r9 = r9.toString()
            r9.getClass()
            hh1 r1 = new hh1
            r6 = 0
            r1.<init>(r6)
            r1.e(r4, r9)
            ih1 r9 = r1.b()
            r10.a = r9
            uy4 r9 = r8.b
            r0.a = r8
            r0.b = r10
            java.lang.String r1 = "User-Agent"
            r0.c = r1
            r0.f = r3
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r5) goto L72
            goto La4
        L72:
            r7 = r10
            r10 = r9
            r9 = r7
        L75:
            java.lang.String r10 = (java.lang.String) r10
            r9.getClass()
            r1.getClass()
            r10.getClass()
            te2 r3 = r9.c
            r3.c(r1, r10)
            java.lang.String r10 = "HEAD"
            r9.c(r10, r4)
            s53 r9 = r9.a()
            sh2 r10 = r8.h
            if (r10 != 0) goto L96
            sh2 r10 = r8.a()
        L96:
            r0.a = r4
            r0.b = r4
            r0.c = r4
            r0.f = r2
            java.lang.Object r8 = r8.a(r9, r10, r0)
            if (r8 != r5) goto La5
        La4:
            return r5
        La5:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dv0.a(java.net.URL, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vl4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.uv0 r9, defpackage.es0 r10, java.util.Map r11, boolean r12, defpackage.ee0 r13) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r13 instanceof ads_mobile_sdk.yu0
            if (r0 == 0) goto L13
            r0 = r13
            ads_mobile_sdk.yu0 r0 = (ads_mobile_sdk.yu0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.yu0 r0 = new ads_mobile_sdk.yu0
            r0.<init>(r8, r13)
        L18:
            java.lang.Object r13 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            lf0 r4 = defpackage.lf0.a
            if (r1 == 0) goto L48
            if (r1 == r3) goto L39
            if (r1 != r2) goto L32
            java.lang.Object r8 = r0.b
            s53 r8 = (defpackage.s53) r8
            java.lang.Object r9 = r0.a
            sh2 r9 = (defpackage.sh2) r9
            defpackage.wx4.L(r13)
            goto L97
        L32:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            r8 = 0
            return r8
        L39:
            java.lang.Object r8 = r0.b
            sh2 r8 = (defpackage.sh2) r8
            java.lang.Object r9 = r0.a
            ads_mobile_sdk.dv0 r9 = (ads_mobile_sdk.dv0) r9
            defpackage.wx4.L(r13)
            r7 = r9
            r9 = r8
            r8 = r7
            goto L79
        L48:
            defpackage.wx4.L(r13)
            if (r12 == 0) goto L51
            sh2 r12 = r8.h
            if (r12 != 0) goto L55
        L51:
            sh2 r12 = r8.a()
        L55:
            if (r10 != 0) goto L58
            goto L6b
        L58:
            rh2 r12 = r12.a()
            long r5 = r10.a
            long r5 = defpackage.es0.e(r5)
            r12.a(r5)
            sh2 r10 = new sh2
            r10.<init>(r12)
            r12 = r10
        L6b:
            r0.a = r8
            r0.b = r12
            r0.e = r3
            java.lang.Object r13 = r8.a(r9, r11, r0)
            if (r13 != r4) goto L78
            goto L95
        L78:
            r9 = r12
        L79:
            ads_mobile_sdk.uv0 r13 = (ads_mobile_sdk.uv0) r13
            s53 r10 = r13.g()
            sp3 r11 = ads_mobile_sdk.fp0.a
            ads_mobile_sdk.zu0 r11 = new ads_mobile_sdk.zu0
            r11.<init>(r9, r10)
            ads_mobile_sdk.fp0.a(r11)
            r0.a = r9
            r0.b = r10
            r0.e = r2
            java.lang.Object r13 = r8.a(r10, r9, r0)
            if (r13 != r4) goto L96
        L95:
            return r4
        L96:
            r8 = r10
        L97:
            ev4 r13 = (defpackage.ev4) r13
            sp3 r10 = ads_mobile_sdk.fp0.a
            ads_mobile_sdk.av0 r10 = new ads_mobile_sdk.av0
            r10.<init>(r9, r8)
            ads_mobile_sdk.fp0.a(r10)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dv0.a(ads_mobile_sdk.uv0, es0, java.util.Map, boolean, ee0):java.lang.Object");
    }

    @Override // defpackage.vl4
    public final Object a(URL url, defpackage.es0 es0Var, Map map, boolean z, defpackage.ee0 ee0Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        url.getClass();
        return a(new uv0(url, "GET", defpackage.y32.P(linkedHashMap), null, null), es0Var, map, z, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.uv0 r6, java.util.Map r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.qu0
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.qu0 r0 = (ads_mobile_sdk.qu0) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ads_mobile_sdk.qu0 r0 = new ads_mobile_sdk.qu0
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.e
            int r1 = r0.g
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L36
            if (r1 != r3) goto L30
            java.lang.String r5 = r0.d
            ads_mobile_sdk.tv0 r6 = r0.c
            java.util.Map r7 = r0.b
            java.util.Map r0 = r0.a
            defpackage.wx4.L(r8)
            r2 = r7
            r7 = r0
            goto L71
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r2
        L36:
            defpackage.wx4.L(r8)
            ads_mobile_sdk.rp r8 = r5.d
            if (r8 == 0) goto L4e
            java.net.URL r1 = r6.a
            java.lang.String r1 = r1.toString()
            r1.getClass()
            android.net.Uri r1 = android.net.Uri.parse(r1)
            java.util.Map r2 = r8.a(r1)
        L4e:
            r6.getClass()
            ads_mobile_sdk.tv0 r8 = new ads_mobile_sdk.tv0
            r8.<init>(r6)
            uy4 r5 = r5.b
            r0.a = r7
            r0.b = r2
            r0.c = r8
            java.lang.String r6 = "User-Agent"
            r0.d = r6
            r0.g = r3
            java.lang.Object r5 = r5.a(r0)
            lf0 r0 = defpackage.lf0.a
            if (r5 != r0) goto L6d
            return r0
        L6d:
            r4 = r8
            r8 = r5
            r5 = r6
            r6 = r4
        L71:
            java.lang.String r8 = (java.lang.String) r8
            ads_mobile_sdk.tv0 r5 = r6.a(r5, r8)
            if (r7 == 0) goto L9d
            java.util.Set r6 = r7.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L81:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L9d
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r8 = r7.getKey()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            r5.a(r8, r7)
            goto L81
        L9d:
            if (r2 == 0) goto Lc3
            java.util.Set r6 = r2.entrySet()
            java.util.Iterator r6 = r6.iterator()
        La7:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Lc3
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r8 = r7.getKey()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            r5.a(r8, r7)
            goto La7
        Lc3:
            ads_mobile_sdk.uv0 r5 = r5.a()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dv0.a(ads_mobile_sdk.uv0, java.util.Map, ee0):java.lang.Object");
    }

    @Override // defpackage.vl4
    public final void a(rp rpVar) {
        rpVar.getClass();
        this.d = rpVar;
    }

    @Override // defpackage.vl4
    public final void a(fp4 fp4Var) {
        fp4Var.getClass();
        this.e = fp4Var;
    }
}
