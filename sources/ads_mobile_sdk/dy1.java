package ads_mobile_sdk;

import android.view.View;
import android.view.ViewGroup;
import defpackage.ow4;
import defpackage.xq4;
import defpackage.yc2;
import defpackage.ye0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dy1 extends am implements ow4 {
    public final defpackage.kf0 c;
    public final h1 d;
    public final ex1 e;
    public final ss0 f;
    public final qy1 g;
    public final yc2 h;
    public xq4 i;
    public final List j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy1(ye0 ye0Var, defpackage.kf0 kf0Var, h1 h1Var, ex1 ex1Var, ss0 ss0Var, qy1 qy1Var, cm0 cm0Var) {
        super(cm0Var, ye0Var);
        ye0Var.getClass();
        kf0Var.getClass();
        h1Var.getClass();
        ex1Var.getClass();
        ss0Var.getClass();
        qy1Var.getClass();
        cm0Var.getClass();
        this.c = kf0Var;
        this.d = h1Var;
        this.e = ex1Var;
        this.f = ss0Var;
        this.g = qy1Var;
        this.h = defpackage.ll0.a();
        this.j = Collections.synchronizedList(new ArrayList());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.dy1 r6, android.view.View r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof ads_mobile_sdk.by1
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.by1 r0 = (ads_mobile_sdk.by1) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.by1 r0 = new ads_mobile_sdk.by1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.d
            int r1 = r0.f
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L45
            if (r1 == r3) goto L39
            if (r1 != r2) goto L33
            yc2 r6 = r0.c
            android.view.View r7 = r0.b
            ads_mobile_sdk.dy1 r0 = r0.a
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L31
            goto L73
        L31:
            r7 = move-exception
            goto L83
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L39:
            yc2 r6 = r0.c
            android.view.View r7 = r0.b
            ads_mobile_sdk.dy1 r1 = r0.a
            defpackage.wx4.L(r8)
            r8 = r6
            r6 = r1
            goto L59
        L45:
            defpackage.wx4.L(r8)
            yc2 r8 = r6.h
            r0.a = r6
            r0.b = r7
            r0.c = r8
            r0.f = r3
            java.lang.Object r1 = r8.b(r0)
            if (r1 != r5) goto L59
            goto L70
        L59:
            xq4 r1 = r6.i     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L7c
            ads_mobile_sdk.cy1 r3 = new ads_mobile_sdk.cy1     // Catch: java.lang.Throwable -> L79
            r3.<init>(r6, r1, r7, r4)     // Catch: java.lang.Throwable -> L79
            r0.a = r6     // Catch: java.lang.Throwable -> L79
            r0.b = r7     // Catch: java.lang.Throwable -> L79
            r0.c = r8     // Catch: java.lang.Throwable -> L79
            r0.f = r2     // Catch: java.lang.Throwable -> L79
            java.lang.Object r0 = r6.a(r3, r0)     // Catch: java.lang.Throwable -> L79
            if (r0 != r5) goto L71
        L70:
            return r5
        L71:
            r0 = r6
            r6 = r8
        L73:
            java.util.List r8 = r0.j     // Catch: java.lang.Throwable -> L31
            r8.add(r7)     // Catch: java.lang.Throwable -> L31
            goto L7d
        L79:
            r7 = move-exception
            r6 = r8
            goto L83
        L7c:
            r6 = r8
        L7d:
            y44 r7 = defpackage.y44.a     // Catch: java.lang.Throwable -> L31
            r6.c(r4)
            return r7
        L83:
            r6.c(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dy1.a(ads_mobile_sdk.dy1, android.view.View, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(ads_mobile_sdk.dy1 r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof ads_mobile_sdk.wx1
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.wx1 r0 = (ads_mobile_sdk.wx1) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.wx1 r0 = new ads_mobile_sdk.wx1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L43
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r7 = r0.a
            yc2 r7 = (defpackage.yc2) r7
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L2f
            goto L6e
        L2f:
            r8 = move-exception
            goto L85
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r4
        L37:
            yc2 r7 = r0.b
            java.lang.Object r1 = r0.a
            ads_mobile_sdk.dy1 r1 = (ads_mobile_sdk.dy1) r1
            defpackage.wx4.L(r8)
            r8 = r7
            r7 = r1
            goto L55
        L43:
            defpackage.wx4.L(r8)
            yc2 r8 = r7.h
            r0.a = r7
            r0.b = r8
            r0.e = r3
            java.lang.Object r1 = r8.b(r0)
            if (r1 != r5) goto L55
            goto L6a
        L55:
            xq4 r1 = r7.i     // Catch: java.lang.Throwable -> L7a
            if (r1 != 0) goto L7c
            ads_mobile_sdk.qy1 r7 = r7.g     // Catch: java.lang.Throwable -> L7a
            r0.a = r8     // Catch: java.lang.Throwable -> L7a
            r0.b = r4     // Catch: java.lang.Throwable -> L7a
            r0.e = r2     // Catch: java.lang.Throwable -> L7a
            r7.getClass()     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r7 = ads_mobile_sdk.qy1.a(r7, r0)     // Catch: java.lang.Throwable -> L7a
            if (r7 != r5) goto L6b
        L6a:
            return r5
        L6b:
            r6 = r8
            r8 = r7
            r7 = r6
        L6e:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L2f
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L2f
            if (r8 == 0) goto L78
            r8 = r7
            goto L7c
        L78:
            r3 = 0
            goto L7d
        L7a:
            r7 = move-exception
            goto L88
        L7c:
            r7 = r8
        L7d:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L2f
            r7.c(r4)
            return r8
        L85:
            r6 = r8
            r8 = r7
            r7 = r6
        L88:
            r8.c(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dy1.b(ads_mobile_sdk.dy1, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        if (r8.a(r6, r0) == r5) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object c(ads_mobile_sdk.dy1 r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof ads_mobile_sdk.xx1
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.xx1 r0 = (ads_mobile_sdk.xx1) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.xx1 r0 = new ads_mobile_sdk.xx1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L43
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r8 = r0.a
            yc2 r8 = (defpackage.yc2) r8
            defpackage.wx4.L(r9)     // Catch: java.lang.Throwable -> L2f
            goto L85
        L2f:
            r9 = move-exception
            goto L8b
        L31:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r4
        L37:
            yc2 r8 = r0.b
            java.lang.Object r1 = r0.a
            ads_mobile_sdk.dy1 r1 = (ads_mobile_sdk.dy1) r1
            defpackage.wx4.L(r9)
            r9 = r8
            r8 = r1
            goto L55
        L43:
            defpackage.wx4.L(r9)
            yc2 r9 = r8.h
            r0.a = r8
            r0.b = r9
            r0.e = r3
            java.lang.Object r1 = r9.b(r0)
            if (r1 != r5) goto L55
            goto L81
        L55:
            xq4 r1 = r8.i     // Catch: java.lang.Throwable -> L82
            if (r1 == 0) goto L84
            java.util.List r3 = r8.j     // Catch: java.lang.Throwable -> L82
            r3.getClass()     // Catch: java.lang.Throwable -> L82
            defpackage.q50.I(r3)     // Catch: java.lang.Throwable -> L82
            java.util.List r3 = r8.j     // Catch: java.lang.Throwable -> L82
            r3.getClass()     // Catch: java.lang.Throwable -> L82
            java.lang.Object r3 = defpackage.l50.W(r3)     // Catch: java.lang.Throwable -> L82
            android.view.View r3 = (android.view.View) r3     // Catch: java.lang.Throwable -> L82
            if (r3 != 0) goto L70
            ads_mobile_sdk.ss0 r3 = r8.f     // Catch: java.lang.Throwable -> L82
        L70:
            ads_mobile_sdk.yx1 r6 = new ads_mobile_sdk.yx1     // Catch: java.lang.Throwable -> L82
            r6.<init>(r8, r1, r3, r4)     // Catch: java.lang.Throwable -> L82
            r0.a = r9     // Catch: java.lang.Throwable -> L82
            r0.b = r4     // Catch: java.lang.Throwable -> L82
            r0.e = r2     // Catch: java.lang.Throwable -> L82
            java.lang.Object r8 = r8.a(r6, r0)     // Catch: java.lang.Throwable -> L82
            if (r8 != r5) goto L84
        L81:
            return r5
        L82:
            r8 = move-exception
            goto L8e
        L84:
            r8 = r9
        L85:
            y44 r9 = defpackage.y44.a     // Catch: java.lang.Throwable -> L2f
            r8.c(r4)
            return r9
        L8b:
            r7 = r9
            r9 = r8
            r8 = r7
        L8e:
            r9.c(r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dy1.c(ads_mobile_sdk.dy1, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ae, code lost:
    
        if (r10.a(r4, "onSdkImpression", r0) == r7) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2, types: [yc2] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object d(ads_mobile_sdk.dy1 r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof ads_mobile_sdk.zx1
            if (r0 == 0) goto L13
            r0 = r10
            ads_mobile_sdk.zx1 r0 = (ads_mobile_sdk.zx1) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.zx1 r0 = new ads_mobile_sdk.zx1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.c
            int r1 = r0.e
            y44 r2 = defpackage.y44.a
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            lf0 r7 = defpackage.lf0.a
            if (r1 == 0) goto L60
            if (r1 == r5) goto L51
            if (r1 == r4) goto L3e
            if (r1 != r3) goto L38
            java.lang.Object r9 = r0.a
            yc2 r9 = (defpackage.yc2) r9
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L35
            goto Lb1
        L35:
            r10 = move-exception
            goto Lb5
        L38:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r9)
            return r6
        L3e:
            java.lang.Object r9 = r0.b
            ads_mobile_sdk.bs0 r9 = (ads_mobile_sdk.bs0) r9
            java.lang.Object r1 = r0.a
            yc2 r1 = (defpackage.yc2) r1
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L4e
            r8 = r10
            r10 = r9
            r9 = r1
            r1 = r8
            goto L90
        L4e:
            r9 = move-exception
            goto Lb7
        L51:
            java.lang.Object r9 = r0.b
            yc2 r9 = (defpackage.yc2) r9
            java.lang.Object r1 = r0.a
            ads_mobile_sdk.dy1 r1 = (ads_mobile_sdk.dy1) r1
            defpackage.wx4.L(r10)
            r8 = r1
            r1 = r9
            r9 = r8
            goto L73
        L60:
            defpackage.wx4.L(r10)
            yc2 r10 = r9.h
            r0.a = r9
            r0.b = r10
            r0.e = r5
            java.lang.Object r1 = r10.b(r0)
            if (r1 != r7) goto L72
            goto Lb0
        L72:
            r1 = r10
        L73:
            ads_mobile_sdk.ss0 r10 = r9.f     // Catch: java.lang.Throwable -> L4e
            ads_mobile_sdk.bs0 r10 = r10.a     // Catch: java.lang.Throwable -> L4e
            xq4 r5 = r9.i     // Catch: java.lang.Throwable -> L4e
            if (r5 != 0) goto L9c
            ads_mobile_sdk.qy1 r9 = r9.g     // Catch: java.lang.Throwable -> L4e
            r0.a = r1     // Catch: java.lang.Throwable -> L4e
            r0.b = r10     // Catch: java.lang.Throwable -> L4e
            r0.e = r4     // Catch: java.lang.Throwable -> L4e
            r9.getClass()     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r9 = ads_mobile_sdk.qy1.a(r9, r0)     // Catch: java.lang.Throwable -> L4e
            if (r9 != r7) goto L8d
            goto Lb0
        L8d:
            r8 = r1
            r1 = r9
            r9 = r8
        L90:
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L35
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r1 != 0) goto L9d
            r9.c(r6)
            return r2
        L9c:
            r9 = r1
        L9d:
            java.lang.String r1 = "onSdkImpression"
            fq1 r4 = new fq1     // Catch: java.lang.Throwable -> L35
            r4.<init>()     // Catch: java.lang.Throwable -> L35
            r0.a = r9     // Catch: java.lang.Throwable -> L35
            r0.b = r6     // Catch: java.lang.Throwable -> L35
            r0.e = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r10.a(r4, r1, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r7) goto Lb1
        Lb0:
            return r7
        Lb1:
            r9.c(r6)
            return r2
        Lb5:
            r1 = r9
            r9 = r10
        Lb7:
            r1.c(r6)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dy1.d(ads_mobile_sdk.dy1, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object e(ads_mobile_sdk.dy1 r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof ads_mobile_sdk.ay1
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.ay1 r0 = (ads_mobile_sdk.ay1) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.ay1 r0 = new ads_mobile_sdk.ay1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.b
            int r1 = r0.d
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            y44 r6 = defpackage.y44.a
            lf0 r7 = defpackage.lf0.a
            if (r1 == 0) goto L40
            if (r1 == r5) goto L3a
            if (r1 == r4) goto L36
            if (r1 != r3) goto L30
            defpackage.wx4.L(r9)
            goto L82
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r2
        L36:
            defpackage.wx4.L(r9)
            goto L74
        L3a:
            ads_mobile_sdk.dy1 r8 = r0.a
            defpackage.wx4.L(r9)
            goto L5a
        L40:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.h1 r9 = r8.d
            boolean r9 = r9.N
            if (r9 != 0) goto L4a
            return r6
        L4a:
            ads_mobile_sdk.qy1 r9 = r8.g
            r0.a = r8
            r0.d = r5
            r9.getClass()
            java.lang.Object r9 = ads_mobile_sdk.qy1.a(r9, r0)
            if (r9 != r7) goto L5a
            goto L81
        L5a:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L75
            ads_mobile_sdk.qy1 r9 = r8.g
            ads_mobile_sdk.ss0 r8 = r8.f
            r0.a = r2
            r0.d = r4
            r9.getClass()
            java.lang.Object r8 = ads_mobile_sdk.qy1.a(r9, r8, r0)
            if (r8 != r7) goto L74
            goto L81
        L74:
            return r6
        L75:
            ads_mobile_sdk.ss0 r9 = r8.f
            r0.a = r2
            r0.d = r3
            java.lang.Object r8 = r8.a(r9, r0)
            if (r8 != r7) goto L82
        L81:
            return r7
        L82:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dy1.e(ads_mobile_sdk.dy1, ee0):java.lang.Object");
    }

    @Override // defpackage.lt4
    public final Object i(defpackage.ee0 ee0Var) {
        return e(this, ee0Var);
    }

    @Override // defpackage.ow4
    public final Object l(defpackage.ee0 ee0Var) {
        return b(this, ee0Var);
    }

    @Override // defpackage.ow4
    public final Object m(defpackage.ee0 ee0Var) {
        return c(this, ee0Var);
    }

    @Override // defpackage.lt4
    public final Object q(defpackage.ee0 ee0Var) {
        return d(this, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.dy1 r13, android.view.ViewGroup r14, ads_mobile_sdk.om0 r15, java.lang.String r16, defpackage.ee0 r17) throws java.lang.Throwable {
        /*
            r0 = r17
            boolean r1 = r0 instanceof ads_mobile_sdk.px1
            if (r1 == 0) goto L15
            r1 = r0
            ads_mobile_sdk.px1 r1 = (ads_mobile_sdk.px1) r1
            int r2 = r1.g
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.g = r2
            goto L1a
        L15:
            ads_mobile_sdk.px1 r1 = new ads_mobile_sdk.px1
            r1.<init>(r13, r0)
        L1a:
            java.lang.Object r0 = r1.e
            int r2 = r1.g
            r3 = 2
            r4 = 1
            r5 = 0
            lf0 r6 = defpackage.lf0.a
            if (r2 == 0) goto L43
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2d
            defpackage.wx4.L(r0)
            return r0
        L2d:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r13)
            return r5
        L33:
            java.lang.String r13 = r1.d
            ads_mobile_sdk.om0 r14 = r1.c
            android.view.View r2 = r1.b
            ads_mobile_sdk.dy1 r4 = r1.a
            defpackage.wx4.L(r0)
            r11 = r13
            r10 = r14
            r9 = r2
            r8 = r4
            goto L62
        L43:
            defpackage.wx4.L(r0)
            ads_mobile_sdk.qy1 r0 = r13.g
            r1.a = r13
            r1.b = r14
            r1.c = r15
            r7 = r16
            r1.d = r7
            r1.g = r4
            r0.getClass()
            java.lang.Object r0 = ads_mobile_sdk.qy1.a(r0, r1)
            if (r0 != r6) goto L5e
            goto L80
        L5e:
            r8 = r13
            r9 = r14
            r10 = r15
            r11 = r7
        L62:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r13 = r0.booleanValue()
            if (r13 == 0) goto L82
            ads_mobile_sdk.qx1 r7 = new ads_mobile_sdk.qx1
            r12 = 0
            r7.<init>(r8, r9, r10, r11, r12)
            r1.a = r5
            r1.b = r5
            r1.c = r5
            r1.d = r5
            r1.g = r3
            java.lang.Object r13 = r8.a(r7, r1)
            if (r13 != r6) goto L81
        L80:
            return r6
        L81:
            return r13
        L82:
            y44 r13 = defpackage.y44.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dy1.a(ads_mobile_sdk.dy1, android.view.ViewGroup, ads_mobile_sdk.om0, java.lang.String, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.ss0 r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.rx1
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.rx1 r0 = (ads_mobile_sdk.rx1) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.rx1 r0 = new ads_mobile_sdk.rx1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.d
            int r1 = r0.f
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L45
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r6 = r0.a
            yc2 r6 = (defpackage.yc2) r6
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L2f
            goto L70
        L2f:
            r7 = move-exception
            goto L76
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L37:
            yc2 r6 = r0.c
            ads_mobile_sdk.ss0 r7 = r0.b
            java.lang.Object r1 = r0.a
            ads_mobile_sdk.dy1 r1 = (ads_mobile_sdk.dy1) r1
            defpackage.wx4.L(r8)
            r8 = r6
            r6 = r1
            goto L59
        L45:
            defpackage.wx4.L(r8)
            yc2 r8 = r6.h
            r0.a = r6
            r0.b = r7
            r0.c = r8
            r0.f = r3
            java.lang.Object r1 = r8.b(r0)
            if (r1 != r5) goto L59
            goto L6e
        L59:
            ye0 r1 = r6.b     // Catch: java.lang.Throwable -> L78
            ads_mobile_sdk.sx1 r3 = new ads_mobile_sdk.sx1     // Catch: java.lang.Throwable -> L78
            r3.<init>(r6, r7, r4)     // Catch: java.lang.Throwable -> L78
            r0.a = r8     // Catch: java.lang.Throwable -> L78
            r0.b = r4     // Catch: java.lang.Throwable -> L78
            r0.c = r4     // Catch: java.lang.Throwable -> L78
            r0.f = r2     // Catch: java.lang.Throwable -> L78
            java.lang.Object r6 = defpackage.mk5.p0(r1, r3, r0)     // Catch: java.lang.Throwable -> L78
            if (r6 != r5) goto L6f
        L6e:
            return r5
        L6f:
            r6 = r8
        L70:
            y44 r7 = defpackage.y44.a     // Catch: java.lang.Throwable -> L2f
            r6.c(r4)
            return r7
        L76:
            r8 = r6
            goto L7a
        L78:
            r6 = move-exception
            r7 = r6
        L7a:
            r8.c(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dy1.a(ads_mobile_sdk.ss0, ee0):java.lang.Object");
    }

    @Override // defpackage.ow4
    public final Object a(va3 va3Var) {
        return a(this, va3Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.dy1 r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof ads_mobile_sdk.tx1
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.tx1 r0 = (ads_mobile_sdk.tx1) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.tx1 r0 = new ads_mobile_sdk.tx1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L43
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r7 = r0.a
            yc2 r7 = (defpackage.yc2) r7
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L2f
            goto L6a
        L2f:
            r8 = move-exception
            goto L74
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r4
        L37:
            yc2 r7 = r0.b
            java.lang.Object r1 = r0.a
            ads_mobile_sdk.dy1 r1 = (ads_mobile_sdk.dy1) r1
            defpackage.wx4.L(r8)
            r8 = r7
            r7 = r1
            goto L55
        L43:
            defpackage.wx4.L(r8)
            yc2 r8 = r7.h
            r0.a = r7
            r0.b = r8
            r0.e = r3
            java.lang.Object r1 = r8.b(r0)
            if (r1 != r5) goto L55
            goto L68
        L55:
            ye0 r1 = r7.b     // Catch: java.lang.Throwable -> L70
            ads_mobile_sdk.vx1 r3 = new ads_mobile_sdk.vx1     // Catch: java.lang.Throwable -> L70
            r3.<init>(r7, r4)     // Catch: java.lang.Throwable -> L70
            r0.a = r8     // Catch: java.lang.Throwable -> L70
            r0.b = r4     // Catch: java.lang.Throwable -> L70
            r0.e = r2     // Catch: java.lang.Throwable -> L70
            java.lang.Object r7 = defpackage.mk5.p0(r1, r3, r0)     // Catch: java.lang.Throwable -> L70
            if (r7 != r5) goto L69
        L68:
            return r5
        L69:
            r7 = r8
        L6a:
            y44 r8 = defpackage.y44.a     // Catch: java.lang.Throwable -> L2f
            r7.c(r4)
            return r8
        L70:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L74:
            r7.c(r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dy1.a(ads_mobile_sdk.dy1, ee0):java.lang.Object");
    }

    @Override // defpackage.ow4
    public final Object a(View view, defpackage.ee0 ee0Var) {
        return a(this, view, ee0Var);
    }

    @Override // defpackage.ow4
    public final Object a(View view, om0 om0Var, String str, defpackage.ee0 ee0Var) {
        return a(this, (ViewGroup) view, om0Var, str, ee0Var);
    }
}
