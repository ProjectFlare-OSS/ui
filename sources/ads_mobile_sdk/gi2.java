package ads_mobile_sdk;

import android.net.Uri;
import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gi2 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ ji2 b;
    public final /* synthetic */ Uri c;
    public final /* synthetic */ e2 d;
    public final /* synthetic */ e33 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi2(ji2 ji2Var, Uri uri, e2 e2Var, e33 e33Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = ji2Var;
        this.c = uri;
        this.d = e2Var;
        this.e = e33Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new gi2(this.b, this.c, this.d, this.e, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((gi2) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        if (r6.b.a((ads_mobile_sdk.op0) r7, r2, r4, r6) == r3) goto L22;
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
            if (r0 == 0) goto L1d
            if (r0 == r2) goto L19
            if (r0 != r1) goto L12
            defpackage.wx4.L(r7)     // Catch: java.lang.Exception -> L10
            goto L7c
        L10:
            r7 = move-exception
            goto L5b
        L12:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            r6 = 0
            return r6
        L19:
            defpackage.wx4.L(r7)     // Catch: java.lang.Exception -> L10
            goto L44
        L1d:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.ji2 r7 = r6.b     // Catch: java.lang.Exception -> L10
            android.net.Uri r0 = r6.c     // Catch: java.lang.Exception -> L10
            java.util.Map r7 = ads_mobile_sdk.ji2.a(r7, r0)     // Catch: java.lang.Exception -> L10
            ads_mobile_sdk.ji2 r0 = r6.b     // Catch: java.lang.Exception -> L10
            vl4 r0 = ads_mobile_sdk.ji2.a(r0)     // Catch: java.lang.Exception -> L10
            java.net.URL r4 = new java.net.URL     // Catch: java.lang.Exception -> L10
            android.net.Uri r5 = r6.c     // Catch: java.lang.Exception -> L10
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L10
            r4.<init>(r5)     // Catch: java.lang.Exception -> L10
            r6.a = r2     // Catch: java.lang.Exception -> L10
            r2 = 10
            java.lang.Object r7 = defpackage.vl4.b(r0, r4, r7, r6, r2)     // Catch: java.lang.Exception -> L10
            if (r7 != r3) goto L44
            goto L5a
        L44:
            ev4 r7 = (defpackage.ev4) r7     // Catch: java.lang.Exception -> L10
            boolean r0 = r7 instanceof ads_mobile_sdk.op0     // Catch: java.lang.Exception -> L10
            if (r0 == 0) goto L7c
            ads_mobile_sdk.ji2 r0 = r6.b     // Catch: java.lang.Exception -> L10
            ads_mobile_sdk.op0 r7 = (ads_mobile_sdk.op0) r7     // Catch: java.lang.Exception -> L10
            ads_mobile_sdk.e2 r2 = r6.d     // Catch: java.lang.Exception -> L10
            ads_mobile_sdk.e33 r4 = r6.e     // Catch: java.lang.Exception -> L10
            r6.a = r1     // Catch: java.lang.Exception -> L10
            java.lang.Object r6 = ads_mobile_sdk.ji2.a(r0, r7, r2, r4, r6)     // Catch: java.lang.Exception -> L10
            if (r6 != r3) goto L7c
        L5a:
            return r3
        L5b:
            sp3 r0 = ads_mobile_sdk.fp0.a
            android.net.Uri r6 = r6.c
            java.lang.String r7 = r7.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Error while pinging URL: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = ": "
            r0.append(r6)
            r0.append(r7)
            java.lang.String r6 = r0.toString()
            ads_mobile_sdk.fp0.b(r6)
        L7c:
            y44 r6 = defpackage.y44.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.gi2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
