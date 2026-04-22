package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qa2 extends dv3 implements defpackage.f91 {
    public int a;
    public /* synthetic */ defpackage.j31 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ db2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa2(db2 db2Var, defpackage.ee0 ee0Var) {
        super(3, ee0Var);
        this.d = db2Var;
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        qa2 qa2Var = new qa2(this.d, (defpackage.ee0) obj3);
        qa2Var.b = (defpackage.j31) obj;
        qa2Var.c = (Throwable) obj2;
        return qa2Var.invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        if (r2.emit(r0, r7) == r4) goto L16;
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
            r1 = 2
            r2 = 1
            r3 = 0
            lf0 r4 = defpackage.lf0.a
            if (r0 == 0) goto L1f
            if (r0 == r2) goto L17
            if (r0 != r1) goto L11
            defpackage.wx4.L(r8)
            goto L69
        L11:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r3
        L17:
            java.lang.Throwable r0 = r7.c
            j31 r2 = r7.b
            defpackage.wx4.L(r8)
            goto L3b
        L1f:
            defpackage.wx4.L(r8)
            j31 r8 = r7.b
            java.lang.Throwable r0 = r7.c
            java.lang.String r5 = "Ad failed to load"
            ads_mobile_sdk.fp0.b(r5, r0)
            ads_mobile_sdk.db2 r5 = r7.d
            r7.b = r8
            r7.c = r0
            r7.a = r2
            java.lang.Object r2 = r5.b(r7)
            if (r2 != r4) goto L3a
            goto L68
        L3a:
            r2 = r8
        L3b:
            ads_mobile_sdk.db2 r8 = r7.d
            ads_mobile_sdk.jp0 r5 = new ads_mobile_sdk.jp0
            r6 = 6
            r5.<init>(r0, r3, r3, r6)
            r8.getClass()
            zy1 r8 = new zy1
            ads_mobile_sdk.h61 r0 = r5.a()
            yy1 r0 = r0.a()
            java.lang.String r5 = defpackage.nl1.e(r5)
            r8.<init>(r0, r5, r3)
            ads_mobile_sdk.eb2 r0 = new ads_mobile_sdk.eb2
            r0.<init>(r8)
            r7.b = r3
            r7.c = r3
            r7.a = r1
            java.lang.Object r7 = r2.emit(r0, r7)
            if (r7 != r4) goto L69
        L68:
            return r4
        L69:
            y44 r7 = defpackage.y44.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.qa2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
