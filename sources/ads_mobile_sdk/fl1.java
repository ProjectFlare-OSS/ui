package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fl1 extends dv3 implements defpackage.e91 {
    public p23 a;
    public p23 b;
    public cl1 c;
    public int d;
    public final /* synthetic */ cl1 e;
    public final /* synthetic */ ql1 f;
    public final /* synthetic */ defpackage.fq1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl1(cl1 cl1Var, ql1 ql1Var, defpackage.fq1 fq1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.e = cl1Var;
        this.f = ql1Var;
        this.g = fq1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new fl1(this.e, this.f, this.g, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((fl1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f A[Catch: all -> 0x008f, TryCatch #3 {all -> 0x008f, blocks: (B:30:0x0078, B:32:0x007f, B:34:0x0086, B:36:0x008a, B:38:0x008e, B:41:0x0091, B:42:0x0096, B:43:0x0097, B:44:0x009e, B:45:0x009f, B:46:0x00a6, B:47:0x00a7), top: B:58:0x0078 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7 A[Catch: all -> 0x008f, TRY_LEAVE, TryCatch #3 {all -> 0x008f, blocks: (B:30:0x0078, B:32:0x007f, B:34:0x0086, B:36:0x008a, B:38:0x008e, B:41:0x0091, B:42:0x0096, B:43:0x0097, B:44:0x009e, B:45:0x009f, B:46:0x00a6, B:47:0x00a7), top: B:58:0x0078 }] */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            int r0 = r7.d
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L1b
            if (r0 != r2) goto L15
            ads_mobile_sdk.cl1 r0 = r7.c
            ads_mobile_sdk.p23 r1 = r7.b
            ads_mobile_sdk.p23 r7 = r7.a
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L13
            goto L6a
        L13:
            r8 = move-exception
            goto L78
        L15:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r3
        L1b:
            defpackage.wx4.L(r8)
            ads_mobile_sdk.cl1 r0 = r7.e
            ads_mobile_sdk.iq0 r8 = ads_mobile_sdk.iq0.CUI_NAME_LOAD_NATIVE_IMAGE
            ads_mobile_sdk.ql1 r4 = r7.f
            fq1 r5 = r7.g
            java.util.WeakHashMap r6 = ads_mobile_sdk.c33.a
            cw0 r6 = defpackage.cw0.a
            ads_mobile_sdk.p23 r8 = ads_mobile_sdk.c33.a(r8, r6, r2)
            ads_mobile_sdk.cp1 r4 = r4.c     // Catch: java.lang.Throwable -> L74
            java.lang.String r6 = "images"
            r7.a = r8     // Catch: java.lang.Throwable -> L74
            r7.b = r8     // Catch: java.lang.Throwable -> L74
            r7.c = r0     // Catch: java.lang.Throwable -> L74
            r7.d = r2     // Catch: java.lang.Throwable -> L74
            r4.getClass()     // Catch: java.lang.Throwable -> L74
            pp1 r2 = ads_mobile_sdk.xc1.d(r5, r6)     // Catch: java.lang.Throwable -> L74
            if (r2 == 0) goto L61
            java.util.ArrayList r2 = r2.a     // Catch: java.lang.Throwable -> L74
            boolean r5 = r2.isEmpty()     // Catch: java.lang.Throwable -> L74
            if (r5 == 0) goto L4c
            goto L61
        L4c:
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Throwable -> L74
            xp1 r1 = (defpackage.xp1) r1     // Catch: java.lang.Throwable -> L74
            fq1 r1 = ads_mobile_sdk.xc1.a(r1)     // Catch: java.lang.Throwable -> L74
            xd2 r2 = r4.a     // Catch: java.lang.Throwable -> L74
            ud2 r2 = (defpackage.ud2) r2     // Catch: java.lang.Throwable -> L74
            boolean r2 = r2.m     // Catch: java.lang.Throwable -> L74
            java.lang.Object r7 = r4.a(r1, r2, r7)     // Catch: java.lang.Throwable -> L74
            goto L62
        L61:
            r7 = r3
        L62:
            lf0 r1 = defpackage.lf0.a
            if (r7 != r1) goto L67
            return r1
        L67:
            r1 = r8
            r8 = r7
            r7 = r1
        L6a:
            ads_mobile_sdk.a81 r8 = (ads_mobile_sdk.a81) r8     // Catch: java.lang.Throwable -> L13
            defpackage.t83.g(r1, r3)
            r0.f = r8
            y44 r7 = defpackage.y44.a
            return r7
        L74:
            r7 = move-exception
            r1 = r8
            r8 = r7
            r7 = r1
        L78:
            r7.b(r8)     // Catch: java.lang.Throwable -> L8f
            boolean r0 = r8 instanceof defpackage.gm4     // Catch: java.lang.Throwable -> L8f
            if (r0 != 0) goto La7
            r7.a(r8)     // Catch: java.lang.Throwable -> L8f
            boolean r7 = r8 instanceof defpackage.i04     // Catch: java.lang.Throwable -> L8f
            if (r7 != 0) goto L9f
            boolean r7 = r8 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L8f
            if (r7 != 0) goto L97
            boolean r7 = r8 instanceof ads_mobile_sdk.tp0     // Catch: java.lang.Throwable -> L8f
            if (r7 == 0) goto L91
            throw r8     // Catch: java.lang.Throwable -> L8f
        L8f:
            r7 = move-exception
            goto La8
        L91:
            ads_mobile_sdk.bp0 r7 = new ads_mobile_sdk.bp0     // Catch: java.lang.Throwable -> L8f
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L8f
            throw r7     // Catch: java.lang.Throwable -> L8f
        L97:
            ads_mobile_sdk.vo0 r7 = new ads_mobile_sdk.vo0     // Catch: java.lang.Throwable -> L8f
            java.util.concurrent.CancellationException r8 = (java.util.concurrent.CancellationException) r8     // Catch: java.lang.Throwable -> L8f
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L8f
            throw r7     // Catch: java.lang.Throwable -> L8f
        L9f:
            ads_mobile_sdk.xq0 r7 = new ads_mobile_sdk.xq0     // Catch: java.lang.Throwable -> L8f
            i04 r8 = (defpackage.i04) r8     // Catch: java.lang.Throwable -> L8f
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L8f
            throw r7     // Catch: java.lang.Throwable -> L8f
        La7:
            throw r8     // Catch: java.lang.Throwable -> L8f
        La8:
            throw r7     // Catch: java.lang.Throwable -> La9
        La9:
            r8 = move-exception
            defpackage.t83.g(r1, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.fl1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
