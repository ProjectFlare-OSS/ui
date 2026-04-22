package ads_mobile_sdk;

import defpackage.xk4;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bn1 extends lz0 {
    public final xk4 c;
    public final yc2 d;
    public sm1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn1(xk4 xk4Var) {
        super(iq0.CUI_NAME_SDKINIT_INIT_NATIVE_AD_SETTINGS, false);
        xk4Var.getClass();
        this.c = xk4Var;
        this.d = defpackage.ll0.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r7, defpackage.ee0 r8, boolean r9) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.zm1
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.zm1 r0 = (ads_mobile_sdk.zm1) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.zm1 r0 = new ads_mobile_sdk.zm1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.d
            int r1 = r0.f
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3d
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            yc2 r6 = r0.c
            ads_mobile_sdk.sm1 r7 = r0.b
            ads_mobile_sdk.bn1 r9 = r0.a
            defpackage.wx4.L(r8)
            goto L6e
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L37:
            ads_mobile_sdk.bn1 r6 = r0.a
            defpackage.wx4.L(r8)
            goto L58
        L3d:
            defpackage.wx4.L(r8)
            xk4 r8 = r6.c
            java.lang.Object r8 = r8.get()
            kk0 r8 = (defpackage.kk0) r8
            ads_mobile_sdk.an1 r1 = new ads_mobile_sdk.an1
            r1.<init>(r7, r4, r9)
            r0.a = r6
            r0.f = r3
            java.lang.Object r8 = r8.a(r1, r0)
            if (r8 != r5) goto L58
            goto L6b
        L58:
            r7 = r8
            ads_mobile_sdk.sm1 r7 = (ads_mobile_sdk.sm1) r7
            yc2 r8 = r6.d
            r0.a = r6
            r0.b = r7
            r0.c = r8
            r0.f = r2
            java.lang.Object r9 = r8.b(r0)
            if (r9 != r5) goto L6c
        L6b:
            return r5
        L6c:
            r9 = r6
            r6 = r8
        L6e:
            r9.e = r7     // Catch: java.lang.Throwable -> L76
            y44 r7 = defpackage.y44.a     // Catch: java.lang.Throwable -> L76
            r6.c(r4)
            return r7
        L76:
            r7 = move-exception
            r6.c(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bn1.a(java.lang.String, ee0, boolean):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007b A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:27:0x0077, B:29:0x007b, B:30:0x0082), top: B:39:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.lz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.wm1
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.wm1 r0 = (ads_mobile_sdk.wm1) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.wm1 r0 = new ads_mobile_sdk.wm1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L49
            if (r1 == r3) goto L3b
            if (r1 != r2) goto L35
            java.lang.Object r7 = r0.b
            ads_mobile_sdk.bn1 r7 = (ads_mobile_sdk.bn1) r7
            java.lang.Object r0 = r0.a
            yc2 r0 = (defpackage.yc2) r0
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L33
            goto L77
        L33:
            r7 = move-exception
            goto L8f
        L35:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r4
        L3b:
            java.lang.Object r7 = r0.b
            yc2 r7 = (defpackage.yc2) r7
            java.lang.Object r1 = r0.a
            ads_mobile_sdk.bn1 r1 = (ads_mobile_sdk.bn1) r1
            defpackage.wx4.L(r8)
            r8 = r7
            r7 = r1
            goto L5b
        L49:
            defpackage.wx4.L(r8)
            yc2 r8 = r7.d
            r0.a = r7
            r0.b = r8
            r0.e = r3
            java.lang.Object r1 = r8.b(r0)
            if (r1 != r5) goto L5b
            goto L73
        L5b:
            xk4 r1 = r7.c     // Catch: java.lang.Throwable -> L91
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L91
            kk0 r1 = (defpackage.kk0) r1     // Catch: java.lang.Throwable -> L91
            i31 r1 = r1.getData()     // Catch: java.lang.Throwable -> L91
            r0.a = r8     // Catch: java.lang.Throwable -> L91
            r0.b = r7     // Catch: java.lang.Throwable -> L91
            r0.e = r2     // Catch: java.lang.Throwable -> L91
            java.lang.Object r0 = defpackage.ow.r(r1, r0)     // Catch: java.lang.Throwable -> L91
            if (r0 != r5) goto L74
        L73:
            return r5
        L74:
            r6 = r0
            r0 = r8
            r8 = r6
        L77:
            ads_mobile_sdk.sm1 r8 = (ads_mobile_sdk.sm1) r8     // Catch: java.lang.Throwable -> L33
            if (r8 != 0) goto L82
            ads_mobile_sdk.sm1 r8 = ads_mobile_sdk.sm1.q()     // Catch: java.lang.Throwable -> L33
            r8.getClass()     // Catch: java.lang.Throwable -> L33
        L82:
            r7.e = r8     // Catch: java.lang.Throwable -> L33
            y44 r7 = defpackage.y44.a     // Catch: java.lang.Throwable -> L33
            r0.c(r4)
            ads_mobile_sdk.op0 r8 = new ads_mobile_sdk.op0
            r8.<init>(r7)
            return r8
        L8f:
            r8 = r0
            goto L92
        L91:
            r7 = move-exception
        L92:
            r8.c(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bn1.e(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ads_mobile_sdk.tm1
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.tm1 r0 = (ads_mobile_sdk.tm1) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ads_mobile_sdk.tm1 r0 = new ads_mobile_sdk.tm1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.a
            int r1 = r0.c
            r2 = 1
            if (r1 == 0) goto L2c
            if (r1 != r2) goto L25
            defpackage.wx4.L(r5)
            goto L3a
        L25:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2c:
            defpackage.wx4.L(r5)
            r0.c = r2
            java.lang.Object r5 = r4.g(r0)
            lf0 r4 = defpackage.lf0.a
            if (r5 != r4) goto L3a
            return r4
        L3a:
            ads_mobile_sdk.sm1 r5 = (ads_mobile_sdk.sm1) r5
            long r4 = r5.p()
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bn1.f(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ads_mobile_sdk.um1
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.um1 r0 = (ads_mobile_sdk.um1) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.um1 r0 = new ads_mobile_sdk.um1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.bn1 r0 = r0.a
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
            yc2 r5 = r4.d
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            ads_mobile_sdk.sm1 r4 = r4.e     // Catch: java.lang.Throwable -> L54
            if (r4 == 0) goto L4e
            r5.c(r3)
            return r4
        L4e:
            java.lang.String r4 = "nativeAdSettings"
            defpackage.um1.w(r4)     // Catch: java.lang.Throwable -> L54
            throw r3     // Catch: java.lang.Throwable -> L54
        L54:
            r4 = move-exception
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bn1.g(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r5, defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.vm1
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.vm1 r0 = (ads_mobile_sdk.vm1) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.vm1 r0 = new ads_mobile_sdk.vm1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.b
            int r1 = r0.d
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            java.lang.String r5 = r0.a
            defpackage.wx4.L(r6)
            goto L3e
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.wx4.L(r6)
            r0.a = r5
            r0.d = r2
            java.lang.Object r6 = r4.g(r0)
            lf0 r4 = defpackage.lf0.a
            if (r6 != r4) goto L3e
            return r4
        L3e:
            ads_mobile_sdk.sm1 r6 = (ads_mobile_sdk.sm1) r6
            java.util.Map r4 = r6.o()
            java.lang.Object r4 = r4.get(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bn1.a(java.lang.String, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(long r8, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r10 instanceof ads_mobile_sdk.xm1
            if (r0 == 0) goto L13
            r0 = r10
            ads_mobile_sdk.xm1 r0 = (ads_mobile_sdk.xm1) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.xm1 r0 = new ads_mobile_sdk.xm1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.d
            int r1 = r0.f
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3d
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            yc2 r7 = r0.c
            ads_mobile_sdk.sm1 r8 = r0.b
            ads_mobile_sdk.bn1 r9 = r0.a
            defpackage.wx4.L(r10)
            goto L6f
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r4
        L37:
            ads_mobile_sdk.bn1 r7 = r0.a
            defpackage.wx4.L(r10)
            goto L58
        L3d:
            defpackage.wx4.L(r10)
            xk4 r10 = r7.c
            java.lang.Object r10 = r10.get()
            kk0 r10 = (defpackage.kk0) r10
            ads_mobile_sdk.ym1 r1 = new ads_mobile_sdk.ym1
            r1.<init>(r8, r4)
            r0.a = r7
            r0.f = r3
            java.lang.Object r10 = r10.a(r1, r0)
            if (r10 != r5) goto L58
            goto L6b
        L58:
            r8 = r10
            ads_mobile_sdk.sm1 r8 = (ads_mobile_sdk.sm1) r8
            yc2 r9 = r7.d
            r0.a = r7
            r0.b = r8
            r0.c = r9
            r0.f = r2
            java.lang.Object r10 = r9.b(r0)
            if (r10 != r5) goto L6c
        L6b:
            return r5
        L6c:
            r6 = r9
            r9 = r7
            r7 = r6
        L6f:
            r9.e = r8     // Catch: java.lang.Throwable -> L77
            y44 r8 = defpackage.y44.a     // Catch: java.lang.Throwable -> L77
            r7.c(r4)
            return r8
        L77:
            r8 = move-exception
            r7.c(r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bn1.e(long, ee0):java.lang.Object");
    }
}
