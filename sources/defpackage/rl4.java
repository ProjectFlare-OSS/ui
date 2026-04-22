package defpackage;

import ads_mobile_sdk.ng;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface rl4 {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Object a(defpackage.rl4 r5, ads_mobile_sdk.ss0 r6, ads_mobile_sdk.h1 r7, ads_mobile_sdk.hc0 r8, defpackage.ge0 r9) {
        /*
            boolean r0 = r9 instanceof ads_mobile_sdk.dj0
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.dj0 r0 = (ads_mobile_sdk.dj0) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.dj0 r0 = new ads_mobile_sdk.dj0
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.d
            int r1 = r0.f
            y44 r2 = defpackage.y44.a
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 != r3) goto L2d
            ads_mobile_sdk.hc0 r8 = r0.c
            ads_mobile_sdk.h1 r7 = r0.b
            ads_mobile_sdk.ss0 r6 = r0.a
            defpackage.wx4.L(r9)
            goto L76
        L2d:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L34:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.bs0 r9 = r6.a
            r0.a = r6
            r0.b = r7
            r0.c = r8
            r0.f = r3
            r5.getClass()
            fq1 r1 = new fq1
            r1.<init>()
            ads_mobile_sdk.ng r3 = r5.a()
            boolean r3 = r3.d
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "app_muted"
            r1.w(r4, r3)
            ads_mobile_sdk.ng r5 = r5.a()
            float r5 = r5.c
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r3 = "app_volume"
            r1.w(r3, r5)
            java.lang.String r5 = "volume"
            java.lang.Object r5 = r9.a(r1, r5, r0)
            lf0 r9 = defpackage.lf0.a
            if (r5 != r9) goto L72
            goto L73
        L72:
            r5 = r2
        L73:
            if (r5 != r9) goto L76
            return r9
        L76:
            r6.b = r8
            boolean r5 = r7.a0
            if (r5 == 0) goto L96
            ads_mobile_sdk.uy2 r5 = new ads_mobile_sdk.uy2
            android.content.Context r7 = r6.getContext()
            r7.getClass()
            r5.<init>(r7)
            android.widget.FrameLayout$LayoutParams r7 = new android.widget.FrameLayout$LayoutParams
            r8 = 49
            r9 = -2
            r7.<init>(r9, r9, r8)
            r6.addView(r5, r7)
            r6.bringChildToFront(r5)
        L96:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl4.a(rl4, ads_mobile_sdk.ss0, ads_mobile_sdk.h1, ads_mobile_sdk.hc0, ge0):java.lang.Object");
    }

    ng a();
}
