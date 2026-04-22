package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jl1 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ ql1 b;
    public final /* synthetic */ defpackage.fq1 c;
    public final /* synthetic */ t32 d;
    public final /* synthetic */ cl1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl1(t32 t32Var, cl1 cl1Var, ql1 ql1Var, defpackage.fq1 fq1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = ql1Var;
        this.c = fq1Var;
        this.d = t32Var;
        this.e = cl1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new jl1(this.d, this.e, this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((jl1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a5, code lost:
    
        if (ads_mobile_sdk.ql1.a(r3, r0, r12, r11) == r4) goto L33;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            r11 = this;
            int r0 = r11.a
            r1 = 0
            r2 = 2
            r3 = 1
            lf0 r4 = defpackage.lf0.a
            if (r0 == 0) goto L1c
            if (r0 == r3) goto L18
            if (r0 != r2) goto L12
            defpackage.wx4.L(r12)
            goto Lab
        L12:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r11)
            return r1
        L18:
            defpackage.wx4.L(r12)
            goto L31
        L1c:
            defpackage.wx4.L(r12)
            ads_mobile_sdk.ql1 r12 = r11.b
            ads_mobile_sdk.cp1 r12 = r12.c
            fq1 r0 = r11.c
            ads_mobile_sdk.t32 r5 = r11.d
            r11.a = r3
            java.lang.Object r12 = r12.a(r0, r5, r11)
            if (r12 != r4) goto L31
            goto La7
        L31:
            ads_mobile_sdk.bs0 r12 = (ads_mobile_sdk.bs0) r12
            if (r12 == 0) goto Lab
            ads_mobile_sdk.cl1 r0 = r11.e
            ads_mobile_sdk.ql1 r3 = r11.b
            fq1 r5 = r11.c
            r0.j = r12
            r0.k = r12
            ads_mobile_sdk.zs0 r6 = r12.d()
            r0.l = r6
            ads_mobile_sdk.zs0 r6 = r12.d()
            r0.m = r6
            ads_mobile_sdk.cm0 r6 = r3.f
            r6.getClass()
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            ads_mobile_sdk.fl r8 = ads_mobile_sdk.vl.b
            java.lang.String r9 = "gads:immersive_video_ads:enabled"
            java.lang.Object r6 = r6.a(r9, r7, r8)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto Lab
            java.lang.String r6 = "video"
            fq1 r1 = ads_mobile_sdk.xc1.a(r5, r6, r1)
            if (r1 == 0) goto Lab
            java.lang.String r5 = "flags"
            pp1 r1 = ads_mobile_sdk.xc1.d(r1, r5)
            if (r1 == 0) goto Lab
            java.util.ArrayList r5 = r1.a
            int r5 = r5.size()
            r6 = 0
        L79:
            if (r6 >= r5) goto Lab
            fq1 r7 = ads_mobile_sdk.xc1.a(r1, r6)
            if (r7 != 0) goto L82
            goto La8
        L82:
            java.lang.String r8 = "key"
            java.lang.String r9 = ""
            java.lang.String r8 = ads_mobile_sdk.xc1.a(r7, r8, r9)
            java.lang.String r10 = "afma_video_player_type"
            boolean r8 = defpackage.um1.d(r8, r10)
            if (r8 == 0) goto La8
            java.lang.String r1 = "value"
            java.lang.String r1 = ads_mobile_sdk.xc1.a(r7, r1, r9)     // Catch: java.lang.NumberFormatException -> Lab
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> Lab
            r5 = 3
            if (r1 != r5) goto Lab
            r11.a = r2
            java.lang.Object r11 = ads_mobile_sdk.ql1.a(r3, r0, r12, r11)
            if (r11 != r4) goto Lab
        La7:
            return r4
        La8:
            int r6 = r6 + 1
            goto L79
        Lab:
            y44 r11 = defpackage.y44.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.jl1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
