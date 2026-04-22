package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.q81;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class el2 extends dv3 implements q81 {
    public int a;
    public final /* synthetic */ il2 b;
    public final /* synthetic */ defpackage.rr c;
    public final /* synthetic */ String d;
    public final /* synthetic */ defpackage.k6 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el2(il2 il2Var, defpackage.rr rrVar, String str, defpackage.k6 k6Var, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.b = il2Var;
        this.c = rrVar;
        this.d = str;
        this.e = k6Var;
    }

    public final defpackage.ee0 create(defpackage.ee0 ee0Var) {
        return new el2(this.b, this.c, this.d, this.e, ee0Var);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return ((el2) create((defpackage.ee0) obj)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007e, code lost:
    
        if (defpackage.t83.z(r0, r14) == r4) goto L19;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            r14 = this;
            int r0 = r14.a
            r1 = 2
            r2 = 0
            r3 = 1
            lf0 r4 = defpackage.lf0.a
            if (r0 == 0) goto L1b
            if (r0 == r3) goto L17
            if (r0 != r1) goto L11
            defpackage.wx4.L(r15)
            goto L81
        L11:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r14)
            return r2
        L17:
            defpackage.wx4.L(r15)
            goto L33
        L1b:
            defpackage.wx4.L(r15)
            ads_mobile_sdk.il2 r15 = r14.b
            ads_mobile_sdk.nh r15 = r15.c
            rr r0 = r14.c
            java.lang.String r0 = r0.e()
            java.lang.String r5 = r14.d
            r14.a = r3
            java.lang.Object r15 = r15.a(r0, r5, r14)
            if (r15 != r4) goto L33
            goto L80
        L33:
            r9 = r15
            java.util.Map r9 = (java.util.Map) r9
            ju3 r15 = defpackage.rj2.a()
            ads_mobile_sdk.il2 r6 = r14.b
            rr r8 = r14.c
            java.lang.String r10 = r14.d
            k6 r11 = r14.e
            java.util.ArrayList r0 = new java.util.ArrayList
            int r3 = r9.size()
            r0.<init>(r3)
            java.util.Set r3 = r9.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L53:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L78
            java.lang.Object r5 = r3.next()
            r7 = r5
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            kf0 r13 = r6.f
            ads_mobile_sdk.dl2 r5 = new ads_mobile_sdk.dl2
            r12 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r13.getClass()
            ads_mobile_sdk.q33 r7 = new ads_mobile_sdk.q33
            r7.<init>(r5, r2)
            nq3 r5 = defpackage.mk5.T(r13, r15, r7, r1)
            r0.add(r5)
            goto L53
        L78:
            r14.a = r1
            java.lang.Object r14 = defpackage.t83.z(r0, r14)
            if (r14 != r4) goto L81
        L80:
            return r4
        L81:
            y44 r14 = defpackage.y44.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.el2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
