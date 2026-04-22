package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v23 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ w23 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v23(w23 w23Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = w23Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new v23(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new v23(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (r5.a((defpackage.ee0) r4) == r3) goto L15;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
        /*
            r4 = this;
            int r0 = r4.a
            r1 = 2
            r2 = 1
            lf0 r3 = defpackage.lf0.a
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            if (r0 != r1) goto L10
            defpackage.wx4.L(r5)
            goto L38
        L10:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L17:
            defpackage.wx4.L(r5)
            goto L2b
        L1b:
            defpackage.wx4.L(r5)
            ads_mobile_sdk.w23 r5 = r4.b
            ads_mobile_sdk.eh0 r5 = r5.e
            r4.a = r2
            java.lang.Object r5 = r5.a(r4)
            if (r5 != r3) goto L2b
            goto L37
        L2b:
            ads_mobile_sdk.w23 r5 = r4.b
            ads_mobile_sdk.g33 r5 = r5.d
            r4.a = r1
            java.lang.Object r4 = r5.a(r4)
            if (r4 != r3) goto L38
        L37:
            return r3
        L38:
            y44 r4 = defpackage.y44.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.v23.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
