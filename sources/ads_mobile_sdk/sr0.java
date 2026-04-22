package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sr0 extends dv3 implements defpackage.e91 {
    public bs0 a;
    public int b;
    public final /* synthetic */ bs0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr0(bs0 bs0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.c = bs0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new sr0(this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new sr0(this.c, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (r12 == r4) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            r11 = this;
            int r0 = r11.b
            y44 r1 = defpackage.y44.a
            r2 = 2
            r3 = 1
            lf0 r4 = defpackage.lf0.a
            if (r0 == 0) goto L20
            if (r0 == r3) goto L1b
            if (r0 != r2) goto L14
            ads_mobile_sdk.bs0 r11 = r11.a
            defpackage.wx4.L(r12)
            goto L66
        L14:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r11)
            r11 = 0
            return r11
        L1b:
            defpackage.wx4.L(r12)
        L1e:
            r10 = r11
            goto L51
        L20:
            defpackage.wx4.L(r12)
            ads_mobile_sdk.bs0 r12 = r11.c
            ads_mobile_sdk.u13 r0 = r12.t
            if (r0 == 0) goto L1e
            ads_mobile_sdk.n40 r5 = r12.d
            r11.b = r3
            r5.getClass()
            java.lang.String r7 = r0.a
            int r12 = defpackage.es0.d
            mr4 r12 = r5.c
            r12.getClass()
            long r8 = android.os.SystemClock.elapsedRealtime()
            gs0 r12 = defpackage.gs0.MILLISECONDS
            long r8 = defpackage.as4.H(r8, r12)
            java.lang.String r6 = "awfllc"
            r10 = r11
            java.lang.Object r11 = r5.a(r6, r7, r8, r10)
            if (r11 != r4) goto L4d
            goto L4e
        L4d:
            r11 = r1
        L4e:
            if (r11 != r4) goto L51
            goto L65
        L51:
            ads_mobile_sdk.bs0 r11 = r10.c
            ads_mobile_sdk.u13 r12 = r11.u
            if (r12 != 0) goto L68
            ads_mobile_sdk.n40 r12 = r11.d
            r10.a = r11
            r10.b = r2
            java.lang.String r0 = "native:view_load"
            java.lang.Object r12 = r12.a(r0, r10)
            if (r12 != r4) goto L66
        L65:
            return r4
        L66:
            ads_mobile_sdk.u13 r12 = (ads_mobile_sdk.u13) r12
        L68:
            r11.u = r12
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.sr0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
