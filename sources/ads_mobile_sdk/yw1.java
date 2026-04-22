package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.q81;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yw1 extends dv3 implements q81 {
    public int a;
    public final /* synthetic */ ex1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw1(ex1 ex1Var, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.b = ex1Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return new yw1(this.b, (defpackage.ee0) obj).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if (defpackage.mk5.p0(r0, r3, r5) == r4) goto L17;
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
            r1 = 0
            r2 = 2
            r3 = 1
            lf0 r4 = defpackage.lf0.a
            if (r0 == 0) goto L1b
            if (r0 == r3) goto L17
            if (r0 != r2) goto L11
            defpackage.wx4.L(r6)
            goto L3f
        L11:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r1
        L17:
            defpackage.wx4.L(r6)
            goto L2d
        L1b:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.vn r6 = ads_mobile_sdk.un.a
            ads_mobile_sdk.vn r0 = ads_mobile_sdk.vn.ROBOLECTRIC_TEST
            if (r6 == r0) goto L48
            r5.a = r3
            java.lang.Object r6 = defpackage.w22.z(r5)
            if (r6 != r4) goto L2d
            goto L3e
        L2d:
            ads_mobile_sdk.ex1 r6 = r5.b
            ye0 r0 = r6.d
            ads_mobile_sdk.xw1 r3 = new ads_mobile_sdk.xw1
            r3.<init>(r6, r1)
            r5.a = r2
            java.lang.Object r6 = defpackage.mk5.p0(r0, r3, r5)
            if (r6 != r4) goto L3f
        L3e:
            return r4
        L3f:
            ads_mobile_sdk.ex1 r5 = r5.b
            t70 r5 = r5.i
            gp1 r5 = (defpackage.gp1) r5
            r5.a0()
        L48:
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.yw1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
