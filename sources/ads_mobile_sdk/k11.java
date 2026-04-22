package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k11 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ t11 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k11(t11 t11Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = t11Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new k11(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new k11(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (r0.a((defpackage.fq1) null, r6, r5) == r4) goto L17;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            int r0 = r5.a
            r1 = 2
            r2 = 1
            r3 = 0
            lf0 r4 = defpackage.lf0.a
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            if (r0 != r1) goto L11
            defpackage.wx4.L(r6)
            goto L42
        L11:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r3
        L17:
            defpackage.wx4.L(r6)
            goto L29
        L1b:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.t11 r6 = r5.b
            r5.a = r2
            java.lang.Object r6 = r6.j(r5)
            if (r6 != r4) goto L29
            goto L41
        L29:
            ads_mobile_sdk.y21 r6 = (ads_mobile_sdk.y21) r6
            boolean r0 = r6.s()
            if (r0 == 0) goto L42
            ads_mobile_sdk.t11 r0 = r5.b
            java.lang.String r6 = r6.o()
            r5.a = r1
            e6 r1 = ads_mobile_sdk.t11.I
            java.lang.Object r5 = r0.a(r3, r6, r5)
            if (r5 != r4) goto L42
        L41:
            return r4
        L42:
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.k11.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
