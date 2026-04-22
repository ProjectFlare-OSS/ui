package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b42 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ d42 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b42(d42 d42Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = d42Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new b42(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new b42(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (ads_mobile_sdk.d42.a(r7, r6) == r3) goto L15;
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
            goto L54
        L10:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            r6 = 0
            return r6
        L17:
            defpackage.wx4.L(r7)
            goto L49
        L1b:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.d42 r7 = r6.b
            ads_mobile_sdk.cm0 r7 = r7.c
            r7.getClass()
            int r0 = defpackage.es0.d
            r0 = 180(0xb4, float:2.52E-43)
            gs0 r4 = defpackage.gs0.SECONDS
            long r4 = defpackage.as4.G(r0, r4)
            es0 r0 = new es0
            r0.<init>(r4)
            ads_mobile_sdk.rl r4 = ads_mobile_sdk.vl.l
            java.lang.String r5 = "gads:play_prewarm_manager_connection_duration"
            java.lang.Object r7 = r7.a(r5, r0, r4)
            es0 r7 = (defpackage.es0) r7
            long r4 = r7.a
            r6.a = r2
            java.lang.Object r7 = defpackage.rx.t(r4, r6)
            if (r7 != r3) goto L49
            goto L53
        L49:
            ads_mobile_sdk.d42 r7 = r6.b
            r6.a = r1
            java.lang.Object r6 = ads_mobile_sdk.d42.a(r7, r6)
            if (r6 != r3) goto L54
        L53:
            return r3
        L54:
            y44 r6 = defpackage.y44.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.b42.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
