package ads_mobile_sdk;

import android.webkit.WebResourceRequest;
import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hs0 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ ks0 b;
    public final /* synthetic */ WebResourceRequest c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs0(ks0 ks0Var, WebResourceRequest webResourceRequest, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = ks0Var;
        this.c = webResourceRequest;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new hs0(this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new hs0(this.b, this.c, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (r6.n(r5) == r0) goto L19;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            lf0 r0 = defpackage.lf0.a
            int r1 = r5.a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto L10
            defpackage.wx4.L(r6)
            goto L54
        L10:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L17:
            defpackage.wx4.L(r6)
            goto L3a
        L1b:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.ks0 r6 = r5.b
            ads_mobile_sdk.zl2 r6 = r6.r
            if (r6 == 0) goto L3a
            android.webkit.WebResourceRequest r1 = r5.c
            android.net.Uri r1 = r1.getUrl()
            java.lang.String r1 = r1.toString()
            r1.getClass()
            r5.a = r3
            java.lang.Object r6 = ads_mobile_sdk.zl2.a(r6, r1, r5)
            if (r6 != r0) goto L3a
            goto L53
        L3a:
            ads_mobile_sdk.ks0 r6 = r5.b
            ads_mobile_sdk.oy2 r1 = r6.m
            dr1[] r3 = ads_mobile_sdk.ks0.t
            r4 = 3
            r3 = r3[r4]
            java.lang.Object r6 = r1.getValue(r6, r3)
            lt4 r6 = (defpackage.lt4) r6
            if (r6 == 0) goto L54
            r5.a = r2
            java.lang.Object r5 = r6.n(r5)
            if (r5 != r0) goto L54
        L53:
            return r0
        L54:
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.hs0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
