package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vt extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ zt b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt(zt ztVar, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = ztVar;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new vt(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new vt(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        if (defpackage.mk5.p0(r8.c, new ads_mobile_sdk.tt(r8, true, null, null), r7) == r4) goto L15;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            int r0 = r7.a
            r1 = 0
            r2 = 2
            r3 = 1
            lf0 r4 = defpackage.lf0.a
            if (r0 == 0) goto L1b
            if (r0 == r3) goto L17
            if (r0 != r2) goto L11
            defpackage.wx4.L(r8)
            goto L5b
        L11:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r1
        L17:
            defpackage.wx4.L(r8)
            goto L49
        L1b:
            defpackage.wx4.L(r8)
            ads_mobile_sdk.zt r8 = r7.b
            ads_mobile_sdk.cm0 r8 = r8.m
            r8.getClass()
            int r0 = defpackage.es0.d
            r0 = 60
            gs0 r5 = defpackage.gs0.SECONDS
            long r5 = defpackage.as4.G(r0, r5)
            es0 r0 = new es0
            r0.<init>(r5)
            ads_mobile_sdk.rl r5 = ads_mobile_sdk.vl.l
            java.lang.String r6 = "gads:cld_fetch_delay_on_cache_hit"
            java.lang.Object r8 = r8.a(r6, r0, r5)
            es0 r8 = (defpackage.es0) r8
            long r5 = r8.a
            r7.a = r3
            java.lang.Object r8 = defpackage.rx.t(r5, r7)
            if (r8 != r4) goto L49
            goto L5a
        L49:
            ads_mobile_sdk.zt r8 = r7.b
            r7.a = r2
            ye0 r0 = r8.c
            ads_mobile_sdk.tt r2 = new ads_mobile_sdk.tt
            r2.<init>(r8, r3, r1, r1)
            java.lang.Object r7 = defpackage.mk5.p0(r0, r2, r7)
            if (r7 != r4) goto L5b
        L5a:
            return r4
        L5b:
            y44 r7 = defpackage.y44.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vt.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
