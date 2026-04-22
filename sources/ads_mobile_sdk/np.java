package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class np extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ rp b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np(rp rpVar, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = rpVar;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new np(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new np(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0058 -> B:14:0x005b). Please report as a decompilation issue!!! */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
        /*
            r4 = this;
            int r0 = r4.a
            r1 = 1
            if (r0 == 0) goto L12
            if (r0 != r1) goto Lb
            defpackage.wx4.L(r5)
            goto L5b
        Lb:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L12:
            defpackage.wx4.L(r5)
        L15:
            ads_mobile_sdk.rp r5 = r4.b
            ads_mobile_sdk.cm0 r5 = r5.f
            r5.getClass()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            ads_mobile_sdk.fl r2 = ads_mobile_sdk.vl.b
            java.lang.String r3 = "gads:chrome_variations_refresh_enabled"
            java.lang.Object r5 = r5.a(r3, r0, r2)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L61
            ads_mobile_sdk.rp r5 = r4.b
            ads_mobile_sdk.cm0 r5 = r5.f
            r5.getClass()
            int r0 = defpackage.es0.d
            r0 = 30
            gs0 r2 = defpackage.gs0.MINUTES
            long r2 = defpackage.as4.G(r0, r2)
            es0 r0 = new es0
            r0.<init>(r2)
            ads_mobile_sdk.ql r2 = ads_mobile_sdk.vl.m
            java.lang.String r3 = "gads:chrome_variations_refresh_interval_min"
            java.lang.Object r5 = r5.a(r3, r0, r2)
            es0 r5 = (defpackage.es0) r5
            long r2 = r5.a
            r4.a = r1
            java.lang.Object r5 = defpackage.rx.t(r2, r4)
            lf0 r0 = defpackage.lf0.a
            if (r5 != r0) goto L5b
            return r0
        L5b:
            ads_mobile_sdk.rp r5 = r4.b
            ads_mobile_sdk.rp.a(r5)
            goto L15
        L61:
            y44 r4 = defpackage.y44.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.np.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
