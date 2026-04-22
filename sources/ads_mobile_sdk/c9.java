package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.q81;
import defpackage.y44;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c9 extends dv3 implements q81 {
    public int a;
    public final /* synthetic */ n9 b;
    public final /* synthetic */ Set c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(n9 n9Var, Set set, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.b = n9Var;
        this.c = set;
    }

    public final defpackage.ee0 create(defpackage.ee0 ee0Var) {
        return new c9(this.b, this.c, ee0Var);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return ((c9) create((defpackage.ee0) obj)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        throw null;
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
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L1a
            r5 = 1
            if (r0 == r5) goto L15
            if (r0 != r1) goto Lf
            defpackage.wx4.L(r6)
            goto L41
        Lf:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r2
        L15:
            defpackage.wx4.L(r6)
            throw r2     // Catch: java.lang.Throwable -> L19
        L19:
            throw r2
        L1a:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.n9 r6 = r5.b
            kf0 r0 = r6.a
            ads_mobile_sdk.b9 r3 = new ads_mobile_sdk.b9
            java.util.Set r4 = r5.c
            r3.<init>(r6, r4, r2)
            r0.getClass()
            ads_mobile_sdk.q33 r6 = new ads_mobile_sdk.q33
            r6.<init>(r3, r2)
            zv0 r2 = defpackage.zv0.a
            nq3 r6 = defpackage.mk5.T(r0, r2, r6, r1)
            r5.a = r1
            java.lang.Object r5 = r6.p(r5)
            lf0 r6 = defpackage.lf0.a
            if (r5 != r6) goto L41
            return r6
        L41:
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.c9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
