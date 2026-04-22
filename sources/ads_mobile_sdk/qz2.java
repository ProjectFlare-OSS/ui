package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qz2 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ a03 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz2(a03 a03Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = a03Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new qz2(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new qz2(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (r7.q(r6) == r3) goto L15;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            int r0 = r6.a
            r1 = 2
            r2 = 1
            lf0 r3 = defpackage.lf0.a
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            if (r0 != r1) goto L10
            defpackage.wx4.L(r7)
            goto L3a
        L10:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            r6 = 0
            return r6
        L17:
            defpackage.wx4.L(r7)
            goto L2d
        L1b:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.a03 r7 = r6.b
            ads_mobile_sdk.h1 r7 = r7.b
            long r4 = r7.U
            r6.a = r2
            java.lang.Object r7 = defpackage.rx.t(r4, r6)
            if (r7 != r3) goto L2d
            goto L39
        L2d:
            ads_mobile_sdk.a03 r7 = r6.b
            ads_mobile_sdk.e2 r7 = r7.c
            r6.a = r1
            java.lang.Object r6 = r7.q(r6)
            if (r6 != r3) goto L3a
        L39:
            return r3
        L3a:
            y44 r6 = defpackage.y44.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.qz2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
