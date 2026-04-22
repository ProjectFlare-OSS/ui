package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class il1 extends dv3 implements defpackage.e91 {
    public cl1 a;
    public p23 b;
    public p23 c;
    public int d;
    public final /* synthetic */ ql1 e;
    public final /* synthetic */ defpackage.fq1 f;
    public final /* synthetic */ cl1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il1(cl1 cl1Var, ql1 ql1Var, defpackage.fq1 fq1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.e = ql1Var;
        this.f = fq1Var;
        this.g = cl1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new il1(this.g, this.e, this.f, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((il1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:33:0x0089, B:35:0x0090, B:37:0x0097, B:39:0x009b, B:41:0x009f, B:44:0x00a2, B:45:0x00a7, B:46:0x00a8, B:47:0x00af, B:48:0x00b0, B:49:0x00b7, B:50:0x00b8), top: B:55:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b8 A[Catch: all -> 0x00a0, TRY_LEAVE, TryCatch #0 {all -> 0x00a0, blocks: (B:33:0x0089, B:35:0x0090, B:37:0x0097, B:39:0x009b, B:41:0x009f, B:44:0x00a2, B:45:0x00a7, B:46:0x00a8, B:47:0x00af, B:48:0x00b0, B:49:0x00b7, B:50:0x00b8), top: B:55:0x0089 }] */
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
            if (r0 == 0) goto L1b
            if (r0 != r1) goto L15
            ads_mobile_sdk.p23 r0 = r6.c
            ads_mobile_sdk.p23 r1 = r6.b
            ads_mobile_sdk.cl1 r6 = r6.a
            defpackage.wx4.L(r7)     // Catch: java.lang.Throwable -> L12
            goto L47
        L12:
            r6 = move-exception
            goto L85
        L15:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r2
        L1b:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.iq0 r7 = ads_mobile_sdk.iq0.CUI_NAME_LOAD_NATIVE_CUSTOM_ASSETS
            ads_mobile_sdk.ql1 r0 = r6.e
            fq1 r3 = r6.f
            ads_mobile_sdk.cl1 r4 = r6.g
            java.util.WeakHashMap r5 = ads_mobile_sdk.c33.a
            cw0 r5 = defpackage.cw0.a
            ads_mobile_sdk.p23 r7 = ads_mobile_sdk.c33.a(r7, r5, r1)
            ads_mobile_sdk.np1 r0 = r0.d     // Catch: java.lang.Throwable -> L87
            java.lang.String r5 = "custom_assets"
            r6.a = r4     // Catch: java.lang.Throwable -> L87
            r6.b = r7     // Catch: java.lang.Throwable -> L87
            r6.c = r7     // Catch: java.lang.Throwable -> L87
            r6.d = r1     // Catch: java.lang.Throwable -> L87
            java.lang.Object r6 = r0.a(r3, r5, r6)     // Catch: java.lang.Throwable -> L87
            lf0 r0 = defpackage.lf0.a
            if (r6 != r0) goto L43
            return r0
        L43:
            r0 = r7
            r1 = r0
            r7 = r6
            r6 = r4
        L47:
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L12
        L4d:
            boolean r3 = r7.hasNext()     // Catch: java.lang.Throwable -> L12
            if (r3 == 0) goto L7f
            java.lang.Object r3 = r7.next()     // Catch: java.lang.Throwable -> L12
            tw4 r3 = (defpackage.tw4) r3     // Catch: java.lang.Throwable -> L12
            boolean r4 = r3 instanceof ads_mobile_sdk.u40     // Catch: java.lang.Throwable -> L12
            if (r4 == 0) goto L6c
            java.util.Map r4 = r6.d     // Catch: java.lang.Throwable -> L12
            r5 = r3
            ads_mobile_sdk.u40 r5 = (ads_mobile_sdk.u40) r5     // Catch: java.lang.Throwable -> L12
            java.lang.String r5 = r5.a     // Catch: java.lang.Throwable -> L12
            ads_mobile_sdk.u40 r3 = (ads_mobile_sdk.u40) r3     // Catch: java.lang.Throwable -> L12
            java.lang.String r3 = r3.b     // Catch: java.lang.Throwable -> L12
            r4.put(r5, r3)     // Catch: java.lang.Throwable -> L12
            goto L4d
        L6c:
            boolean r4 = r3 instanceof ads_mobile_sdk.t40     // Catch: java.lang.Throwable -> L12
            if (r4 == 0) goto L4d
            java.util.Map r4 = r6.i     // Catch: java.lang.Throwable -> L12
            r5 = r3
            ads_mobile_sdk.t40 r5 = (ads_mobile_sdk.t40) r5     // Catch: java.lang.Throwable -> L12
            java.lang.String r5 = r5.a     // Catch: java.lang.Throwable -> L12
            ads_mobile_sdk.t40 r3 = (ads_mobile_sdk.t40) r3     // Catch: java.lang.Throwable -> L12
            ads_mobile_sdk.a81 r3 = r3.b     // Catch: java.lang.Throwable -> L12
            r4.put(r5, r3)     // Catch: java.lang.Throwable -> L12
            goto L4d
        L7f:
            y44 r6 = defpackage.y44.a     // Catch: java.lang.Throwable -> L12
            defpackage.t83.g(r0, r2)
            return r6
        L85:
            r7 = r1
            goto L89
        L87:
            r6 = move-exception
            r0 = r7
        L89:
            r7.b(r6)     // Catch: java.lang.Throwable -> La0
            boolean r1 = r6 instanceof defpackage.gm4     // Catch: java.lang.Throwable -> La0
            if (r1 != 0) goto Lb8
            r7.a(r6)     // Catch: java.lang.Throwable -> La0
            boolean r7 = r6 instanceof defpackage.i04     // Catch: java.lang.Throwable -> La0
            if (r7 != 0) goto Lb0
            boolean r7 = r6 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> La0
            if (r7 != 0) goto La8
            boolean r7 = r6 instanceof ads_mobile_sdk.tp0     // Catch: java.lang.Throwable -> La0
            if (r7 == 0) goto La2
            throw r6     // Catch: java.lang.Throwable -> La0
        La0:
            r6 = move-exception
            goto Lb9
        La2:
            ads_mobile_sdk.bp0 r7 = new ads_mobile_sdk.bp0     // Catch: java.lang.Throwable -> La0
            r7.<init>(r6)     // Catch: java.lang.Throwable -> La0
            throw r7     // Catch: java.lang.Throwable -> La0
        La8:
            ads_mobile_sdk.vo0 r7 = new ads_mobile_sdk.vo0     // Catch: java.lang.Throwable -> La0
            java.util.concurrent.CancellationException r6 = (java.util.concurrent.CancellationException) r6     // Catch: java.lang.Throwable -> La0
            r7.<init>(r6)     // Catch: java.lang.Throwable -> La0
            throw r7     // Catch: java.lang.Throwable -> La0
        Lb0:
            ads_mobile_sdk.xq0 r7 = new ads_mobile_sdk.xq0     // Catch: java.lang.Throwable -> La0
            i04 r6 = (defpackage.i04) r6     // Catch: java.lang.Throwable -> La0
            r7.<init>(r6)     // Catch: java.lang.Throwable -> La0
            throw r7     // Catch: java.lang.Throwable -> La0
        Lb8:
            throw r6     // Catch: java.lang.Throwable -> La0
        Lb9:
            throw r6     // Catch: java.lang.Throwable -> Lba
        Lba:
            r7 = move-exception
            defpackage.t83.g(r0, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.il1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
