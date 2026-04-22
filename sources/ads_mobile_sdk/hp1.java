package ads_mobile_sdk;

import defpackage.yi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hp1 implements yi4 {
    public final e2 a;

    public hp1(e2 e2Var) {
        e2Var.getClass();
        this.a = e2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.yi4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.bs0 r7, java.util.Map r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r7 = r9 instanceof ads_mobile_sdk.gp1
            if (r7 == 0) goto L13
            r7 = r9
            ads_mobile_sdk.gp1 r7 = (ads_mobile_sdk.gp1) r7
            int r0 = r7.e
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r7.e = r0
            goto L18
        L13:
            ads_mobile_sdk.gp1 r7 = new ads_mobile_sdk.gp1
            r7.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r7.c
            int r0 = r7.e
            y44 r1 = defpackage.y44.a
            r2 = 0
            r3 = 2
            r4 = 1
            lf0 r5 = defpackage.lf0.a
            if (r0 == 0) goto L3b
            if (r0 == r4) goto L33
            if (r0 != r3) goto L2d
            defpackage.wx4.L(r9)
            goto L6d
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r2
        L33:
            java.util.Map r8 = r7.b
            ads_mobile_sdk.hp1 r6 = r7.a
            defpackage.wx4.L(r9)
            goto L4d
        L3b:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.e2 r9 = r6.a
            r7.a = r6
            r7.b = r8
            r7.e = r4
            java.lang.Object r9 = r9.n(r7)
            if (r9 != r5) goto L4d
            goto L6c
        L4d:
            java.lang.String r9 = "sccg"
            java.lang.Object r8 = r8.get(r9)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            if (r8 == 0) goto L6d
            int r8 = r8.length()
            if (r8 != 0) goto L5e
            goto L6d
        L5e:
            ads_mobile_sdk.e2 r6 = r6.a
            r7.a = r2
            r7.b = r2
            r7.e = r3
            y44 r6 = r6.e(r7)
            if (r6 != r5) goto L6d
        L6c:
            return r5
        L6d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.hp1.a(ads_mobile_sdk.bs0, java.util.Map, ee0):java.lang.Object");
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_NATIVE_CLICK_RECORDED;
    }
}
