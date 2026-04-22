package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xt extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ zt b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt(zt ztVar, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = ztVar;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new xt(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new xt(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            int r0 = r8.a
            y44 r1 = defpackage.y44.a
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            lf0 r6 = defpackage.lf0.a
            if (r0 == 0) goto L24
            if (r0 == r4) goto L20
            if (r0 == r3) goto L1c
            if (r0 != r2) goto L16
            defpackage.wx4.L(r9)
            return r1
        L16:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r5
        L1c:
            defpackage.wx4.L(r9)
            goto L4f
        L20:
            defpackage.wx4.L(r9)
            goto L3f
        L24:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.zt r9 = r8.b
            ads_mobile_sdk.nh r9 = r9.i
            r8.a = r4
            ye0 r0 = r9.a
            ads_mobile_sdk.hh r4 = new ads_mobile_sdk.hh
            r4.<init>(r9, r5)
            java.lang.Object r9 = defpackage.mk5.p0(r0, r4, r8)
            if (r9 != r6) goto L3b
            goto L3c
        L3b:
            r9 = r1
        L3c:
            if (r9 != r6) goto L3f
            goto L83
        L3f:
            ads_mobile_sdk.zt r9 = r8.b
            ads_mobile_sdk.nh r9 = r9.i
            r8.a = r3
            r9.getClass()
            java.lang.Object r9 = ads_mobile_sdk.nh.a(r9, r8)
            if (r9 != r6) goto L4f
            goto L83
        L4f:
            ads_mobile_sdk.mg r9 = (ads_mobile_sdk.mg) r9
            java.lang.String r9 = r9.u()
            r9.getClass()
            int r9 = r9.length()
            ads_mobile_sdk.zt r0 = r8.b
            zv0 r4 = defpackage.zv0.a
            if (r9 <= 0) goto L85
            kf0 r9 = r0.d
            ads_mobile_sdk.vt r7 = new ads_mobile_sdk.vt
            r7.<init>(r0, r5)
            r9.getClass()
            ads_mobile_sdk.q33 r0 = new ads_mobile_sdk.q33
            r0.<init>(r7, r5)
            defpackage.mk5.T(r9, r4, r0, r3)
            ads_mobile_sdk.zt r9 = r8.b
            ads_mobile_sdk.n9 r9 = r9.j
            r8.a = r2
            r9.getClass()
            java.lang.Object r8 = ads_mobile_sdk.n9.b(r9, r8)
            if (r8 != r6) goto L84
        L83:
            return r6
        L84:
            return r1
        L85:
            kf0 r8 = r0.d
            ads_mobile_sdk.wt r9 = new ads_mobile_sdk.wt
            r9.<init>(r0, r5)
            r8.getClass()
            ads_mobile_sdk.q33 r0 = new ads_mobile_sdk.q33
            r0.<init>(r9, r5)
            defpackage.mk5.T(r8, r4, r0, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xt.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
