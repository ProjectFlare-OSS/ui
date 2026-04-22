package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rb3 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ ac3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb3(ac3 ac3Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = ac3Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new rb3(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new rb3(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (ads_mobile_sdk.ac3.d(r6, r5) != r4) goto L21;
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
            r1 = 3
            r2 = 2
            r3 = 1
            lf0 r4 = defpackage.lf0.a
            if (r0 == 0) goto L22
            if (r0 == r3) goto L1e
            if (r0 == r2) goto L1a
            if (r0 != r1) goto L13
            defpackage.wx4.L(r6)
            goto L46
        L13:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L1a:
            defpackage.wx4.L(r6)
            goto L3b
        L1e:
            defpackage.wx4.L(r6)
            goto L30
        L22:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.ac3 r6 = r5.b
            r5.a = r3
            java.lang.Object r6 = ads_mobile_sdk.ac3.a(r6, r5)
            if (r6 != r4) goto L30
            goto L45
        L30:
            ads_mobile_sdk.ac3 r6 = r5.b
            r5.a = r2
            java.lang.Object r6 = ads_mobile_sdk.ac3.c(r6, r5)
            if (r6 != r4) goto L3b
            goto L45
        L3b:
            ads_mobile_sdk.ac3 r6 = r5.b
            r5.a = r1
            java.lang.Object r5 = ads_mobile_sdk.ac3.d(r6, r5)
            if (r5 != r4) goto L46
        L45:
            return r4
        L46:
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.rb3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
