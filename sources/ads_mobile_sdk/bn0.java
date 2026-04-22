package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bn0 extends dv3 implements defpackage.e91 {
    public yc2 a;
    public vn0 b;
    public int c;
    public final /* synthetic */ vn0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn0(vn0 vn0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.d = vn0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new bn0(this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new bn0(this.d, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        if (r0.a(r9) == r5) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #1 {all -> 0x007b, blocks: (B:22:0x006a, B:24:0x006e), top: B:38:0x006a }] */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            int r0 = r9.c
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r0 == 0) goto L2c
            if (r0 == r3) goto L28
            if (r0 == r2) goto L1f
            if (r0 != r1) goto L19
            yc2 r9 = r9.a
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L16
            goto L7e
        L16:
            r10 = move-exception
            goto L84
        L19:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r9)
            return r4
        L1f:
            ads_mobile_sdk.vn0 r0 = r9.b
            yc2 r2 = r9.a
            defpackage.wx4.L(r10)
            r10 = r2
            goto L6a
        L28:
            defpackage.wx4.L(r10)
            goto L59
        L2c:
            defpackage.wx4.L(r10)
            ads_mobile_sdk.vn0 r10 = r9.d
            ads_mobile_sdk.cm0 r10 = r10.e
            r10.getClass()
            int r0 = defpackage.es0.d
            r0 = 5
            gs0 r6 = defpackage.gs0.SECONDS
            long r6 = defpackage.as4.G(r0, r6)
            es0 r0 = new es0
            r0.<init>(r6)
            ads_mobile_sdk.pl r6 = ads_mobile_sdk.vl.j
            java.lang.String r7 = "gads:ad_overlay:delay_page_close_timeout_ms"
            java.lang.Object r10 = r10.a(r7, r0, r6)
            es0 r10 = (defpackage.es0) r10
            long r6 = r10.a
            r9.c = r3
            java.lang.Object r10 = defpackage.rx.t(r6, r9)
            if (r10 != r5) goto L59
            goto L7a
        L59:
            ads_mobile_sdk.vn0 r0 = r9.d
            yc2 r10 = r0.y
            r9.a = r10
            r9.b = r0
            r9.c = r2
            java.lang.Object r2 = r10.b(r9)
            if (r2 != r5) goto L6a
            goto L7a
        L6a:
            boolean r2 = r0.B     // Catch: java.lang.Throwable -> L7b
            if (r2 != 0) goto L7d
            r9.a = r10     // Catch: java.lang.Throwable -> L7b
            r9.b = r4     // Catch: java.lang.Throwable -> L7b
            r9.c = r1     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r9 = r0.a(r9)     // Catch: java.lang.Throwable -> L7b
            if (r9 != r5) goto L7d
        L7a:
            return r5
        L7b:
            r9 = move-exception
            goto L87
        L7d:
            r9 = r10
        L7e:
            y44 r10 = defpackage.y44.a     // Catch: java.lang.Throwable -> L16
            r9.c(r4)
            return r10
        L84:
            r8 = r10
            r10 = r9
            r9 = r8
        L87:
            r10.c(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bn0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
