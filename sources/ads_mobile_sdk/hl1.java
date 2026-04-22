package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hl1 extends dv3 implements defpackage.e91 {
    public p23 a;
    public p23 b;
    public cl1 c;
    public int d;
    public final /* synthetic */ cl1 e;
    public final /* synthetic */ ql1 f;
    public final /* synthetic */ defpackage.fq1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl1(cl1 cl1Var, ql1 ql1Var, defpackage.fq1 fq1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.e = cl1Var;
        this.f = ql1Var;
        this.g = fq1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new hl1(this.e, this.f, this.g, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((hl1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005a A[Catch: all -> 0x006a, TryCatch #2 {all -> 0x006a, blocks: (B:23:0x0053, B:25:0x005a, B:27:0x0061, B:29:0x0065, B:31:0x0069, B:34:0x006c, B:35:0x0071, B:36:0x0072, B:37:0x0079, B:38:0x007a, B:39:0x0081, B:40:0x0082), top: B:49:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0082 A[Catch: all -> 0x006a, TRY_LEAVE, TryCatch #2 {all -> 0x006a, blocks: (B:23:0x0053, B:25:0x005a, B:27:0x0061, B:29:0x0065, B:31:0x0069, B:34:0x006c, B:35:0x0071, B:36:0x0072, B:37:0x0079, B:38:0x007a, B:39:0x0081, B:40:0x0082), top: B:49:0x0053 }] */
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
            goto L45
        L12:
            r7 = move-exception
            goto L53
        L14:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r2
        L1a:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.cl1 r0 = r6.e
            ads_mobile_sdk.iq0 r7 = ads_mobile_sdk.iq0.CUI_NAME_LOAD_NATIVE_ATTRIBUTION_INFO
            ads_mobile_sdk.ql1 r3 = r6.f
            fq1 r4 = r6.g
            java.util.WeakHashMap r5 = ads_mobile_sdk.c33.a
            cw0 r5 = defpackage.cw0.a
            ads_mobile_sdk.p23 r7 = ads_mobile_sdk.c33.a(r7, r5, r1)
            ads_mobile_sdk.cp1 r3 = r3.c     // Catch: java.lang.Throwable -> L4f
            java.lang.String r5 = "attribution"
            r6.a = r7     // Catch: java.lang.Throwable -> L4f
            r6.b = r7     // Catch: java.lang.Throwable -> L4f
            r6.c = r0     // Catch: java.lang.Throwable -> L4f
            r6.d = r1     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r6 = r3.a(r4, r5, r6)     // Catch: java.lang.Throwable -> L4f
            lf0 r1 = defpackage.lf0.a
            if (r6 != r1) goto L42
            return r1
        L42:
            r1 = r7
            r7 = r6
            r6 = r1
        L45:
            ads_mobile_sdk.y51 r7 = (ads_mobile_sdk.y51) r7     // Catch: java.lang.Throwable -> L12
            defpackage.t83.g(r1, r2)
            r0.h = r7
            y44 r6 = defpackage.y44.a
            return r6
        L4f:
            r6 = move-exception
            r1 = r7
            r7 = r6
            r6 = r1
        L53:
            r6.b(r7)     // Catch: java.lang.Throwable -> L6a
            boolean r0 = r7 instanceof defpackage.gm4     // Catch: java.lang.Throwable -> L6a
            if (r0 != 0) goto L82
            r6.a(r7)     // Catch: java.lang.Throwable -> L6a
            boolean r6 = r7 instanceof defpackage.i04     // Catch: java.lang.Throwable -> L6a
            if (r6 != 0) goto L7a
            boolean r6 = r7 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L6a
            if (r6 != 0) goto L72
            boolean r6 = r7 instanceof ads_mobile_sdk.tp0     // Catch: java.lang.Throwable -> L6a
            if (r6 == 0) goto L6c
            throw r7     // Catch: java.lang.Throwable -> L6a
        L6a:
            r6 = move-exception
            goto L83
        L6c:
            ads_mobile_sdk.bp0 r6 = new ads_mobile_sdk.bp0     // Catch: java.lang.Throwable -> L6a
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L6a
            throw r6     // Catch: java.lang.Throwable -> L6a
        L72:
            ads_mobile_sdk.vo0 r6 = new ads_mobile_sdk.vo0     // Catch: java.lang.Throwable -> L6a
            java.util.concurrent.CancellationException r7 = (java.util.concurrent.CancellationException) r7     // Catch: java.lang.Throwable -> L6a
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L6a
            throw r6     // Catch: java.lang.Throwable -> L6a
        L7a:
            ads_mobile_sdk.xq0 r6 = new ads_mobile_sdk.xq0     // Catch: java.lang.Throwable -> L6a
            i04 r7 = (defpackage.i04) r7     // Catch: java.lang.Throwable -> L6a
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L6a
            throw r6     // Catch: java.lang.Throwable -> L6a
        L82:
            throw r7     // Catch: java.lang.Throwable -> L6a
        L83:
            throw r6     // Catch: java.lang.Throwable -> L84
        L84:
            r7 = move-exception
            defpackage.t83.g(r1, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.hl1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
