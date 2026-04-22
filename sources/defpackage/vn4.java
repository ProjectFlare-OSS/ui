package defpackage;

import ads_mobile_sdk.yg0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vn4 extends yg0 implements iy4 {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.iy4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.f93 r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.gf1
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.gf1 r0 = (ads_mobile_sdk.gf1) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.gf1 r0 = new ads_mobile_sdk.gf1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.b
            int r1 = r0.d
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2e
            if (r1 != r3) goto L28
            vn4 r6 = r0.a
            defpackage.wx4.L(r8)
            goto L7f
        L28:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r2
        L2e:
            defpackage.wx4.L(r8)
            r0.a = r6
            r0.d = r3
            android.graphics.Rect r8 = r7.d
            int r8 = r8.width()
            android.graphics.Rect r0 = r7.d
            int r0 = r0.height()
            boolean r1 = r7.h
            r4 = 0
            if (r1 == 0) goto L58
            android.graphics.Rect r1 = r7.g
            int r1 = r1.height()
            if (r1 != r0) goto L58
            android.graphics.Rect r1 = r7.g
            int r1 = r1.width()
            if (r1 != r8) goto L58
            r1 = r3
            goto L59
        L58:
            r1 = r4
        L59:
            boolean r5 = r7.j
            if (r5 == 0) goto L6f
            android.graphics.Rect r5 = r7.i
            int r5 = r5.height()
            if (r5 != r0) goto L6f
            android.graphics.Rect r7 = r7.i
            int r7 = r7.width()
            if (r7 != r8) goto L6f
            r7 = r3
            goto L70
        L6f:
            r7 = r4
        L70:
            if (r1 == 0) goto L75
            if (r7 == 0) goto L75
            goto L76
        L75:
            r3 = r4
        L76:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            lf0 r7 = defpackage.lf0.a
            if (r8 != r7) goto L7f
            return r7
        L7f:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            if (r7 == 0) goto Lbf
            java.util.Map r7 = r6.b
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L91:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lbf
            java.lang.Object r8 = r7.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r0 = r8.getKey()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r8 = r8.getValue()
            kf0 r1 = r6.a
            ads_mobile_sdk.ff1 r3 = new ads_mobile_sdk.ff1
            java.lang.String r4 = "onMediaViewFullyVisible"
            r3.<init>(r4, r0, r8, r2)
            r1.getClass()
            ads_mobile_sdk.q33 r8 = new ads_mobile_sdk.q33
            r8.<init>(r3, r2)
            r0 = 2
            zv0 r3 = defpackage.zv0.a
            defpackage.mk5.T(r1, r3, r8, r0)
            goto L91
        Lbf:
            y44 r6 = defpackage.y44.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vn4.a(ads_mobile_sdk.f93, ee0):java.lang.Object");
    }
}
