package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gl1 extends dv3 implements defpackage.e91 {
    public p23 a;
    public p23 b;
    public cl1 c;
    public int d;
    public final /* synthetic */ cl1 e;
    public final /* synthetic */ ql1 f;
    public final /* synthetic */ defpackage.fq1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl1(cl1 cl1Var, ql1 ql1Var, defpackage.fq1 fq1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.e = cl1Var;
        this.f = ql1Var;
        this.g = fq1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new gl1(this.e, this.f, this.g, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((gl1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c A[Catch: all -> 0x007c, TryCatch #4 {all -> 0x007c, blocks: (B:29:0x0065, B:31:0x006c, B:33:0x0073, B:35:0x0077, B:37:0x007b, B:40:0x007e, B:41:0x0083, B:42:0x0084, B:43:0x008b, B:44:0x008c, B:45:0x0093, B:46:0x0094), top: B:60:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094 A[Catch: all -> 0x007c, TRY_LEAVE, TryCatch #4 {all -> 0x007c, blocks: (B:29:0x0065, B:31:0x006c, B:33:0x0073, B:35:0x0077, B:37:0x007b, B:40:0x007e, B:41:0x0083, B:42:0x0084, B:43:0x008b, B:44:0x008c, B:45:0x0093, B:46:0x0094), top: B:60:0x0065 }] */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            int r0 = r6.d
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1a
            if (r0 != r1) goto L14
            ads_mobile_sdk.cl1 r0 = r6.c
            ads_mobile_sdk.p23 r1 = r6.b
            ads_mobile_sdk.p23 r6 = r6.a
            defpackage.wx4.L(r7)     // Catch: java.lang.Throwable -> L12
            goto L57
        L12:
            r7 = move-exception
            goto L65
        L14:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r2
        L1a:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.cl1 r0 = r6.e
            ads_mobile_sdk.iq0 r7 = ads_mobile_sdk.iq0.CUI_NAME_LOAD_NATIVE_ICON
            ads_mobile_sdk.ql1 r3 = r6.f
            fq1 r4 = r6.g
            java.util.WeakHashMap r5 = ads_mobile_sdk.c33.a
            cw0 r5 = defpackage.cw0.a
            ads_mobile_sdk.p23 r7 = ads_mobile_sdk.c33.a(r7, r5, r1)
            ads_mobile_sdk.cp1 r3 = r3.c     // Catch: java.lang.Throwable -> L61
            java.lang.String r5 = "app_icon"
            r6.a = r7     // Catch: java.lang.Throwable -> L61
            r6.b = r7     // Catch: java.lang.Throwable -> L61
            r6.c = r0     // Catch: java.lang.Throwable -> L61
            r6.d = r1     // Catch: java.lang.Throwable -> L61
            r3.getClass()     // Catch: java.lang.Throwable -> L61
            if (r4 != 0) goto L3f
            goto L44
        L3f:
            fq1 r1 = r4.D(r5)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L61
            goto L45
        L44:
            r1 = r2
        L45:
            xd2 r4 = r3.a     // Catch: java.lang.Throwable -> L61
            ud2 r4 = (defpackage.ud2) r4     // Catch: java.lang.Throwable -> L61
            boolean r4 = r4.m     // Catch: java.lang.Throwable -> L61
            java.lang.Object r6 = r3.a(r1, r4, r6)     // Catch: java.lang.Throwable -> L61
            lf0 r1 = defpackage.lf0.a
            if (r6 != r1) goto L54
            return r1
        L54:
            r1 = r7
            r7 = r6
            r6 = r1
        L57:
            ads_mobile_sdk.a81 r7 = (ads_mobile_sdk.a81) r7     // Catch: java.lang.Throwable -> L12
            defpackage.t83.g(r1, r2)
            r0.g = r7
            y44 r6 = defpackage.y44.a
            return r6
        L61:
            r6 = move-exception
            r1 = r7
            r7 = r6
            r6 = r1
        L65:
            r6.b(r7)     // Catch: java.lang.Throwable -> L7c
            boolean r0 = r7 instanceof defpackage.gm4     // Catch: java.lang.Throwable -> L7c
            if (r0 != 0) goto L94
            r6.a(r7)     // Catch: java.lang.Throwable -> L7c
            boolean r6 = r7 instanceof defpackage.i04     // Catch: java.lang.Throwable -> L7c
            if (r6 != 0) goto L8c
            boolean r6 = r7 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L7c
            if (r6 != 0) goto L84
            boolean r6 = r7 instanceof ads_mobile_sdk.tp0     // Catch: java.lang.Throwable -> L7c
            if (r6 == 0) goto L7e
            throw r7     // Catch: java.lang.Throwable -> L7c
        L7c:
            r6 = move-exception
            goto L95
        L7e:
            ads_mobile_sdk.bp0 r6 = new ads_mobile_sdk.bp0     // Catch: java.lang.Throwable -> L7c
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L7c
            throw r6     // Catch: java.lang.Throwable -> L7c
        L84:
            ads_mobile_sdk.vo0 r6 = new ads_mobile_sdk.vo0     // Catch: java.lang.Throwable -> L7c
            java.util.concurrent.CancellationException r7 = (java.util.concurrent.CancellationException) r7     // Catch: java.lang.Throwable -> L7c
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L7c
            throw r6     // Catch: java.lang.Throwable -> L7c
        L8c:
            ads_mobile_sdk.xq0 r6 = new ads_mobile_sdk.xq0     // Catch: java.lang.Throwable -> L7c
            i04 r7 = (defpackage.i04) r7     // Catch: java.lang.Throwable -> L7c
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L7c
            throw r6     // Catch: java.lang.Throwable -> L7c
        L94:
            throw r7     // Catch: java.lang.Throwable -> L7c
        L95:
            throw r6     // Catch: java.lang.Throwable -> L96
        L96:
            r7 = move-exception
            defpackage.t83.g(r1, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.gl1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
