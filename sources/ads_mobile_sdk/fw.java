package ads_mobile_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.webkit.CookieManager;
import defpackage.a74;
import defpackage.cl4;
import defpackage.co4;
import defpackage.cw4;
import defpackage.cx4;
import defpackage.ei4;
import defpackage.kk4;
import defpackage.mk5;
import defpackage.mr4;
import defpackage.mz4;
import defpackage.nv4;
import defpackage.oq4;
import defpackage.pr4;
import defpackage.rj2;
import defpackage.tu4;
import defpackage.vl5;
import defpackage.yc2;
import defpackage.yo4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fw extends lz0 implements SharedPreferences.OnSharedPreferenceChangeListener, pr4 {
    public static final Pattern P = Pattern.compile("([^;]+=[^;]+)(;\\s|$)", 2);
    public static final defpackage.fq1 Q;
    public static final defpackage.fq1 R;
    public static final Bundle S;
    public final zk1 A;
    public final defpackage.t70 B;
    public CookieManager C;
    public SharedPreferences D;
    public final zk1 E;
    public final yc2 F;
    public defpackage.ep1 G;
    public boolean H;
    public final yc2 I;
    public ho J;
    public defpackage.ym0 K;
    public final yc2 L;
    public String M;
    public defpackage.ym0 N;
    public long O;
    public final Context c;
    public final defpackage.kf0 d;
    public final oq4 e;
    public final tu4 f;
    public final com.google.gson.a g;
    public final cm0 h;
    public final dr0 i;
    public final mz4 j;
    public final yf k;
    public final t12 l;
    public final e23 m;
    public final bi n;
    public final pi0 o;
    public final mr4 p;
    public final kk2 q;
    public final kk4 r;
    public final nv4 s;
    public final cx4 t;
    public final sl0 u;
    public final ll0 v;
    public final yc2 w;
    public Bundle x;
    public final yc2 y;
    public defpackage.fq1 z;

    static {
        defpackage.fq1 fq1Var = new defpackage.fq1();
        Boolean bool = Boolean.TRUE;
        fq1Var.v("gad_idless", bool);
        Boolean bool2 = Boolean.FALSE;
        fq1Var.v("has_special_purposes", bool2);
        Q = fq1Var;
        defpackage.fq1 fq1Var2 = new defpackage.fq1();
        fq1Var2.v("gad_idless", bool2);
        fq1Var2.v("has_special_purposes", bool);
        R = fq1Var2;
        S = a74.f(new defpackage.gm2("fake_key", "fake_val"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw(Context context, defpackage.kf0 kf0Var, oq4 oq4Var, tu4 tu4Var, com.google.gson.a aVar, cm0 cm0Var, dr0 dr0Var, mz4 mz4Var, yf yfVar, t12 t12Var, e23 e23Var, bi biVar, pi0 pi0Var, mr4 mr4Var, kk2 kk2Var, kk4 kk4Var, cw4 cw4Var, cx4 cx4Var, sl0 sl0Var, ll0 ll0Var) {
        super(iq0.CUI_NAME_SDKINIT_INIT_CONSENT_STATE, 2);
        context.getClass();
        kf0Var.getClass();
        oq4Var.getClass();
        tu4Var.getClass();
        aVar.getClass();
        cm0Var.getClass();
        dr0Var.getClass();
        mz4Var.getClass();
        yfVar.getClass();
        t12Var.getClass();
        e23Var.getClass();
        biVar.getClass();
        pi0Var.getClass();
        mr4Var.getClass();
        kk2Var.getClass();
        kk4Var.getClass();
        cw4Var.getClass();
        cx4Var.getClass();
        sl0Var.getClass();
        ll0Var.getClass();
        this.c = context;
        this.d = kf0Var;
        this.e = oq4Var;
        this.f = tu4Var;
        this.g = aVar;
        this.h = cm0Var;
        this.i = dr0Var;
        this.j = mz4Var;
        this.k = yfVar;
        this.l = t12Var;
        this.m = e23Var;
        this.n = biVar;
        this.o = pi0Var;
        this.p = mr4Var;
        this.q = kk2Var;
        this.r = kk4Var;
        this.s = cw4Var;
        this.t = cx4Var;
        this.u = sl0Var;
        this.v = ll0Var;
        this.w = defpackage.ll0.a();
        this.x = S;
        this.y = defpackage.ll0.a();
        this.z = Q;
        cl4 cl4VarS = eu.s();
        cl4VarS.getClass();
        this.A = new zk1(new gu(cl4VarS).a());
        this.B = vl5.b();
        this.E = new zk1(b());
        this.F = defpackage.ll0.a();
        this.I = defpackage.ll0.a();
        this.L = defpackage.ll0.a();
        int i = defpackage.es0.d;
        this.O = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
    
        if (r7.p(r0) == r5) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(ads_mobile_sdk.fw r6, boolean r7, boolean r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof ads_mobile_sdk.qv
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.qv r0 = (ads_mobile_sdk.qv) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ads_mobile_sdk.qv r0 = new ads_mobile_sdk.qv
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.e
            int r1 = r0.g
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r9)
            goto L90
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L31:
            boolean r8 = r0.d
            boolean r7 = r0.c
            yc2 r6 = r0.b
            ads_mobile_sdk.fw r1 = r0.a
            defpackage.wx4.L(r9)
            r9 = r6
            r6 = r1
            goto L55
        L3f:
            defpackage.wx4.L(r9)
            yc2 r9 = r6.F
            r0.a = r6
            r0.b = r9
            r0.c = r7
            r0.d = r8
            r0.g = r3
            java.lang.Object r1 = r9.b(r0)
            if (r1 != r5) goto L55
            goto L8f
        L55:
            ep1 r1 = r6.G     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L5f
            r1.c(r4)     // Catch: java.lang.Throwable -> L5d
            goto L5f
        L5d:
            r6 = move-exception
            goto L93
        L5f:
            boolean r1 = r6.H     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto L67
            if (r7 == 0) goto L66
            goto L67
        L66:
            r3 = 0
        L67:
            r6.H = r3     // Catch: java.lang.Throwable -> L5d
            kf0 r7 = r6.d     // Catch: java.lang.Throwable -> L5d
            ads_mobile_sdk.rv r1 = new ads_mobile_sdk.rv     // Catch: java.lang.Throwable -> L5d
            r1.<init>(r6, r3, r8, r4)     // Catch: java.lang.Throwable -> L5d
            zv0 r8 = defpackage.zv0.a     // Catch: java.lang.Throwable -> L5d
            r7.getClass()     // Catch: java.lang.Throwable -> L5d
            ads_mobile_sdk.q33 r3 = new ads_mobile_sdk.q33     // Catch: java.lang.Throwable -> L5d
            r3.<init>(r1, r4)     // Catch: java.lang.Throwable -> L5d
            nq3 r7 = defpackage.mk5.T(r7, r8, r3, r2)     // Catch: java.lang.Throwable -> L5d
            r6.G = r7     // Catch: java.lang.Throwable -> L5d
            r9.c(r4)
            r0.a = r4
            r0.b = r4
            r0.g = r2
            java.lang.Object r6 = r7.p(r0)
            if (r6 != r5) goto L90
        L8f:
            return r5
        L90:
            y44 r6 = defpackage.y44.a
            return r6
        L93:
            r9.c(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.b(ads_mobile_sdk.fw, boolean, boolean, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object d(ads_mobile_sdk.fw r4, defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.wu
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.wu r0 = (ads_mobile_sdk.wu) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ads_mobile_sdk.wu r0 = new ads_mobile_sdk.wu
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.e
            int r1 = r0.g
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            com.google.gson.a r4 = r0.d
            com.google.gson.a r1 = r0.c
            yc2 r2 = r0.b
            ads_mobile_sdk.fw r0 = r0.a
            defpackage.wx4.L(r5)
            goto L52
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L34:
            defpackage.wx4.L(r5)
            com.google.gson.a r5 = r4.g
            yc2 r1 = r4.w
            r0.a = r4
            r0.b = r1
            r0.c = r5
            r0.d = r5
            r0.g = r2
            java.lang.Object r0 = r1.b(r0)
            lf0 r2 = defpackage.lf0.a
            if (r0 != r2) goto L4e
            return r2
        L4e:
            r0 = r4
            r4 = r5
            r2 = r1
            r1 = r4
        L52:
            android.os.Bundle r5 = r0.x     // Catch: java.lang.Throwable -> L6a
            r2.c(r3)
            java.lang.String r4 = r4.i(r5)
            r1.getClass()
            a44 r5 = new a44
            java.lang.Class<fq1> r0 = defpackage.fq1.class
            r5.<init>(r0)
            java.lang.Object r4 = r1.d(r4, r5)
            return r4
        L6a:
            r4 = move-exception
            r2.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.d(ads_mobile_sdk.fw, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object e(ads_mobile_sdk.fw r12, defpackage.ee0 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.e(ads_mobile_sdk.fw, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:31:0x008b, B:33:0x0091), top: B:64:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab A[Catch: all -> 0x00bb, TryCatch #3 {all -> 0x00bb, blocks: (B:39:0x00a4, B:41:0x00ab, B:43:0x00b2, B:45:0x00b6, B:47:0x00ba, B:50:0x00bd, B:51:0x00c2, B:52:0x00c3, B:53:0x00ca, B:54:0x00cb, B:55:0x00d2, B:56:0x00d3), top: B:68:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d3 A[Catch: all -> 0x00bb, TRY_LEAVE, TryCatch #3 {all -> 0x00bb, blocks: (B:39:0x00a4, B:41:0x00ab, B:43:0x00b2, B:45:0x00b6, B:47:0x00ba, B:50:0x00bd, B:51:0x00c2, B:52:0x00c3, B:53:0x00ca, B:54:0x00cb, B:55:0x00d2, B:56:0x00d3), top: B:68:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object g(ads_mobile_sdk.fw r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.g(ads_mobile_sdk.fw, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0137, code lost:
    
        if (r1 == r8) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f A[Catch: all -> 0x00a9, TryCatch #0 {all -> 0x00a9, blocks: (B:27:0x0086, B:29:0x009f, B:32:0x00ac, B:34:0x00b0, B:36:0x00eb, B:37:0x00fa, B:39:0x00fe, B:41:0x0104, B:43:0x010a), top: B:55:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ac A[Catch: all -> 0x00a9, TryCatch #0 {all -> 0x00a9, blocks: (B:27:0x0086, B:29:0x009f, B:32:0x00ac, B:34:0x00b0, B:36:0x00eb, B:37:0x00fa, B:39:0x00fe, B:41:0x0104, B:43:0x010a), top: B:55:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object h(ads_mobile_sdk.fw r17, defpackage.ee0 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.h(ads_mobile_sdk.fw, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object i(ads_mobile_sdk.fw r12, defpackage.ee0 r13) throws java.lang.Throwable {
        /*
            boolean r0 = r13 instanceof ads_mobile_sdk.iv
            if (r0 == 0) goto L13
            r0 = r13
            ads_mobile_sdk.iv r0 = (ads_mobile_sdk.iv) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.iv r0 = new ads_mobile_sdk.iv
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            ads_mobile_sdk.cu r12 = r0.b
            ads_mobile_sdk.fw r0 = r0.a
            defpackage.wx4.L(r13)
            goto L4a
        L2a:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r12)
            return r2
        L30:
            defpackage.wx4.L(r13)
            ads_mobile_sdk.cu r13 = ads_mobile_sdk.cu.API_GET_WEBVIEW_COOKIE
            ads_mobile_sdk.zk1 r1 = r12.A
            r0.a = r12
            r0.b = r13
            r0.e = r3
            java.lang.Object r0 = r1.a(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            r11 = r0
            r0 = r12
            r12 = r13
            r13 = r11
        L4a:
            ads_mobile_sdk.eu r13 = (ads_mobile_sdk.eu) r13
            ads_mobile_sdk.l41 r13 = r13.p()
            boolean r12 = r13.contains(r12)
            if (r12 == 0) goto La7
            android.webkit.CookieManager r12 = r0.C
            if (r12 == 0) goto L65
            ads_mobile_sdk.cm0 r13 = r0.h
            java.lang.String r13 = r13.p0()
            java.lang.String r12 = r12.getCookie(r13)
            goto L66
        L65:
            r12 = r2
        L66:
            if (r12 == 0) goto La7
            int r13 = r12.length()
            if (r13 != 0) goto L6f
            goto La7
        L6f:
            java.util.regex.Pattern r13 = ads_mobile_sdk.fw.P
            java.util.regex.Matcher r12 = r13.matcher(r12)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L7a:
            boolean r13 = r12.find()
            if (r13 == 0) goto L9a
            java.lang.String r13 = r12.group(r3)
            if (r13 == 0) goto L7a
            java.lang.String r0 = "id="
            boolean r0 = defpackage.is3.K(r13, r0, r3)
            if (r0 != 0) goto L96
            java.lang.String r0 = "ide="
            boolean r0 = defpackage.is3.K(r13, r0, r3)
            if (r0 == 0) goto L7a
        L96:
            r4.add(r13)
            goto L7a
        L9a:
            r9 = 0
            r10 = 62
            java.lang.String r5 = "; "
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r12 = defpackage.l50.T(r4, r5, r6, r7, r8, r9, r10)
            return r12
        La7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.i(ads_mobile_sdk.fw, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0097, code lost:
    
        if (a(r12, false, (defpackage.ee0) r0, 3) != r7) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object k(ads_mobile_sdk.fw r12, defpackage.ee0 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.k(ads_mobile_sdk.fw, ee0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0232 A[Catch: all -> 0x0242, TryCatch #1 {all -> 0x0242, blocks: (B:109:0x022b, B:111:0x0232, B:113:0x0239, B:115:0x023d, B:117:0x0241, B:120:0x0245, B:121:0x024a, B:122:0x024b, B:123:0x0252, B:124:0x0253, B:125:0x025a, B:126:0x025b), top: B:205:0x022b }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x025b A[Catch: all -> 0x0242, TRY_LEAVE, TryCatch #1 {all -> 0x0242, blocks: (B:109:0x022b, B:111:0x0232, B:113:0x0239, B:115:0x023d, B:117:0x0241, B:120:0x0245, B:121:0x024a, B:122:0x024b, B:123:0x0252, B:124:0x0253, B:125:0x025a, B:126:0x025b), top: B:205:0x022b }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x028b A[Catch: all -> 0x02fc, TRY_LEAVE, TryCatch #15 {all -> 0x02fc, blocks: (B:155:0x02f5, B:161:0x02ff, B:162:0x0302, B:136:0x0285, B:138:0x028b, B:144:0x02a4, B:145:0x02ad, B:146:0x02c1, B:172:0x031f, B:154:0x02f3), top: B:228:0x0285, inners: #9, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a4 A[Catch: all -> 0x02fc, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x02fc, blocks: (B:155:0x02f5, B:161:0x02ff, B:162:0x0302, B:136:0x0285, B:138:0x028b, B:144:0x02a4, B:145:0x02ad, B:146:0x02c1, B:172:0x031f, B:154:0x02f3), top: B:228:0x0285, inners: #9, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0346 A[Catch: all -> 0x0356, TryCatch #11 {all -> 0x0356, blocks: (B:182:0x033f, B:184:0x0346, B:186:0x034d, B:188:0x0351, B:190:0x0355, B:193:0x0359, B:194:0x035e, B:195:0x035f, B:196:0x0366, B:197:0x0367, B:198:0x036e, B:199:0x036f), top: B:221:0x033f }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x036f A[Catch: all -> 0x0356, TRY_LEAVE, TryCatch #11 {all -> 0x0356, blocks: (B:182:0x033f, B:184:0x0346, B:186:0x034d, B:188:0x0351, B:190:0x0355, B:193:0x0359, B:194:0x035e, B:195:0x035f, B:196:0x0366, B:197:0x0367, B:198:0x036e, B:199:0x036f), top: B:221:0x033f }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0178 A[Catch: all -> 0x01e8, TRY_LEAVE, TryCatch #3 {all -> 0x01e8, blocks: (B:82:0x01e1, B:88:0x01eb, B:89:0x01ee, B:63:0x0172, B:65:0x0178, B:71:0x0190, B:72:0x0199, B:73:0x01ad, B:99:0x020b, B:81:0x01df), top: B:208:0x0172, inners: #4, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0190 A[Catch: all -> 0x01e8, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01e8, blocks: (B:82:0x01e1, B:88:0x01eb, B:89:0x01ee, B:63:0x0172, B:65:0x0178, B:71:0x0190, B:72:0x0199, B:73:0x01ad, B:99:0x020b, B:81:0x01df), top: B:208:0x0172, inners: #4, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0201  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v22, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v24, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v31, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v39, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v41, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.google.gson.a] */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.google.gson.a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.os.Bundle r18, defpackage.ee0 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.a(android.os.Bundle, ee0):java.lang.Object");
    }

    public final eu c() {
        cl4 cl4VarS = eu.s();
        cl4VarS.getClass();
        new rf0(cl4VarS.g());
        co4 co4Var = this.h.r;
        co4Var.getClass();
        cl4 cl4VarS2 = eu.s();
        cl4VarS2.getClass();
        gu guVar = new gu(cl4VarS2);
        rf0 rf0VarB = guVar.b();
        cu cuVar = cu.API_READ_SHARED_PREFERENCES_CONSENT_DATA;
        rf0VarB.getClass();
        rf0 rf0VarB2 = rj2.b(cuVar, cl4VarS2, cuVar, guVar);
        cu cuVar2 = cu.API_READ_FLAG_VALUES;
        rf0VarB2.getClass();
        rf0 rf0VarB3 = rj2.b(cuVar2, cl4VarS2, cuVar2, guVar);
        cu cuVar3 = cu.API_WRITE_FLAG_VALUES;
        rf0VarB3.getClass();
        rf0 rf0VarB4 = rj2.b(cuVar3, cl4VarS2, cuVar3, guVar);
        cu cuVar4 = cu.API_READ_CLD_RESPONSE;
        rf0VarB4.getClass();
        rf0 rf0VarB5 = rj2.b(cuVar4, cl4VarS2, cuVar4, guVar);
        cu cuVar5 = cu.API_CLEAR_WEBVIEW_COOKIE;
        rf0VarB5.getClass();
        rf0 rf0VarB6 = rj2.b(cuVar5, cl4VarS2, cuVar5, guVar);
        cu cuVar6 = cu.API_READ_ANDROID_ID;
        rf0VarB6.getClass();
        rf0 rf0VarB7 = rj2.b(cuVar6, cl4VarS2, cuVar6, guVar);
        cu cuVar7 = cu.API_READ_ADVERTISING_ID;
        rf0VarB7.getClass();
        rf0 rf0VarB8 = rj2.b(cuVar7, cl4VarS2, cuVar7, guVar);
        cu cuVar8 = cu.API_READ_APP_SET_ID;
        rf0VarB8.getClass();
        rf0 rf0VarB9 = rj2.b(cuVar8, cl4VarS2, cuVar8, guVar);
        cu cuVar9 = cu.API_CLEAR_PER_APP_ID_V1;
        rf0VarB9.getClass();
        rf0 rf0VarB10 = rj2.b(cuVar9, cl4VarS2, cuVar9, guVar);
        cu cuVar10 = cu.API_CLEAR_PER_APP_ID_V2;
        rf0VarB10.getClass();
        rf0 rf0VarB11 = rj2.b(cuVar10, cl4VarS2, cuVar10, guVar);
        cu cuVar11 = cu.API_READ_FIREBASE_APP_ID;
        rf0VarB11.getClass();
        rf0 rf0VarB12 = rj2.b(cuVar11, cl4VarS2, cuVar11, guVar);
        cu cuVar12 = cu.API_READ_FIREBASE_APP_INSTANCE_ID;
        rf0VarB12.getClass();
        cuVar12.getClass();
        cl4VarS2.e(cuVar12);
        rf0 rf0VarB13 = guVar.b();
        cu cuVar13 = cu.API_READ_FIREBASE_AD_EVENT_ID;
        rf0VarB13.getClass();
        cuVar13.getClass();
        cl4VarS2.e(cuVar13);
        yo4 yo4VarQ = guVar.a().q();
        yo4VarQ.getClass();
        List list = (List) co4Var.a("gads:consent_allowlist_default:string", yo4VarQ, vl.h);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cu cuVarA = cu.a(((Number) it.next()).intValue());
            if (cuVarA != null) {
                arrayList.add(cuVarA);
            }
        }
        cl4VarS.f(arrayList);
        ro0 ro0VarA = cl4VarS.a();
        ro0VarA.getClass();
        return (eu) ro0VarA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078 A[Catch: mq1 -> 0x00a0, TRY_LEAVE, TryCatch #2 {mq1 -> 0x00a0, blocks: (B:30:0x0072, B:32:0x0078), top: B:55:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0090 -> B:37:0x0093). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.ku
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.ku r0 = (ads_mobile_sdk.ku) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.ku r0 = new ads_mobile_sdk.ku
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L37
            if (r1 != r3) goto L30
            java.util.Iterator r7 = r0.b
            ads_mobile_sdk.fw r1 = r0.a
            defpackage.wx4.L(r8)     // Catch: defpackage.mq1 -> L2b
            goto L93
        L2b:
            r7 = move-exception
        L2c:
            r8 = r7
            r7 = r1
            goto Laf
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            r7 = 0
            return r7
        L37:
            defpackage.wx4.L(r8)
            com.google.gson.a r8 = new com.google.gson.a     // Catch: defpackage.mq1 -> L65
            r8.<init>()     // Catch: defpackage.mq1 -> L65
            ads_mobile_sdk.cm0 r1 = r7.h     // Catch: defpackage.mq1 -> L65
            co4 r1 = r1.r     // Catch: defpackage.mq1 -> Lae
            java.lang.String r1 = r1.c()     // Catch: defpackage.mq1 -> L65
            java.lang.Class<pp1> r4 = defpackage.pp1.class
            a44 r5 = new a44     // Catch: defpackage.mq1 -> L65
            r5.<init>(r4)     // Catch: defpackage.mq1 -> L65
            java.lang.Object r8 = r8.d(r1, r5)     // Catch: defpackage.mq1 -> L65
            pp1 r8 = (defpackage.pp1) r8     // Catch: defpackage.mq1 -> L65
            r8.getClass()     // Catch: defpackage.mq1 -> L65
            boolean r1 = r8 instanceof java.util.Collection     // Catch: defpackage.mq1 -> L65
            if (r1 == 0) goto L69
            r1 = r8
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: defpackage.mq1 -> L65
            boolean r1 = r1.isEmpty()     // Catch: defpackage.mq1 -> L65
            if (r1 == 0) goto L69
            goto La3
        L65:
            r8 = move-exception
            r1 = r7
            r7 = r8
            goto L2c
        L69:
            java.util.ArrayList r8 = r8.a     // Catch: defpackage.mq1 -> L65
            java.util.Iterator r8 = r8.iterator()     // Catch: defpackage.mq1 -> L65
            r6 = r8
            r8 = r7
            r7 = r6
        L72:
            boolean r1 = r7.hasNext()     // Catch: defpackage.mq1 -> La0
            if (r1 == 0) goto La2
            java.lang.Object r1 = r7.next()     // Catch: defpackage.mq1 -> La0
            xp1 r1 = (defpackage.xp1) r1     // Catch: defpackage.mq1 -> La0
            r1.getClass()     // Catch: defpackage.mq1 -> La0
            r0.a = r8     // Catch: defpackage.mq1 -> La0
            r0.b = r7     // Catch: defpackage.mq1 -> La0
            r0.e = r3     // Catch: defpackage.mq1 -> La0
            java.lang.Object r1 = r8.a(r1, r0)     // Catch: defpackage.mq1 -> La0
            lf0 r4 = defpackage.lf0.a
            if (r1 != r4) goto L90
            return r4
        L90:
            r6 = r1
            r1 = r8
            r8 = r6
        L93:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: defpackage.mq1 -> L2b
            boolean r8 = r8.booleanValue()     // Catch: defpackage.mq1 -> L2b
            if (r8 == 0) goto L9e
            r7 = r1
            r2 = r3
            goto La3
        L9e:
            r8 = r1
            goto L72
        La0:
            r7 = move-exception
            goto Laa
        La2:
            r7 = r8
        La3:
            r8 = r2 ^ 1
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r8)     // Catch: defpackage.mq1 -> L65
            return r7
        Laa:
            r6 = r8
            r8 = r7
            r7 = r6
            goto Laf
        Lae:
            r8 = move-exception
        Laf:
            tu4 r7 = r7.f
            ads_mobile_sdk.w23 r7 = (ads_mobile_sdk.w23) r7
            java.lang.String r0 = "JSON fallback consent keys set parsing failure"
            r7.a(r0, r8)
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.f(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.j(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.ru
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.ru r0 = (ads_mobile_sdk.ru) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.ru r0 = new ads_mobile_sdk.ru
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            ads_mobile_sdk.cu r5 = r0.b
            ads_mobile_sdk.fw r0 = r0.a
            defpackage.wx4.L(r6)
            goto L4a
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r2
        L30:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.cu r6 = ads_mobile_sdk.cu.API_READ_AMAZON_FIRE_AD_ID
            ads_mobile_sdk.zk1 r1 = r5.A
            r0.a = r5
            r0.b = r6
            r0.e = r3
            java.lang.Object r0 = r1.a(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
        L4a:
            ads_mobile_sdk.eu r6 = (ads_mobile_sdk.eu) r6
            ads_mobile_sdk.l41 r6 = r6.p()
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L66
            android.content.Context r5 = r0.c
            android.content.ContentResolver r5 = r5.getContentResolver()
            if (r5 != 0) goto L5f
            goto L66
        L5f:
            java.lang.String r6 = "advertising_id"
            java.lang.String r5 = android.provider.Settings.Secure.getString(r5, r6)
            return r5
        L66:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.l(ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0118, code lost:
    
        if (r1 == r8) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008a A[Catch: all -> 0x00d9, TryCatch #0 {all -> 0x00d9, blocks: (B:27:0x0086, B:29:0x008a, B:31:0x00ca, B:34:0x00db, B:36:0x00df, B:38:0x00e5, B:40:0x00eb), top: B:52:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(defpackage.ee0 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.m(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.yu
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.yu r0 = (ads_mobile_sdk.yu) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.yu r0 = new ads_mobile_sdk.yu
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            ads_mobile_sdk.cu r5 = r0.b
            ads_mobile_sdk.fw r0 = r0.a
            defpackage.wx4.L(r6)
            goto L4a
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r2
        L30:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.cu r6 = ads_mobile_sdk.cu.API_READ_FIREBASE_AD_EVENT_ID
            ads_mobile_sdk.zk1 r1 = r5.A
            r0.a = r5
            r0.b = r6
            r0.e = r3
            java.lang.Object r0 = r1.a(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
        L4a:
            ads_mobile_sdk.eu r6 = (ads_mobile_sdk.eu) r6
            ads_mobile_sdk.l41 r6 = r6.p()
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L65
            ads_mobile_sdk.pi0 r5 = r0.o
            java.lang.String r6 = "generateEventId"
            java.lang.Object r5 = r5.a(r6)
            if (r5 == 0) goto L65
            java.lang.String r5 = r5.toString()
            return r5
        L65:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.n(ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r8 == r5) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.zu
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.zu r0 = (ads_mobile_sdk.zu) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.zu r0 = new ads_mobile_sdk.zu
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L39
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r8)
            goto L6f
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r4
        L31:
            ads_mobile_sdk.cu r7 = r0.b
            ads_mobile_sdk.fw r1 = r0.a
            defpackage.wx4.L(r8)
            goto L51
        L39:
            defpackage.wx4.L(r8)
            ads_mobile_sdk.cu r8 = ads_mobile_sdk.cu.API_READ_FIREBASE_APP_ID
            ads_mobile_sdk.zk1 r1 = r7.A
            r0.a = r7
            r0.b = r8
            r0.e = r3
            java.lang.Object r1 = r1.a(r0)
            if (r1 != r5) goto L4d
            goto L6e
        L4d:
            r6 = r1
            r1 = r7
            r7 = r8
            r8 = r6
        L51:
            ads_mobile_sdk.eu r8 = (ads_mobile_sdk.eu) r8
            ads_mobile_sdk.l41 r8 = r8.p()
            boolean r7 = r8.contains(r7)
            if (r7 == 0) goto L72
            ads_mobile_sdk.pi0 r7 = r1.o
            r0.a = r4
            r0.b = r4
            r0.e = r2
            r7.getClass()
            java.lang.Object r8 = ads_mobile_sdk.pi0.a(r7, r0)
            if (r8 != r5) goto L6f
        L6e:
            return r5
        L6f:
            java.lang.String r8 = (java.lang.String) r8
            return r8
        L72:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.o(ee0):java.lang.Object");
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        sharedPreferences.getClass();
        co4 co4Var = this.h.r;
        co4Var.getClass();
        if (defpackage.l50.L((List) co4Var.a("gads:sp:consent_keys_list", ei4.s("IABTCF_AddtlConsent", "IABConsent_CMPPresent", "IABTCF_CmpSdkID", "IABConsent_ConsentString", "IABTCF_gdprApplies", "IABGPP_HDR_GppString", "IABGPP_GppSID", "gad_has_consent_for_cookies", "IABConsent_ParsedPurposeConsents", "personalized_ad_status", "IABTCF_PolicyVersion", "IABUSPrivacy_String", "IABTCF_PurposeConsents", "gad_rdp", "IABConsent_SubjectToGDPR", "IABTCF_TCString", "UPTC_UptcString", "IABConsent_ParsedVendorConsents", "UMP_eids"), vl.g), str)) {
            defpackage.kf0 kf0Var = this.d;
            ov ovVar = new ov(this, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(ovVar, null), 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.av
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.av r0 = (ads_mobile_sdk.av) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.av r0 = new ads_mobile_sdk.av
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            ads_mobile_sdk.cu r5 = r0.b
            ads_mobile_sdk.fw r0 = r0.a
            defpackage.wx4.L(r6)
            goto L4a
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r2
        L30:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.cu r6 = ads_mobile_sdk.cu.API_READ_FIREBASE_APP_INSTANCE_ID
            ads_mobile_sdk.zk1 r1 = r5.A
            r0.a = r5
            r0.b = r6
            r0.e = r3
            java.lang.Object r0 = r1.a(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
        L4a:
            ads_mobile_sdk.eu r6 = (ads_mobile_sdk.eu) r6
            ads_mobile_sdk.l41 r6 = r6.p()
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L65
            ads_mobile_sdk.pi0 r5 = r0.o
            java.lang.String r6 = "getAppInstanceId"
            java.lang.Object r5 = r5.a(r6)
            if (r5 == 0) goto L65
            java.lang.String r5 = r5.toString()
            return r5
        L65:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.p(ee0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ads_mobile_sdk.bv
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.bv r0 = (ads_mobile_sdk.bv) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.bv r0 = new ads_mobile_sdk.bv
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.c
            lf0 r1 = defpackage.lf0.a
            int r2 = r0.e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2c
            ads_mobile_sdk.cu r6 = r0.b
            ads_mobile_sdk.fw r0 = r0.a
            defpackage.wx4.L(r7)
            goto L4a
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L32:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.cu r7 = ads_mobile_sdk.cu.API_PER_APP_ID_V1
            ads_mobile_sdk.zk1 r2 = r6.A
            r0.a = r6
            r0.b = r7
            r0.e = r3
            java.lang.Object r0 = r2.a(r0)
            if (r0 != r1) goto L46
            return r1
        L46:
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
        L4a:
            ads_mobile_sdk.eu r7 = (ads_mobile_sdk.eu) r7
            ads_mobile_sdk.l41 r7 = r7.p()
            boolean r6 = r7.contains(r6)
            if (r6 == 0) goto Lad
            ads_mobile_sdk.t12 r6 = r0.l
            r6.getClass()
            ku1 r7 = r6.c     // Catch: java.lang.Exception -> L9b
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Exception -> L9b
            r7.getClass()     // Catch: java.lang.Exception -> L9b
            ads_mobile_sdk.w12 r7 = (ads_mobile_sdk.w12) r7     // Catch: java.lang.Exception -> L9b
            ads_mobile_sdk.cm0 r6 = r6.a     // Catch: java.lang.Exception -> L9b
            co4 r6 = r6.r     // Catch: java.lang.Exception -> L9b
            r6.getClass()     // Catch: java.lang.Exception -> L9b
            java.lang.String r0 = "gads:signal:paid_v1_ttl"
            int r1 = defpackage.es0.d     // Catch: java.lang.Exception -> L9b
            gs0 r1 = defpackage.gs0.DAYS     // Catch: java.lang.Exception -> L9b
            r2 = 182(0xb6, float:2.55E-43)
            long r1 = defpackage.as4.G(r2, r1)     // Catch: java.lang.Exception -> L9b
            long r1 = defpackage.es0.e(r1)     // Catch: java.lang.Exception -> L9b
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L9b
            ads_mobile_sdk.ol r2 = ads_mobile_sdk.vl.d     // Catch: java.lang.Exception -> L9b
            java.lang.Object r6 = r6.a(r0, r1, r2)     // Catch: java.lang.Exception -> L9b
            java.lang.Number r6 = (java.lang.Number) r6     // Catch: java.lang.Exception -> L9b
            long r0 = r6.longValue()     // Catch: java.lang.Exception -> L9b
            java.lang.Class<ads_mobile_sdk.w12> r6 = ads_mobile_sdk.w12.class
            monitor-enter(r6)     // Catch: java.lang.Exception -> L9b
            ads_mobile_sdk.dt0 r7 = r7.a(r0)     // Catch: java.lang.Throwable -> L9d
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9d
            ads_mobile_sdk.op0 r6 = new ads_mobile_sdk.op0     // Catch: java.lang.Exception -> L9b
            r6.<init>(r7)     // Catch: java.lang.Exception -> L9b
            return r6
        L9b:
            r6 = move-exception
            goto La0
        L9d:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9d
            throw r7     // Catch: java.lang.Exception -> L9b
        La0:
            java.lang.String r7 = "Exception while getting PAIDV1"
            r0 = 4
            ads_mobile_sdk.r33.a(r7, r6, r0)
            ads_mobile_sdk.jp0 r7 = new ads_mobile_sdk.jp0
            r0 = 6
            r7.<init>(r6, r4, r4, r0)
            return r7
        Lad:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.q(ee0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.r(ee0):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:(4:(1:(1:(5:15|126|16|91|92)(2:20|21))(8:22|123|23|128|86|87|(3:90|91|92)|89))(5:25|140|26|91|92)|130|101|(2:103|(2:105|(2:107|(1:109)(2:112|113))(2:114|115))(2:116|117))(1:118))(7:32|139|33|135|59|60|(2:62|89)(3:63|91|92))|131|82|(5:85|128|86|87|(0))|89) */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ec, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ed, code lost:
    
        r2 = r3;
        r1 = r10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f8 A[Catch: all -> 0x0208, TryCatch #5 {all -> 0x0208, blocks: (B:101:0x01f1, B:103:0x01f8, B:105:0x01ff, B:107:0x0203, B:109:0x0207, B:112:0x020b, B:113:0x0210, B:114:0x0211, B:115:0x0218, B:116:0x0219, B:117:0x0220, B:118:0x0221), top: B:130:0x01f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0221 A[Catch: all -> 0x0208, TRY_LEAVE, TryCatch #5 {all -> 0x0208, blocks: (B:101:0x01f1, B:103:0x01f8, B:105:0x01ff, B:107:0x0203, B:109:0x0207, B:112:0x020b, B:113:0x0210, B:114:0x0211, B:115:0x0218, B:116:0x0219, B:117:0x0220, B:118:0x0221), top: B:130:0x01f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01de  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v15, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(defpackage.ee0 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.s(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.nv
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.nv r0 = (ads_mobile_sdk.nv) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.nv r0 = new ads_mobile_sdk.nv
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            ads_mobile_sdk.cu r5 = r0.b
            ads_mobile_sdk.fw r0 = r0.a
            defpackage.wx4.L(r6)
            goto L4a
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r2
        L30:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.cu r6 = ads_mobile_sdk.cu.API_READ_AMAZON_FIRE_AD_ID
            ads_mobile_sdk.zk1 r1 = r5.A
            r0.a = r5
            r0.b = r6
            r0.e = r3
            java.lang.Object r0 = r1.a(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
        L4a:
            ads_mobile_sdk.eu r6 = (ads_mobile_sdk.eu) r6
            ads_mobile_sdk.l41 r6 = r6.p()
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L6f
            android.content.Context r5 = r0.c
            android.content.ContentResolver r5 = r5.getContentResolver()
            if (r5 != 0) goto L5f
            goto L6f
        L5f:
            java.lang.String r6 = "limit_ad_tracking"
            r0 = 0
            int r5 = android.provider.Settings.Secure.getInt(r5, r6, r0)
            if (r5 != r3) goto L69
            goto L6a
        L69:
            r3 = r0
        L6a:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.t(ee0):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(1:(3:13|40|41)(2:14|15))(8:16|42|17|43|30|31|40|41))(1:21))(3:22|(1:25)|39)|45|26|(6:29|43|30|31|40|41)|39|(2:(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ab, code lost:
    
        r3 = r9;
        r9 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bf, code lost:
    
        if (r3.v(r0) == r6) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r10 instanceof ads_mobile_sdk.pv
            if (r0 == 0) goto L13
            r0 = r10
            ads_mobile_sdk.pv r0 = (ads_mobile_sdk.pv) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.pv r0 = new ads_mobile_sdk.pv
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.d
            int r1 = r0.f
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            lf0 r6 = defpackage.lf0.a
            if (r1 == 0) goto L4d
            if (r1 == r4) goto L42
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2f
            defpackage.wx4.L(r10)
            goto Lc2
        L2f:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r9)
            return r5
        L35:
            yc2 r9 = r0.c
            ads_mobile_sdk.jw r1 = r0.b
            ads_mobile_sdk.fw r3 = r0.a
            defpackage.wx4.L(r10)     // Catch: java.lang.Exception -> L3f
            goto L86
        L3f:
            r9 = move-exception
            goto Lad
        L42:
            ads_mobile_sdk.jw r9 = r0.b
            ads_mobile_sdk.fw r1 = r0.a
            defpackage.wx4.L(r10)
            r8 = r1
            r1 = r9
            r9 = r8
            goto L73
        L4d:
            defpackage.wx4.L(r10)
            cx4 r10 = r9.t
            ads_mobile_sdk.el r10 = (ads_mobile_sdk.el) r10
            java.util.concurrent.atomic.AtomicReference r10 = r10.i
            java.lang.Object r10 = r10.get()
            ads_mobile_sdk.jw r10 = (ads_mobile_sdk.jw) r10
            ads_mobile_sdk.zk1 r1 = r9.A
            ads_mobile_sdk.eu r7 = r10.p()
            r7.getClass()
            r0.a = r9
            r0.b = r10
            r0.f = r4
            java.lang.Object r1 = r1.a(r7, r0)
            if (r1 != r6) goto L72
            goto Lc1
        L72:
            r1 = r10
        L73:
            yc2 r10 = r9.y     // Catch: java.lang.Exception -> Laa
            r0.a = r9     // Catch: java.lang.Exception -> Laa
            r0.b = r1     // Catch: java.lang.Exception -> Laa
            r0.c = r10     // Catch: java.lang.Exception -> Laa
            r0.f = r3     // Catch: java.lang.Exception -> Laa
            java.lang.Object r3 = r10.b(r0)     // Catch: java.lang.Exception -> Laa
            if (r3 != r6) goto L84
            goto Lc1
        L84:
            r3 = r9
            r9 = r10
        L86:
            com.google.gson.a r10 = new com.google.gson.a     // Catch: java.lang.Throwable -> La5
            r10.<init>()     // Catch: java.lang.Throwable -> La5
            java.lang.String r1 = r1.q()     // Catch: java.lang.Throwable -> La5
            java.lang.Class<fq1> r4 = defpackage.fq1.class
            a44 r7 = new a44     // Catch: java.lang.Throwable -> La5
            r7.<init>(r4)     // Catch: java.lang.Throwable -> La5
            java.lang.Object r10 = r10.d(r1, r7)     // Catch: java.lang.Throwable -> La5
            r10.getClass()     // Catch: java.lang.Throwable -> La5
            fq1 r10 = (defpackage.fq1) r10     // Catch: java.lang.Throwable -> La5
            r3.z = r10     // Catch: java.lang.Throwable -> La5
            r9.c(r5)     // Catch: java.lang.Exception -> L3f
            goto Lc2
        La5:
            r10 = move-exception
            r9.c(r5)     // Catch: java.lang.Exception -> L3f
            throw r10     // Catch: java.lang.Exception -> L3f
        Laa:
            r10 = move-exception
            r3 = r9
            r9 = r10
        Lad:
            java.lang.String r10 = "Failed to read the updated in memory consent state"
            r1 = 4
            ads_mobile_sdk.r33.a(r10, r9, r1)
            r0.a = r5
            r0.b = r5
            r0.c = r5
            r0.f = r2
            java.lang.Object r9 = r3.v(r0)
            if (r9 != r6) goto Lc2
        Lc1:
            return r6
        Lc2:
            y44 r9 = defpackage.y44.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.u(ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r7.a(r6, r0) == r5) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ads_mobile_sdk.vv
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.vv r0 = (ads_mobile_sdk.vv) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.vv r0 = new ads_mobile_sdk.vv
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3b
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r7)
            goto L67
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L31:
            yc2 r6 = r0.b
            ads_mobile_sdk.fw r1 = r0.a
            defpackage.wx4.L(r7)
            r7 = r6
            r6 = r1
            goto L4d
        L3b:
            defpackage.wx4.L(r7)
            yc2 r7 = r6.y
            r0.a = r6
            r0.b = r7
            r0.e = r3
            java.lang.Object r1 = r7.b(r0)
            if (r1 != r5) goto L4d
            goto L66
        L4d:
            fq1 r1 = ads_mobile_sdk.fw.Q     // Catch: java.lang.Throwable -> L6a
            r6.z = r1     // Catch: java.lang.Throwable -> L6a
            r7.c(r4)
            ads_mobile_sdk.zk1 r7 = r6.A
            ads_mobile_sdk.eu r6 = r6.c()
            r0.a = r4
            r0.b = r4
            r0.e = r2
            java.lang.Object r6 = r7.a(r6, r0)
            if (r6 != r5) goto L67
        L66:
            return r5
        L67:
            y44 r6 = defpackage.y44.a
            return r6
        L6a:
            r6 = move-exception
            r7.c(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.v(ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0183, code lost:
    
        if (r10.a((ads_mobile_sdk.eu) r9, r0) == r5) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w(defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.w(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(ads_mobile_sdk.fw r4, defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.uu
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.uu r0 = (ads_mobile_sdk.uu) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.uu r0 = new ads_mobile_sdk.uu
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.fw r0 = r0.a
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
            yc2 r5 = r4.y
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            fq1 r4 = r4.z     // Catch: java.lang.Throwable -> L4c
            r5.c(r3)
            return r4
        L4c:
            r4 = move-exception
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.b(ads_mobile_sdk.fw, ee0):java.lang.Object");
    }

    public final String b() {
        this.r.getClass();
        return String.valueOf(new Random().nextInt(Integer.MAX_VALUE));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r7.h(r0) != r6) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.nu
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.nu r0 = (ads_mobile_sdk.nu) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.nu r0 = new ads_mobile_sdk.nu
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.b
            int r1 = r0.d
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            lf0 r6 = defpackage.lf0.a
            if (r1 == 0) goto L40
            if (r1 == r5) goto L3a
            if (r1 == r4) goto L34
            if (r1 != r3) goto L2e
            defpackage.wx4.L(r8)
            goto L64
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r2
        L34:
            ads_mobile_sdk.fw r7 = r0.a
            defpackage.wx4.L(r8)
            goto L59
        L3a:
            ads_mobile_sdk.fw r7 = r0.a
            defpackage.wx4.L(r8)
            goto L4e
        L40:
            defpackage.wx4.L(r8)
            r0.a = r7
            r0.d = r5
            java.lang.Object r8 = r7.j(r0)
            if (r8 != r6) goto L4e
            goto L63
        L4e:
            r0.a = r7
            r0.d = r4
            java.lang.Object r8 = r7.g(r0)
            if (r8 != r6) goto L59
            goto L63
        L59:
            r0.a = r2
            r0.d = r3
            java.lang.Object r7 = r7.h(r0)
            if (r7 != r6) goto L64
        L63:
            return r6
        L64:
            y44 r7 = defpackage.y44.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.i(ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        if (r8 == r5) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object f(ads_mobile_sdk.fw r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof ads_mobile_sdk.dv
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.dv r0 = (ads_mobile_sdk.dv) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.dv r0 = new ads_mobile_sdk.dv
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L39
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r8)
            goto L6c
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r4
        L31:
            ads_mobile_sdk.cu r7 = r0.b
            ads_mobile_sdk.fw r1 = r0.a
            defpackage.wx4.L(r8)
            goto L51
        L39:
            defpackage.wx4.L(r8)
            ads_mobile_sdk.cu r8 = ads_mobile_sdk.cu.API_READ_SESSION_ID
            ads_mobile_sdk.zk1 r1 = r7.A
            r0.a = r7
            r0.b = r8
            r0.e = r3
            java.lang.Object r1 = r1.a(r0)
            if (r1 != r5) goto L4d
            goto L6b
        L4d:
            r6 = r1
            r1 = r7
            r7 = r8
            r8 = r6
        L51:
            ads_mobile_sdk.eu r8 = (ads_mobile_sdk.eu) r8
            ads_mobile_sdk.l41 r8 = r8.p()
            boolean r7 = r8.contains(r7)
            if (r7 == 0) goto L6f
            ads_mobile_sdk.zk1 r7 = r1.E
            r0.a = r4
            r0.b = r4
            r0.e = r2
            java.lang.Object r8 = r7.a(r0)
            if (r8 != r5) goto L6c
        L6b:
            return r5
        L6c:
            java.lang.String r8 = (java.lang.String) r8
            return r8
        L6f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.f(ads_mobile_sdk.fw, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object j(ads_mobile_sdk.fw r4, defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.lv
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.lv r0 = (ads_mobile_sdk.lv) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ads_mobile_sdk.lv r0 = new ads_mobile_sdk.lv
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.a
            int r1 = r0.c
            r2 = 1
            if (r1 == 0) goto L2c
            if (r1 != r2) goto L25
            defpackage.wx4.L(r5)
            goto L3c
        L25:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2c:
            defpackage.wx4.L(r5)
            ads_mobile_sdk.zk1 r4 = r4.A
            r0.c = r2
            java.lang.Object r5 = r4.a(r0)
            lf0 r4 = defpackage.lf0.a
            if (r5 != r4) goto L3c
            return r4
        L3c:
            ads_mobile_sdk.eu r5 = (ads_mobile_sdk.eu) r5
            ads_mobile_sdk.l41 r4 = r5.p()
            ads_mobile_sdk.cu r5 = ads_mobile_sdk.cu.API_READ_TRUSTLESS_TOKEN
            boolean r4 = r4.contains(r5)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.j(ads_mobile_sdk.fw, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.lu
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.lu r0 = (ads_mobile_sdk.lu) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.lu r0 = new ads_mobile_sdk.lu
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.c
            int r1 = r0.e
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L29
            ads_mobile_sdk.cu r5 = r0.b
            ads_mobile_sdk.fw r0 = r0.a
            defpackage.wx4.L(r6)
            goto L4a
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L30:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.cu r6 = ads_mobile_sdk.cu.API_CLEAR_PER_APP_ID_V1
            ads_mobile_sdk.zk1 r1 = r5.A
            r0.a = r5
            r0.b = r6
            r0.e = r2
            java.lang.Object r0 = r1.a(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
        L4a:
            ads_mobile_sdk.eu r6 = (ads_mobile_sdk.eu) r6
            ads_mobile_sdk.l41 r6 = r6.p()
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L5b
            ads_mobile_sdk.t12 r5 = r0.l
            r5.a()
        L5b:
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.g(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object c(ads_mobile_sdk.fw r4, defpackage.ee0 r5) {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.vu
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.vu r0 = (ads_mobile_sdk.vu) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.vu r0 = new ads_mobile_sdk.vu
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.fw r0 = r0.a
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
            yc2 r5 = r4.w
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            android.os.Bundle r4 = r4.x     // Catch: java.lang.Throwable -> L4c
            r5.c(r3)
            return r4
        L4c:
            r4 = move-exception
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.c(ads_mobile_sdk.fw, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        if (r8 != r5) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.qu
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.qu r0 = (ads_mobile_sdk.qu) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.qu r0 = new ads_mobile_sdk.qu
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 2
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L39
            if (r1 == r2) goto L31
            if (r1 != r3) goto L2b
            defpackage.wx4.L(r8)
            goto L80
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r4
        L31:
            ads_mobile_sdk.cu r7 = r0.b
            ads_mobile_sdk.fw r1 = r0.a
            defpackage.wx4.L(r8)
            goto L51
        L39:
            defpackage.wx4.L(r8)
            ads_mobile_sdk.cu r8 = ads_mobile_sdk.cu.API_READ_ADVERTISING_ID
            ads_mobile_sdk.zk1 r1 = r7.A
            r0.a = r7
            r0.b = r8
            r0.e = r2
            java.lang.Object r1 = r1.a(r0)
            if (r1 != r5) goto L4d
            goto L7f
        L4d:
            r6 = r1
            r1 = r7
            r7 = r8
            r8 = r6
        L51:
            ads_mobile_sdk.eu r8 = (ads_mobile_sdk.eu) r8
            ads_mobile_sdk.l41 r8 = r8.p()
            boolean r7 = r8.contains(r7)
            if (r7 == 0) goto L83
            mz4 r7 = r1.j
            android.content.Context r8 = r1.c
            r0.a = r4
            r0.b = r4
            r0.e = r3
            r7.getClass()
            ads_mobile_sdk.op0 r7 = new ads_mobile_sdk.op0     // Catch: java.lang.Exception -> L75
            r7 r8 = defpackage.s7.a(r8)     // Catch: java.lang.Exception -> L75
            r7.<init>(r8)     // Catch: java.lang.Exception -> L75
            r8 = r7
            goto L7d
        L75:
            r7 = move-exception
            ads_mobile_sdk.jp0 r8 = new ads_mobile_sdk.jp0
            java.lang.String r0 = "Exception caught fetching Ad ID"
            r8.<init>(r7, r4, r0, r3)
        L7d:
            if (r8 != r5) goto L80
        L7f:
            return r5
        L80:
            ev4 r8 = (defpackage.ev4) r8
            return r8
        L83:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.k(ee0):java.lang.Object");
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        return k(this, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.mu
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.mu r0 = (ads_mobile_sdk.mu) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.mu r0 = new ads_mobile_sdk.mu
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.c
            int r1 = r0.e
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L29
            ads_mobile_sdk.cu r5 = r0.b
            ads_mobile_sdk.fw r0 = r0.a
            defpackage.wx4.L(r6)
            goto L4a
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L30:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.cu r6 = ads_mobile_sdk.cu.API_CLEAR_PER_APP_ID_V2
            ads_mobile_sdk.zk1 r1 = r5.A
            r0.a = r5
            r0.b = r6
            r0.e = r2
            java.lang.Object r0 = r1.a(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
        L4a:
            ads_mobile_sdk.eu r6 = (ads_mobile_sdk.eu) r6
            ads_mobile_sdk.l41 r6 = r6.p()
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L5b
            ads_mobile_sdk.t12 r5 = r0.l
            r5.b()
        L5b:
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.h(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01d4 A[Catch: all -> 0x01bc, TRY_LEAVE, TryCatch #14 {all -> 0x01bc, blocks: (B:95:0x01a5, B:97:0x01ac, B:99:0x01b3, B:101:0x01b7, B:103:0x01bb, B:106:0x01be, B:107:0x01c3, B:108:0x01c4, B:109:0x01cb, B:110:0x01cc, B:111:0x01d3, B:112:0x01d4), top: B:204:0x01a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01fa A[Catch: all -> 0x020b, TryCatch #6 {all -> 0x020b, blocks: (B:28:0x006f, B:122:0x01f4, B:124:0x01fa, B:129:0x020e, B:131:0x0212), top: B:191:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x020e A[Catch: all -> 0x020b, TryCatch #6 {all -> 0x020b, blocks: (B:28:0x006f, B:122:0x01f4, B:124:0x01fa, B:129:0x020e, B:131:0x0212), top: B:191:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0223 A[PHI: r1 r2 r13
      0x0223: PHI (r1v32 ads_mobile_sdk.p23) = (r1v48 ads_mobile_sdk.p23), (r1v49 ads_mobile_sdk.p23), (r1v50 ads_mobile_sdk.p23), (r1v51 ads_mobile_sdk.p23) binds: [B:130:0x0210, B:132:0x0220, B:125:0x0208, B:23:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x0223: PHI (r2v18 ads_mobile_sdk.fw) = (r2v15 ads_mobile_sdk.fw), (r2v15 ads_mobile_sdk.fw), (r2v15 ads_mobile_sdk.fw), (r2v23 ads_mobile_sdk.fw) binds: [B:130:0x0210, B:132:0x0220, B:125:0x0208, B:23:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x0223: PHI (r13v32 java.io.Closeable) = (r13v51 java.io.Closeable), (r13v52 java.io.Closeable), (r13v53 java.io.Closeable), (r13v54 java.io.Closeable) binds: [B:130:0x0210, B:132:0x0220, B:125:0x0208, B:23:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0272 A[Catch: all -> 0x0282, TryCatch #2 {all -> 0x0282, blocks: (B:159:0x026b, B:161:0x0272, B:163:0x0279, B:165:0x027d, B:167:0x0281, B:170:0x0284, B:171:0x0289, B:172:0x028a, B:173:0x0291, B:174:0x0292, B:175:0x0299, B:176:0x029a), top: B:185:0x026b }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x029a A[Catch: all -> 0x0282, TRY_LEAVE, TryCatch #2 {all -> 0x0282, blocks: (B:159:0x026b, B:161:0x0272, B:163:0x0279, B:165:0x027d, B:167:0x0281, B:170:0x0284, B:171:0x0289, B:172:0x028a, B:173:0x0291, B:174:0x0292, B:175:0x0299, B:176:0x029a), top: B:185:0x026b }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0135 A[Catch: all -> 0x0146, TryCatch #4 {all -> 0x0146, blocks: (B:46:0x00b3, B:59:0x012f, B:61:0x0135, B:66:0x0149, B:68:0x014d), top: B:188:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0149 A[Catch: all -> 0x0146, TryCatch #4 {all -> 0x0146, blocks: (B:46:0x00b3, B:59:0x012f, B:61:0x0135, B:66:0x0149, B:68:0x014d), top: B:188:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015e A[Catch: all -> 0x00a5, PHI: r1 r2 r13
      0x015e: PHI (r1v17 ads_mobile_sdk.p23) = (r1v56 ads_mobile_sdk.p23), (r1v57 ads_mobile_sdk.p23), (r1v58 ads_mobile_sdk.p23), (r1v59 ads_mobile_sdk.p23) binds: [B:67:0x014b, B:69:0x015a, B:62:0x0142, B:41:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x015e: PHI (r2v6 ads_mobile_sdk.fw) = (r2v3 ads_mobile_sdk.fw), (r2v3 ads_mobile_sdk.fw), (r2v3 ads_mobile_sdk.fw), (r2v9 ads_mobile_sdk.fw) binds: [B:67:0x014b, B:69:0x015a, B:62:0x0142, B:41:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x015e: PHI (r13v13 java.io.Closeable) = (r13v60 java.io.Closeable), (r13v61 java.io.Closeable), (r13v62 java.io.Closeable), (r13v63 java.io.Closeable) binds: [B:67:0x014b, B:69:0x015a, B:62:0x0142, B:41:0x00a0] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00a5, blocks: (B:41:0x00a0, B:71:0x015e), top: B:186:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ac A[Catch: all -> 0x01bc, TryCatch #14 {all -> 0x01bc, blocks: (B:95:0x01a5, B:97:0x01ac, B:99:0x01b3, B:101:0x01b7, B:103:0x01bb, B:106:0x01be, B:107:0x01c3, B:108:0x01c4, B:109:0x01cb, B:110:0x01cc, B:111:0x01d3, B:112:0x01d4), top: B:204:0x01a5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.fw r13, defpackage.ee0 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.a(ads_mobile_sdk.fw, ee0):java.lang.Object");
    }

    public static boolean a(Bundle bundle, Bundle bundle2) {
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        Set<String> setKeySet = bundle.keySet();
        Set<String> setKeySet2 = bundle2.keySet();
        setKeySet2.getClass();
        if (!setKeySet.containsAll(setKeySet2)) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle)) {
                if (!a((Bundle) obj, (Bundle) obj2)) {
                    return false;
                }
            } else if (!defpackage.um1.d(obj, obj2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cd, code lost:
    
        if (r0 == r6) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00fb, code lost:
    
        if (r0 == r6) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [ads_mobile_sdk.pu, ee0] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [ads_mobile_sdk.fw] */
    /* JADX WARN: Type inference failed for: r7v0, types: [ads_mobile_sdk.fw] */
    /* JADX WARN: Type inference failed for: r7v10, types: [ads_mobile_sdk.fw] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14, types: [ads_mobile_sdk.fw] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [ads_mobile_sdk.fw] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [yc2] */
    /* JADX WARN: Type inference failed for: r8v14, types: [yc2] */
    /* JADX WARN: Type inference failed for: r8v16, types: [yc2] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v7, types: [yc2] */
    /* JADX WARN: Type inference failed for: r8v8, types: [yc2] */
    /* JADX WARN: Type inference failed for: r8v9, types: [yc2] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.xp1 r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.a(xp1, ee0):java.lang.Object");
    }

    public final void a(Map map, defpackage.xp1 xp1Var, Bundle bundle) {
        try {
            defpackage.fq1 fq1VarO = xp1Var.o();
            defpackage.xp1 xp1VarA = fq1VarO.A("bk");
            String strS = xp1VarA != null ? xp1VarA.s() : null;
            defpackage.xp1 xp1VarA2 = fq1VarO.A("sk");
            String strS2 = xp1VarA2 != null ? xp1VarA2.s() : null;
            defpackage.xp1 xp1VarA3 = fq1VarO.A("type");
            Integer numValueOf = xp1VarA3 != null ? Integer.valueOf(xp1VarA3.e()) : null;
            Object obj = map.get(strS2);
            nw nwVar = nw.STRING;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                if (obj instanceof String) {
                    bundle.putString(strS, (String) obj);
                    return;
                }
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                if (obj instanceof Integer) {
                    bundle.putInt(strS, ((Number) obj).intValue());
                    return;
                } else if (obj instanceof Long) {
                    bundle.putLong(strS, ((Number) obj).longValue());
                    return;
                } else {
                    if (obj instanceof Float) {
                        bundle.putFloat(strS, ((Number) obj).floatValue());
                        return;
                    }
                    return;
                }
            }
            if (numValueOf != null && numValueOf.intValue() == 2 && (obj instanceof Boolean)) {
                bundle.putBoolean(strS, ((Boolean) obj).booleanValue());
            }
        } catch (IllegalStateException e) {
            ((w23) this.f).a("JSON shared preference consent key object parsing failure", e);
        } catch (NumberFormatException e2) {
            ((w23) this.f).a("JSON shared preference consent key object parsing failure", e2);
        } catch (UnsupportedOperationException e3) {
            ((w23) this.f).a("JSON shared preference consent key object parsing failure", e3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        if (r9 == r5) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.fw r7, boolean r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof ads_mobile_sdk.ev
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.ev r0 = (ads_mobile_sdk.ev) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.ev r0 = new ads_mobile_sdk.ev
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.d
            int r1 = r0.f
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3b
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r9)
            goto L73
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r4
        L31:
            boolean r8 = r0.c
            ads_mobile_sdk.cu r7 = r0.b
            ads_mobile_sdk.fw r1 = r0.a
            defpackage.wx4.L(r9)
            goto L55
        L3b:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.cu r9 = ads_mobile_sdk.cu.API_GET_TOPICS
            ads_mobile_sdk.zk1 r1 = r7.A
            r0.a = r7
            r0.b = r9
            r0.c = r8
            r0.f = r3
            java.lang.Object r1 = r1.a(r0)
            if (r1 != r5) goto L51
            goto L72
        L51:
            r6 = r1
            r1 = r7
            r7 = r9
            r9 = r6
        L55:
            ads_mobile_sdk.eu r9 = (ads_mobile_sdk.eu) r9
            ads_mobile_sdk.l41 r9 = r9.p()
            boolean r7 = r9.contains(r7)
            if (r7 == 0) goto L76
            ads_mobile_sdk.e23 r7 = r1.m
            r0.a = r4
            r0.b = r4
            r0.f = r2
            r7.getClass()
            java.lang.Object r9 = ads_mobile_sdk.e23.a(r7, r8, r0)
            if (r9 != r5) goto L73
        L72:
            return r5
        L73:
            ev4 r9 = (defpackage.ev4) r9
            return r9
        L76:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.a(ads_mobile_sdk.fw, boolean, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.Exception r5, defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.jv
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.jv r0 = (ads_mobile_sdk.jv) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.jv r0 = new ads_mobile_sdk.jv
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.b
            int r1 = r0.d
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            java.lang.Exception r5 = r0.a
            defpackage.wx4.L(r6)
            goto L42
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.eu r6 = r4.c()
            r0.a = r5
            r0.d = r2
            java.lang.Object r4 = r4.a(r6, r0)
            lf0 r6 = defpackage.lf0.a
            if (r4 != r6) goto L42
            return r6
        L42:
            r5.getClass()
            ads_mobile_sdk.p23 r4 = ads_mobile_sdk.c33.a()
            ads_mobile_sdk.h32 r6 = r4.e()
            r0 = 0
            r6.m = r0
            r4.a(r5)
            y44 r4 = defpackage.y44.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.a(java.lang.Exception, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.ip0 r5, defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.kv
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.kv r0 = (ads_mobile_sdk.kv) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.kv r0 = new ads_mobile_sdk.kv
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.b
            int r1 = r0.d
            y44 r2 = defpackage.y44.a
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L29
            ads_mobile_sdk.ip0 r5 = r0.a
            defpackage.wx4.L(r6)
            goto L52
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L30:
            defpackage.wx4.L(r6)
            boolean r6 = r5 instanceof ads_mobile_sdk.jp0
            if (r6 == 0) goto L41
            r6 = r5
            ads_mobile_sdk.jp0 r6 = (ads_mobile_sdk.jp0) r6
            java.lang.Throwable r6 = r6.c
            boolean r6 = r6 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L41
            return r2
        L41:
            ads_mobile_sdk.eu r6 = r4.c()
            r0.a = r5
            r0.d = r3
            java.lang.Object r4 = r4.a(r6, r0)
            lf0 r6 = defpackage.lf0.a
            if (r4 != r6) goto L52
            return r6
        L52:
            r4 = 0
            ads_mobile_sdk.r33.a(r5, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.a(ads_mobile_sdk.ip0, ee0):java.lang.Object");
    }

    public static Object a(fw fwVar, boolean z, defpackage.ee0 ee0Var, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        fwVar.getClass();
        return b(fwVar, z, true, ee0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0084, code lost:
    
        if (r10 == r5) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.fw r7, android.net.Uri r8, android.view.InputEvent r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof ads_mobile_sdk.uv
            if (r0 == 0) goto L13
            r0 = r10
            ads_mobile_sdk.uv r0 = (ads_mobile_sdk.uv) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ads_mobile_sdk.uv r0 = new ads_mobile_sdk.uv
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.e
            int r1 = r0.g
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L40
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r10)
            goto L87
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r4
        L31:
            ads_mobile_sdk.cu r7 = r0.d
            java.lang.Object r8 = r0.c
            r9 = r8
            android.view.InputEvent r9 = (android.view.InputEvent) r9
            android.net.Uri r8 = r0.b
            ads_mobile_sdk.fw r1 = r0.a
            defpackage.wx4.L(r10)
            goto L5c
        L40:
            defpackage.wx4.L(r10)
            ads_mobile_sdk.cu r10 = ads_mobile_sdk.cu.API_ATTRIBUTION_REPORTING
            ads_mobile_sdk.zk1 r1 = r7.A
            r0.a = r7
            r0.b = r8
            r0.c = r9
            r0.d = r10
            r0.g = r3
            java.lang.Object r1 = r1.a(r0)
            if (r1 != r5) goto L58
            goto L86
        L58:
            r6 = r1
            r1 = r7
            r7 = r10
            r10 = r6
        L5c:
            ads_mobile_sdk.eu r10 = (ads_mobile_sdk.eu) r10
            ads_mobile_sdk.l41 r10 = r10.p()
            boolean r7 = r10.contains(r7)
            if (r7 == 0) goto L8a
            ads_mobile_sdk.bi r7 = r1.n
            r0.a = r4
            r0.b = r4
            r0.c = r4
            r0.d = r4
            r0.g = r2
            kf0 r10 = r7.b
            ads_mobile_sdk.ai r1 = new ads_mobile_sdk.ai
            r1.<init>(r7, r8, r9, r4)
            r7 = 3
            an0 r7 = defpackage.mk5.i(r10, r4, r1, r7)
            java.lang.Object r10 = r7.s(r0)
            if (r10 != r5) goto L87
        L86:
            return r5
        L87:
            ev4 r10 = (defpackage.ev4) r10
            return r10
        L8a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.a(ads_mobile_sdk.fw, android.net.Uri, android.view.InputEvent, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.eu r14, defpackage.ee0 r15) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = r15 instanceof ads_mobile_sdk.aw
            if (r0 == 0) goto L13
            r0 = r15
            ads_mobile_sdk.aw r0 = (ads_mobile_sdk.aw) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.aw r0 = new ads_mobile_sdk.aw
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.b
            int r1 = r0.d
            y44 r2 = defpackage.y44.a
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            lf0 r8 = defpackage.lf0.a
            if (r1 == 0) goto L49
            if (r1 == r7) goto L43
            if (r1 == r6) goto L3f
            if (r1 == r5) goto L39
            if (r1 != r4) goto L33
            defpackage.wx4.L(r15)
            goto L73
        L33:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r13)
            return r3
        L39:
            ads_mobile_sdk.fw r13 = r0.a
            defpackage.wx4.L(r15)
            goto L68
        L3f:
            defpackage.wx4.L(r15)
            goto L90
        L43:
            ads_mobile_sdk.fw r13 = r0.a
            defpackage.wx4.L(r15)
            goto L81
        L49:
            defpackage.wx4.L(r15)
            ads_mobile_sdk.cm0 r15 = r13.h
            boolean r1 = r15.v
            if (r1 != 0) goto L74
            double r9 = r15.w
            r11 = 0
            int r15 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r15 <= 0) goto L5b
            goto L74
        L5b:
            ads_mobile_sdk.zk1 r15 = r13.A
            r0.a = r13
            r0.d = r5
            java.lang.Object r14 = r15.a(r14, r0)
            if (r14 != r8) goto L68
            goto L8f
        L68:
            r0.a = r3
            r0.d = r4
            java.lang.Object r13 = r13.i(r0)
            if (r13 != r8) goto L73
            goto L8f
        L73:
            return r2
        L74:
            ads_mobile_sdk.zk1 r15 = r13.A
            r0.a = r13
            r0.d = r7
            java.lang.Object r14 = r15.a(r14, r0)
            if (r14 != r8) goto L81
            goto L8f
        L81:
            r0.a = r3
            r0.d = r6
            r13.getClass()
            r14 = 0
            java.lang.Object r13 = b(r13, r7, r14, r0)
            if (r13 != r8) goto L90
        L8f:
            return r8
        L90:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.a(ads_mobile_sdk.eu, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ads_mobile_sdk.bw
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.bw r0 = (ads_mobile_sdk.bw) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.bw r0 = new ads_mobile_sdk.bw
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.d
            int r1 = r0.f
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2b
            ads_mobile_sdk.cu r5 = r0.c
            java.lang.String r6 = r0.b
            ads_mobile_sdk.fw r0 = r0.a
            defpackage.wx4.L(r7)
            goto L4e
        L2b:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L32:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.cu r7 = ads_mobile_sdk.cu.API_SET_WEBVIEW_COOKIE
            ads_mobile_sdk.zk1 r1 = r5.A
            r0.a = r5
            r0.b = r6
            r0.c = r7
            r0.f = r2
            java.lang.Object r0 = r1.a(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r4 = r0
            r0 = r5
            r5 = r7
            r7 = r4
        L4e:
            ads_mobile_sdk.eu r7 = (ads_mobile_sdk.eu) r7
            ads_mobile_sdk.l41 r7 = r7.p()
            boolean r5 = r7.contains(r5)
            if (r5 == 0) goto L67
            android.webkit.CookieManager r5 = r0.C
            if (r5 == 0) goto L67
            ads_mobile_sdk.cm0 r7 = r0.h
            java.lang.String r7 = r7.p0()
            r5.setCookie(r7, r6)
        L67:
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.a(java.lang.String, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02c8 A[PHI: r1
      0x02c8: PHI (r1v34 ads_mobile_sdk.fw) = (r1v26 ads_mobile_sdk.fw), (r1v31 ads_mobile_sdk.fw), (r1v32 ads_mobile_sdk.fw), (r1v36 ads_mobile_sdk.fw) binds: [B:134:0x02c7, B:132:0x02c4, B:128:0x02b3, B:15:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.fw r18, boolean r19, boolean r20, defpackage.ee0 r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fw.a(ads_mobile_sdk.fw, boolean, boolean, ee0):java.lang.Object");
    }
}
