package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eb1 extends dv3 implements defpackage.e91 {
    public sl0 a;
    public b71 b;
    public int c;
    public final /* synthetic */ tb1 d;
    public final /* synthetic */ b71 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(tb1 tb1Var, b71 b71Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.d = tb1Var;
        this.e = b71Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new eb1(this.d, this.e, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new eb1(this.d, this.e, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x009d, code lost:
    
        if (ads_mobile_sdk.sl0.a(r1, r0, (defpackage.fq1) r11, r10) != r7) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            int r0 = r10.c
            java.lang.String r1 = "consentStringsProvider"
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            lf0 r7 = defpackage.lf0.a
            if (r0 == 0) goto L30
            if (r0 == r5) goto L2c
            if (r0 == r4) goto L28
            if (r0 == r3) goto L20
            if (r0 != r2) goto L1a
            defpackage.wx4.L(r11)
            goto La0
        L1a:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r10)
            return r6
        L20:
            ads_mobile_sdk.b71 r0 = r10.b
            ads_mobile_sdk.sl0 r1 = r10.a
            defpackage.wx4.L(r11)
            goto L8e
        L28:
            defpackage.wx4.L(r11)
            goto L73
        L2c:
            defpackage.wx4.L(r11)
            goto L60
        L30:
            defpackage.wx4.L(r11)
            ads_mobile_sdk.tb1 r11 = r10.d
            ads_mobile_sdk.cm0 r11 = r11.f
            cn4 r11 = r11.s
            r11.getClass()
            int r0 = defpackage.es0.d
            r0 = 60
            gs0 r8 = defpackage.gs0.SECONDS
            long r8 = defpackage.as4.G(r0, r8)
            es0 r0 = new es0
            r0.<init>(r8)
            ads_mobile_sdk.rl r8 = ads_mobile_sdk.vl.l
            java.lang.String r9 = "gads:flag_update_delay_sec"
            java.lang.Object r11 = r11.a(r9, r0, r8)
            es0 r11 = (defpackage.es0) r11
            long r8 = r11.a
            r10.c = r5
            java.lang.Object r11 = defpackage.rx.t(r8, r10)
            if (r11 != r7) goto L60
            goto L9f
        L60:
            ads_mobile_sdk.tb1 r11 = r10.d
            pr4 r11 = r11.p
            if (r11 == 0) goto La7
            ads_mobile_sdk.fw r11 = (ads_mobile_sdk.fw) r11
            t70 r11 = r11.B
            r10.c = r4
            java.lang.Object r11 = r11.p(r10)
            if (r11 != r7) goto L73
            goto L9f
        L73:
            ads_mobile_sdk.tb1 r11 = r10.d
            ads_mobile_sdk.sl0 r0 = r11.i
            ads_mobile_sdk.b71 r4 = r10.e
            pr4 r11 = r11.p
            if (r11 == 0) goto La3
            r10.a = r0
            r10.b = r4
            r10.c = r3
            ads_mobile_sdk.fw r11 = (ads_mobile_sdk.fw) r11
            java.lang.Object r11 = ads_mobile_sdk.fw.d(r11, r10)
            if (r11 != r7) goto L8c
            goto L9f
        L8c:
            r1 = r0
            r0 = r4
        L8e:
            fq1 r11 = (defpackage.fq1) r11
            r10.a = r6
            r10.b = r6
            r10.c = r2
            r1.getClass()
            java.lang.Object r10 = ads_mobile_sdk.sl0.a(r1, r0, r11, r10)
            if (r10 != r7) goto La0
        L9f:
            return r7
        La0:
            y44 r10 = defpackage.y44.a
            return r10
        La3:
            defpackage.um1.w(r1)
            throw r6
        La7:
            defpackage.um1.w(r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.eb1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
