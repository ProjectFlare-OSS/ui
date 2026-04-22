package ads_mobile_sdk;

import android.util.Base64;
import defpackage.bd4;
import defpackage.bs3;
import defpackage.cw0;
import defpackage.ed4;
import defpackage.gd4;
import defpackage.gm4;
import defpackage.hs4;
import defpackage.i04;
import defpackage.sp3;
import defpackage.vw4;
import defpackage.yc2;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rp extends hs4 {
    public final defpackage.kf0 c;
    public final vw4 d;
    public final kk2 e;
    public final cm0 f;
    public final dr0 g;
    public final yc2 h;
    public defpackage.ym0 i;
    public jp j;
    public defpackage.ep1 k;

    public rp(defpackage.kf0 kf0Var, vw4 vw4Var, kk2 kk2Var, cm0 cm0Var, dr0 dr0Var) {
        kf0Var.getClass();
        vw4Var.getClass();
        kk2Var.getClass();
        cm0Var.getClass();
        dr0Var.getClass();
        this.c = kf0Var;
        this.d = vw4Var;
        this.e = kk2Var;
        this.f = cm0Var;
        this.g = dr0Var;
        this.h = defpackage.ll0.a();
    }

    public static final jp a(rp rpVar) {
        kk2 kk2Var = rpVar.e;
        iq0 iq0Var = iq0.CUI_NAME_GET_WEBVIEW_VARIATIONS;
        e33 e33Var = new e33(new qd2(), new e91(), new eg2(), new o6());
        p23 p23Var = c33.b().a;
        cw0 cw0Var = cw0.a;
        if (p23Var == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
            try {
                try {
                    rpVar.d.getClass();
                    WeakHashMap weakHashMap = bd4.a;
                    if (!ed4.e.b()) {
                        throw ed4.a();
                    }
                    String variationsHeader = gd4.a.getStatics().getVariationsHeader();
                    variationsHeader.getClass();
                    if (bs3.U(variationsHeader)) {
                        sp3 sp3Var = fp0.a;
                        fp0.a(kp.a);
                        defpackage.t83.g(o82VarA, null);
                        return null;
                    }
                    try {
                        ip ipVarA = ip.a(Base64.decode(variationsHeader, 0));
                        cm0 cm0Var = rpVar.f;
                        cm0Var.getClass();
                        rq rqVarA = ((Boolean) cm0Var.a("gads:parse_chrome_variations_client_header", Boolean.TRUE, vl.b)).booleanValue() ? rq.a(Base64.decode(variationsHeader, 2), oh0.b()) : null;
                        ipVarA.getClass();
                        jp jpVar = new jp(variationsHeader, ipVarA, rqVarA);
                        sp3 sp3Var2 = fp0.a;
                        fp0.a(new lp(jpVar));
                        rpVar.j = jpVar;
                        defpackage.t83.g(o82VarA, null);
                        return jpVar;
                    } catch (Throwable th) {
                        p23 p23VarA = c33.a();
                        p23VarA.e().m = false;
                        p23VarA.a(th);
                        defpackage.t83.g(o82VarA, null);
                    }
                } catch (Exception e) {
                    p23 p23VarA2 = c33.a();
                    p23VarA2.e().m = false;
                    p23VarA2.a(e);
                    defpackage.t83.g(o82VarA, null);
                }
            } catch (Throwable th2) {
                try {
                    o82VarA.b(th2);
                    if (th2 instanceof gm4) {
                        throw th2;
                    }
                    o82VarA.a(th2);
                    if (th2 instanceof i04) {
                        throw new xq0(th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new vo0(th2);
                    }
                    if (th2 instanceof tp0) {
                        throw th2;
                    }
                    throw new bp0(th2);
                } finally {
                }
            }
        } else {
            p23 p23VarA3 = c33.a(iq0Var, cw0Var, true);
            try {
                try {
                    rpVar.d.getClass();
                    WeakHashMap weakHashMap2 = bd4.a;
                    if (!ed4.e.b()) {
                        throw ed4.a();
                    }
                    String variationsHeader2 = gd4.a.getStatics().getVariationsHeader();
                    variationsHeader2.getClass();
                    if (bs3.U(variationsHeader2)) {
                        sp3 sp3Var3 = fp0.a;
                        fp0.a(kp.a);
                        defpackage.t83.g(p23VarA3, null);
                        return null;
                    }
                    try {
                        ip ipVarA2 = ip.a(Base64.decode(variationsHeader2, 0));
                        cm0 cm0Var2 = rpVar.f;
                        cm0Var2.getClass();
                        rq rqVarA2 = ((Boolean) cm0Var2.a("gads:parse_chrome_variations_client_header", Boolean.TRUE, vl.b)).booleanValue() ? rq.a(Base64.decode(variationsHeader2, 2), oh0.b()) : null;
                        ipVarA2.getClass();
                        jp jpVar2 = new jp(variationsHeader2, ipVarA2, rqVarA2);
                        sp3 sp3Var4 = fp0.a;
                        fp0.a(new lp(jpVar2));
                        rpVar.j = jpVar2;
                        defpackage.t83.g(p23VarA3, null);
                        return jpVar2;
                    } catch (Throwable th3) {
                        p23 p23VarA4 = c33.a();
                        p23VarA4.e().m = false;
                        p23VarA4.a(th3);
                        defpackage.t83.g(p23VarA3, null);
                    }
                } catch (Exception e2) {
                    p23 p23VarA5 = c33.a();
                    p23VarA5.e().m = false;
                    p23VarA5.a(e2);
                    defpackage.t83.g(p23VarA3, null);
                }
            } catch (Throwable th4) {
                try {
                    p23VarA3.b(th4);
                    if (th4 instanceof gm4) {
                        throw th4;
                    }
                    p23VarA3.a(th4);
                    if (th4 instanceof i04) {
                        throw new xq0(th4);
                    }
                    if (th4 instanceof CancellationException) {
                        throw new vo0(th4);
                    }
                    if (th4 instanceof tp0) {
                        throw th4;
                    }
                    throw new bp0(th4);
                } finally {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(ads_mobile_sdk.rp r5, defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof ads_mobile_sdk.qp
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.qp r0 = (ads_mobile_sdk.qp) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ads_mobile_sdk.qp r0 = new ads_mobile_sdk.qp
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.a
            int r1 = r0.c
            r2 = 1
            if (r1 == 0) goto L2c
            if (r1 != r2) goto L25
            defpackage.wx4.L(r6)
            goto L51
        L25:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L2c:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.cm0 r6 = r5.f
            r6.getClass()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            ads_mobile_sdk.fl r3 = ads_mobile_sdk.vl.b
            java.lang.String r4 = "gads:chrome_variations_initialization_task_enabled"
            java.lang.Object r6 = r6.a(r4, r1, r3)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L51
            r0.c = r2
            java.lang.Object r5 = a(r5, r0)
            lf0 r6 = defpackage.lf0.a
            if (r5 != r6) goto L51
            return r6
        L51:
            ads_mobile_sdk.op0 r5 = new ads_mobile_sdk.op0
            y44 r6 = defpackage.y44.a
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.rp.b(ads_mobile_sdk.rp, ee0):java.lang.Object");
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        return b(this, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map a(android.net.Uri r6) {
        /*
            r5 = this;
            r6.getClass()
            ads_mobile_sdk.cm0 r0 = r5.f
            r0.getClass()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            ads_mobile_sdk.fl r2 = ads_mobile_sdk.vl.b
            java.lang.String r3 = "gads:parse_chrome_variations_client_header"
            java.lang.Object r0 = r0.a(r3, r1, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 != 0) goto L1d
            goto Lb3
        L1d:
            ads_mobile_sdk.dr0 r0 = r5.g
            boolean r0 = r0.c(r6)
            if (r0 != 0) goto L83
            ads_mobile_sdk.dr0 r0 = r5.g
            boolean r0 = r0.a(r6)
            if (r0 != 0) goto L83
            ads_mobile_sdk.dr0 r0 = r5.g
            r0.getClass()
            boolean r2 = r0.b(r6)
            if (r2 == 0) goto Lb3
            java.lang.String r6 = r6.toString()
            ads_mobile_sdk.cm0 r0 = r0.c
            r0.getClass()
            java.lang.String r2 = "^[^?]*(/mads/gma|/gampad/ads|/pagead/ads).*"
            java.util.List r2 = defpackage.ei4.r(r2)
            ads_mobile_sdk.nl r3 = ads_mobile_sdk.vl.g
            java.lang.String r4 = "gads:ad_request_url_pattern_match"
            java.lang.Object r0 = r0.a(r4, r2, r3)
            java.util.List r0 = (java.util.List) r0
            boolean r2 = r0 instanceof java.util.Collection
            if (r2 == 0) goto L5c
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L5c
            goto Lb3
        L5c:
            java.util.Iterator r0 = r0.iterator()
        L60:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lb3
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            r2.getClass()
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            r2.getClass()
            r6.getClass()
            java.util.regex.Matcher r2 = r2.matcher(r6)
            boolean r2 = r2.find()
            if (r2 == 0) goto L60
        L83:
            ads_mobile_sdk.jp r6 = r5.j
            if (r6 != 0) goto L92
            kf0 r0 = r5.c
            ads_mobile_sdk.pp r2 = new ads_mobile_sdk.pp
            r2.<init>(r5, r1)
            r3 = 3
            defpackage.mk5.T(r0, r1, r2, r3)
        L92:
            if (r6 == 0) goto Lb3
            java.lang.String r6 = r6.a()
            if (r6 == 0) goto Lb3
            ads_mobile_sdk.cm0 r5 = r5.f
            r5.getClass()
            ads_mobile_sdk.tl r0 = ads_mobile_sdk.vl.o
            java.lang.String r1 = "gads:client_data_header"
            java.lang.String r2 = "x-client-data"
            java.lang.Object r5 = r5.a(r1, r2, r0)
            java.lang.String r5 = (java.lang.String) r5
            java.util.Map r5 = java.util.Collections.singletonMap(r5, r6)
            r5.getClass()
            return r5
        Lb3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.rp.a(android.net.Uri):java.util.Map");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.rp r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof ads_mobile_sdk.mp
            if (r0 == 0) goto L13
            r0 = r10
            ads_mobile_sdk.mp r0 = (ads_mobile_sdk.mp) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.mp r0 = new ads_mobile_sdk.mp
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3b
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r10)
            return r10
        L2b:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r9)
            return r4
        L31:
            yc2 r9 = r0.b
            ads_mobile_sdk.rp r1 = r0.a
            defpackage.wx4.L(r10)
            r10 = r9
            r9 = r1
            goto L5b
        L3b:
            defpackage.wx4.L(r10)
            vw4 r10 = r9.d
            r10.getClass()
            java.lang.String r10 = "GET_VARIATIONS_HEADER"
            boolean r10 = defpackage.y25.u(r10)
            if (r10 != 0) goto L4c
            return r4
        L4c:
            yc2 r10 = r9.h
            r0.a = r9
            r0.b = r10
            r0.e = r3
            java.lang.Object r1 = r10.b(r0)
            if (r1 != r5) goto L5b
            goto Lbc
        L5b:
            ads_mobile_sdk.jp r1 = r9.j     // Catch: java.lang.Throwable -> L64
            if (r1 == 0) goto L66
            q70 r9 = defpackage.vl5.a(r1)     // Catch: java.lang.Throwable -> L64
            goto Lad
        L64:
            r9 = move-exception
            goto Lbe
        L66:
            ym0 r1 = r9.i     // Catch: java.lang.Throwable -> L64
            if (r1 == 0) goto L6c
        L6a:
            r9 = r1
            goto Lad
        L6c:
            kf0 r1 = r9.c     // Catch: java.lang.Throwable -> L64
            ads_mobile_sdk.op r3 = new ads_mobile_sdk.op     // Catch: java.lang.Throwable -> L64
            r3.<init>(r9, r4)     // Catch: java.lang.Throwable -> L64
            zv0 r6 = defpackage.zv0.a     // Catch: java.lang.Throwable -> L64
            r1.getClass()     // Catch: java.lang.Throwable -> L64
            ads_mobile_sdk.p33 r7 = new ads_mobile_sdk.p33     // Catch: java.lang.Throwable -> L64
            r7.<init>(r3, r4)     // Catch: java.lang.Throwable -> L64
            an0 r1 = defpackage.mk5.i(r1, r6, r7, r2)     // Catch: java.lang.Throwable -> L64
            r9.i = r1     // Catch: java.lang.Throwable -> L64
            ads_mobile_sdk.cm0 r3 = r9.f     // Catch: java.lang.Throwable -> L64
            r3.getClass()     // Catch: java.lang.Throwable -> L64
            java.lang.String r6 = "gads:chrome_variations_refresh_enabled"
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L64
            ads_mobile_sdk.fl r8 = ads_mobile_sdk.vl.b     // Catch: java.lang.Throwable -> L64
            java.lang.Object r3 = r3.a(r6, r7, r8)     // Catch: java.lang.Throwable -> L64
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L64
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> L64
            if (r3 == 0) goto L6a
            ep1 r3 = r9.k     // Catch: java.lang.Throwable -> L64
            if (r3 != 0) goto L6a
            kf0 r3 = r9.c     // Catch: java.lang.Throwable -> L64
            ads_mobile_sdk.np r6 = new ads_mobile_sdk.np     // Catch: java.lang.Throwable -> L64
            r6.<init>(r9, r4)     // Catch: java.lang.Throwable -> L64
            r7 = 3
            nq3 r3 = defpackage.mk5.T(r3, r4, r6, r7)     // Catch: java.lang.Throwable -> L64
            r9.k = r3     // Catch: java.lang.Throwable -> L64
            goto L6a
        Lad:
            r10.c(r4)
            r0.a = r4
            r0.b = r4
            r0.e = r2
            java.lang.Object r9 = r9.d(r0)
            if (r9 != r5) goto Lbd
        Lbc:
            return r5
        Lbd:
            return r9
        Lbe:
            r10.c(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.rp.a(ads_mobile_sdk.rp, ee0):java.lang.Object");
    }
}
