package ads_mobile_sdk;

import defpackage.hy4;
import defpackage.mr4;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d42 {
    public final defpackage.kf0 a;
    public final mr4 b;
    public final cm0 c;
    public final z72 d;
    public final kk2 e;
    public final yc2 f;
    public long g;
    public hy4 h;
    public defpackage.ep1 i;

    public d42(defpackage.kf0 kf0Var, mr4 mr4Var, cm0 cm0Var, z72 z72Var, kk2 kk2Var) {
        kf0Var.getClass();
        mr4Var.getClass();
        cm0Var.getClass();
        z72Var.getClass();
        kk2Var.getClass();
        this.a = kf0Var;
        this.b = mr4Var;
        this.c = cm0Var;
        this.d = z72Var;
        this.e = kk2Var;
        this.f = defpackage.ll0.a();
        this.g = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.d42 r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r8.getClass()
            boolean r0 = r9 instanceof ads_mobile_sdk.a42
            if (r0 == 0) goto L16
            r0 = r9
            ads_mobile_sdk.a42 r0 = (ads_mobile_sdk.a42) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.e = r1
            goto L1b
        L16:
            ads_mobile_sdk.a42 r0 = new ads_mobile_sdk.a42
            r0.<init>(r8, r9)
        L1b:
            java.lang.Object r9 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2f
            yc2 r8 = r0.b
            ads_mobile_sdk.d42 r0 = r0.a
            defpackage.wx4.L(r9)
            r9 = r8
            r8 = r0
            goto L49
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r3
        L35:
            defpackage.wx4.L(r9)
            yc2 r9 = r8.f
            r0.a = r8
            r0.b = r9
            r0.e = r2
            java.lang.Object r0 = r9.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L49
            return r1
        L49:
            mr4 r0 = r8.b     // Catch: java.lang.Throwable -> La2
            r0.getClass()     // Catch: java.lang.Throwable -> La2
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> La2
            long r4 = r8.g     // Catch: java.lang.Throwable -> La2
            long r0 = r0 - r4
            ads_mobile_sdk.cm0 r2 = r8.c     // Catch: java.lang.Throwable -> La2
            r2.getClass()     // Catch: java.lang.Throwable -> La2
            java.lang.String r4 = "gads:play_prewarm_manager_connection_duration"
            int r5 = defpackage.es0.d     // Catch: java.lang.Throwable -> La2
            gs0 r5 = defpackage.gs0.SECONDS     // Catch: java.lang.Throwable -> La2
            r6 = 180(0xb4, float:2.52E-43)
            long r5 = defpackage.as4.G(r6, r5)     // Catch: java.lang.Throwable -> La2
            es0 r7 = new es0     // Catch: java.lang.Throwable -> La2
            r7.<init>(r5)     // Catch: java.lang.Throwable -> La2
            ads_mobile_sdk.rl r5 = ads_mobile_sdk.vl.l     // Catch: java.lang.Throwable -> La2
            java.lang.Object r2 = r2.a(r4, r7, r5)     // Catch: java.lang.Throwable -> La2
            es0 r2 = (defpackage.es0) r2     // Catch: java.lang.Throwable -> La2
            long r4 = r2.a     // Catch: java.lang.Throwable -> La2
            long r4 = defpackage.es0.e(r4)     // Catch: java.lang.Throwable -> La2
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto La6
            hy4 r0 = r8.h     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto La4
            ads_mobile_sdk.y72 r0 = (ads_mobile_sdk.y72) r0     // Catch: java.lang.Throwable -> La2
            ads_mobile_sdk.d82 r0 = r0.a     // Catch: java.lang.Throwable -> La2
            ads_mobile_sdk.jo2 r1 = r0.a     // Catch: java.lang.Throwable -> La2
            if (r1 != 0) goto L8a
            goto La4
        L8a:
            ads_mobile_sdk.ce1 r1 = ads_mobile_sdk.d82.c     // Catch: java.lang.Throwable -> La2
            java.lang.String r2 = "detach"
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> La2
            r1.a(r2, r4)     // Catch: java.lang.Throwable -> La2
            ads_mobile_sdk.jo2 r0 = r0.a     // Catch: java.lang.Throwable -> La2
            r0.getClass()     // Catch: java.lang.Throwable -> La2
            ads_mobile_sdk.eo2 r1 = new ads_mobile_sdk.eo2     // Catch: java.lang.Throwable -> La2
            r1.<init>(r0)     // Catch: java.lang.Throwable -> La2
            r0.b(r1)     // Catch: java.lang.Throwable -> La2
            goto La4
        La2:
            r8 = move-exception
            goto Lac
        La4:
            r8.h = r3     // Catch: java.lang.Throwable -> La2
        La6:
            y44 r8 = defpackage.y44.a     // Catch: java.lang.Throwable -> La2
            r9.c(r3)
            return r8
        Lac:
            r9.c(r3)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.d42.a(ads_mobile_sdk.d42, ee0):java.lang.Object");
    }
}
