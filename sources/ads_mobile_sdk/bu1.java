package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.gt4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bu1 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ gt4 c;
    public final /* synthetic */ long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu1(boolean z, gt4 gt4Var, long j, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = z;
        this.c = gt4Var;
        this.d = j;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new bu1(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((bu1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if (r0.a(r4, r6) == r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r0.c(r4, r6) == r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        return r3;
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
            if (r0 == 0) goto L16
            if (r0 == r2) goto L12
            if (r0 != r1) goto Lb
            goto L12
        Lb:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            r6 = 0
            return r6
        L12:
            defpackage.wx4.L(r7)
            goto L37
        L16:
            defpackage.wx4.L(r7)
            boolean r7 = r6.b
            gt4 r0 = r6.c
            lf0 r3 = defpackage.lf0.a
            if (r7 == 0) goto L2c
            long r4 = r6.d
            r6.a = r2
            java.lang.Object r6 = r0.a(r4, r6)
            if (r6 != r3) goto L37
            goto L36
        L2c:
            long r4 = r6.d
            r6.a = r1
            java.lang.Object r6 = r0.c(r4, r6)
            if (r6 != r3) goto L37
        L36:
            return r3
        L37:
            y44 r6 = defpackage.y44.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bu1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
