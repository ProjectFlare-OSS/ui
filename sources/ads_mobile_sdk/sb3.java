package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sb3 extends dv3 implements defpackage.e91 {
    public yc2 a;
    public ac3 b;
    public int c;
    public final /* synthetic */ ac3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb3(ac3 ac3Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.d = ac3Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new sb3(this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new sb3(this.d, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007b A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:12:0x002d, B:14:0x0031, B:16:0x0035, B:21:0x003e, B:23:0x0046, B:26:0x007b, B:27:0x009e), top: B:32:0x002d }] */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            int r0 = r8.c
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L16
            if (r0 != r1) goto L10
            ads_mobile_sdk.ac3 r0 = r8.b
            yc2 r8 = r8.a
            defpackage.wx4.L(r9)
            goto L2d
        L10:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r2
        L16:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.ac3 r0 = r8.d
            yc2 r9 = r0.m
            r8.a = r9
            r8.b = r0
            r8.c = r1
            java.lang.Object r8 = r9.b(r8)
            lf0 r3 = defpackage.lf0.a
            if (r8 != r3) goto L2c
            return r3
        L2c:
            r8 = r9
        L2d:
            xx2 r9 = r0.l     // Catch: java.lang.Throwable -> L3c
            if (r9 == 0) goto L9e
            ep1 r9 = r0.p     // Catch: java.lang.Throwable -> L3c
            if (r9 == 0) goto L3e
            boolean r9 = r9.b()     // Catch: java.lang.Throwable -> L3c
            if (r9 != r1) goto L3e
            goto L9e
        L3c:
            r9 = move-exception
            goto La4
        L3e:
            long r3 = r0.o     // Catch: java.lang.Throwable -> L3c
            r5 = 0
            int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r9 == 0) goto L7b
            mr4 r9 = r0.k     // Catch: java.lang.Throwable -> L3c
            r9.getClass()     // Catch: java.lang.Throwable -> L3c
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L3c
            long r5 = r0.o     // Catch: java.lang.Throwable -> L3c
            long r3 = r3 - r5
            ads_mobile_sdk.cm0 r9 = r0.c     // Catch: java.lang.Throwable -> L3c
            r9.getClass()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = "gads:webview_optimize_profile_throttle_duration"
            int r5 = defpackage.es0.d     // Catch: java.lang.Throwable -> L3c
            gs0 r5 = defpackage.gs0.SECONDS     // Catch: java.lang.Throwable -> L3c
            r6 = 30
            long r5 = defpackage.as4.G(r6, r5)     // Catch: java.lang.Throwable -> L3c
            es0 r7 = new es0     // Catch: java.lang.Throwable -> L3c
            r7.<init>(r5)     // Catch: java.lang.Throwable -> L3c
            ads_mobile_sdk.rl r5 = ads_mobile_sdk.vl.l     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r9 = r9.a(r1, r7, r5)     // Catch: java.lang.Throwable -> L3c
            es0 r9 = (defpackage.es0) r9     // Catch: java.lang.Throwable -> L3c
            long r5 = r9.a     // Catch: java.lang.Throwable -> L3c
            long r5 = defpackage.es0.e(r5)     // Catch: java.lang.Throwable -> L3c
            int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r9 >= 0) goto L7b
            goto L9e
        L7b:
            mr4 r9 = r0.k     // Catch: java.lang.Throwable -> L3c
            r9.getClass()     // Catch: java.lang.Throwable -> L3c
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L3c
            r0.o = r3     // Catch: java.lang.Throwable -> L3c
            kf0 r9 = r0.e     // Catch: java.lang.Throwable -> L3c
            ads_mobile_sdk.rb3 r1 = new ads_mobile_sdk.rb3     // Catch: java.lang.Throwable -> L3c
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L3c
            zv0 r3 = defpackage.zv0.a     // Catch: java.lang.Throwable -> L3c
            r9.getClass()     // Catch: java.lang.Throwable -> L3c
            ads_mobile_sdk.q33 r4 = new ads_mobile_sdk.q33     // Catch: java.lang.Throwable -> L3c
            r4.<init>(r1, r2)     // Catch: java.lang.Throwable -> L3c
            r1 = 2
            nq3 r9 = defpackage.mk5.T(r9, r3, r4, r1)     // Catch: java.lang.Throwable -> L3c
            r0.p = r9     // Catch: java.lang.Throwable -> L3c
        L9e:
            y44 r9 = defpackage.y44.a     // Catch: java.lang.Throwable -> L3c
            r8.c(r2)
            return r9
        La4:
            r8.c(r2)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.sb3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
