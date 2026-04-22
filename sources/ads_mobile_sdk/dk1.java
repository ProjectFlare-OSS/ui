package ads_mobile_sdk;

import android.graphics.Rect;
import defpackage.po4;
import defpackage.yc2;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dk1 implements po4 {
    public final vh1 a;
    public final Optional b;
    public final defpackage.kf0 c;
    public final yc2 d;
    public Rect e;

    public dk1(vh1 vh1Var, Optional optional, defpackage.kf0 kf0Var) {
        vh1Var.getClass();
        optional.getClass();
        kf0Var.getClass();
        this.a = vh1Var;
        this.b = optional;
        this.c = kf0Var;
        this.d = defpackage.ll0.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.dk1 r4, ads_mobile_sdk.f93 r5, defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof ads_mobile_sdk.bk1
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.bk1 r0 = (ads_mobile_sdk.bk1) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.bk1 r0 = new ads_mobile_sdk.bk1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.d
            int r1 = r0.f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            yc2 r4 = r0.c
            ads_mobile_sdk.f93 r5 = r0.b
            ads_mobile_sdk.dk1 r0 = r0.a
            defpackage.wx4.L(r6)
            r6 = r4
            r4 = r0
            goto L4a
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L34:
            defpackage.wx4.L(r6)
            yc2 r6 = r4.d
            r0.a = r4
            r0.b = r5
            r0.c = r6
            r0.f = r2
            java.lang.Object r0 = r6.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L4a
            return r1
        L4a:
            java.util.Optional r0 = r4.b     // Catch: java.lang.Throwable -> L73
            java.lang.Object r0 = defpackage.ow.w(r0)     // Catch: java.lang.Throwable -> L73
            ads_mobile_sdk.bs0 r0 = (ads_mobile_sdk.bs0) r0     // Catch: java.lang.Throwable -> L73
            if (r0 != 0) goto L55
            goto L6d
        L55:
            android.graphics.Rect r5 = r5.d     // Catch: java.lang.Throwable -> L73
            android.graphics.Rect r1 = r4.e     // Catch: java.lang.Throwable -> L73
            boolean r1 = defpackage.um1.d(r5, r1)     // Catch: java.lang.Throwable -> L73
            if (r1 == 0) goto L60
            goto L6d
        L60:
            r4.e = r5     // Catch: java.lang.Throwable -> L73
            kf0 r1 = r4.c     // Catch: java.lang.Throwable -> L73
            ads_mobile_sdk.ck1 r2 = new ads_mobile_sdk.ck1     // Catch: java.lang.Throwable -> L73
            r2.<init>(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L73
            r4 = 3
            defpackage.mk5.T(r1, r3, r2, r4)     // Catch: java.lang.Throwable -> L73
        L6d:
            y44 r4 = defpackage.y44.a     // Catch: java.lang.Throwable -> L73
            r6.c(r3)
            return r4
        L73:
            r4 = move-exception
            r6.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dk1.a(ads_mobile_sdk.dk1, ads_mobile_sdk.f93, ee0):java.lang.Object");
    }

    @Override // defpackage.po4
    public final Object b(f93 f93Var, defpackage.ee0 ee0Var) {
        return a(this, f93Var, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.dk1 r4, defpackage.ee0 r5) {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.ak1
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.ak1 r0 = (ads_mobile_sdk.ak1) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.ak1 r0 = new ads_mobile_sdk.ak1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.dk1 r0 = r0.a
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
            android.graphics.Rect r4 = r4.e     // Catch: java.lang.Throwable -> L4c
            r5.c(r3)
            return r4
        L4c:
            r4 = move-exception
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dk1.a(ads_mobile_sdk.dk1, ee0):java.lang.Object");
    }
}
