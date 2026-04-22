package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vx1 extends dv3 implements defpackage.e91 {
    public dy1 a;
    public int b;
    public final /* synthetic */ dy1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx1(dy1 dy1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.c = dy1Var;
    }

    public static final void a(dy1 dy1Var, boolean z) {
        defpackage.kf0 kf0Var = dy1Var.c;
        ux1 ux1Var = new ux1(dy1Var, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(ux1Var, null), 2);
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new vx1(this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new vx1(this.c, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (ads_mobile_sdk.qy1.a(r9, r1, r8) == r7) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ad, code lost:
    
        if (r9.a(r8) != r7) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ba, code lost:
    
        if (r9.a(r8) == r7) goto L33;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            int r0 = r8.b
            r1 = 0
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 1
            r6 = 2
            lf0 r7 = defpackage.lf0.a
            if (r0 == 0) goto L2d
            if (r0 == r5) goto L29
            if (r0 == r6) goto L24
            if (r0 == r4) goto L1d
            if (r0 == r3) goto L24
            if (r0 != r2) goto L17
            goto L24
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r1
        L1d:
            ads_mobile_sdk.dy1 r0 = r8.a
            defpackage.wx4.L(r9)
            goto La1
        L24:
            defpackage.wx4.L(r9)
            goto Lbd
        L29:
            defpackage.wx4.L(r9)
            goto L41
        L2d:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.dy1 r9 = r8.c
            ads_mobile_sdk.qy1 r9 = r9.g
            r8.b = r5
            r9.getClass()
            java.lang.Object r9 = ads_mobile_sdk.qy1.a(r9, r8)
            if (r9 != r7) goto L41
            goto Lbc
        L41:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            ads_mobile_sdk.dy1 r0 = r8.c
            if (r9 == 0) goto L5e
            ads_mobile_sdk.qy1 r9 = r0.g
            nx4 r1 = new nx4
            r1.<init>(r0)
            r8.b = r6
            r9.getClass()
            java.lang.Object r8 = ads_mobile_sdk.qy1.a(r9, r1, r8)
            if (r8 != r7) goto Lbd
            goto Lbc
        L5e:
            xq4 r9 = r0.i
            if (r9 == 0) goto Lb0
            ads_mobile_sdk.ex1 r2 = r0.e
            r2.getClass()
            tu4 r2 = r2.f
            ads_mobile_sdk.tw1 r5 = new ads_mobile_sdk.tw1
            r5.<init>(r9)
            java.lang.String r9 = "FinishOmidSession"
            java.lang.Object r9 = r2.b(r9, r5)
            y44 r9 = (defpackage.y44) r9
            r0.i = r1
            ads_mobile_sdk.cm0 r9 = r0.a
            r9.getClass()
            int r2 = defpackage.es0.d
            gs0 r2 = defpackage.gs0.SECONDS
            long r5 = defpackage.as4.G(r6, r2)
            es0 r2 = new es0
            r2.<init>(r5)
            ads_mobile_sdk.pl r5 = ads_mobile_sdk.vl.j
            java.lang.String r6 = "gads:omid:destroy_webview_delay"
            java.lang.Object r9 = r9.a(r6, r2, r5)
            es0 r9 = (defpackage.es0) r9
            long r5 = r9.a
            r8.a = r0
            r8.b = r4
            java.lang.Object r9 = defpackage.rx.t(r5, r8)
            if (r9 != r7) goto La1
            goto Lbc
        La1:
            ads_mobile_sdk.ss0 r9 = r0.f
            ads_mobile_sdk.bs0 r9 = r9.a
            r8.a = r1
            r8.b = r3
            java.lang.Object r8 = r9.a(r8)
            if (r8 != r7) goto Lbd
            goto Lbc
        Lb0:
            ads_mobile_sdk.ss0 r9 = r0.f
            ads_mobile_sdk.bs0 r9 = r9.a
            r8.b = r2
            java.lang.Object r8 = r9.a(r8)
            if (r8 != r7) goto Lbd
        Lbc:
            return r7
        Lbd:
            y44 r8 = defpackage.y44.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vx1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
