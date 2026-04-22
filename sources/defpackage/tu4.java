package defpackage;

import ads_mobile_sdk.w23;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface tu4 {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Object a(defpackage.tu4 r4, java.lang.String r5, ads_mobile_sdk.yw1 r6, defpackage.ge0 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof ads_mobile_sdk.r23
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.r23 r0 = (ads_mobile_sdk.r23) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.r23 r0 = new ads_mobile_sdk.r23
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L32
            if (r1 != r3) goto L2c
            java.lang.String r5 = r0.b
            tu4 r4 = r0.a
            defpackage.wx4.L(r7)     // Catch: java.lang.Exception -> L2a
            return r7
        L2a:
            r6 = move-exception
            goto L45
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r2
        L32:
            defpackage.wx4.L(r7)
            r0.a = r4     // Catch: java.lang.Exception -> L2a
            r0.b = r5     // Catch: java.lang.Exception -> L2a
            r0.e = r3     // Catch: java.lang.Exception -> L2a
            java.lang.Object r4 = r6.invoke(r0)     // Catch: java.lang.Exception -> L2a
            lf0 r5 = defpackage.lf0.a
            if (r4 != r5) goto L44
            return r5
        L44:
            return r4
        L45:
            ads_mobile_sdk.w23 r4 = (ads_mobile_sdk.w23) r4
            r4.a(r5, r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu4.a(tu4, java.lang.String, ads_mobile_sdk.yw1, ge0):java.lang.Object");
    }

    default Object b(String str, o81 o81Var) {
        o81Var.getClass();
        try {
            return o81Var.invoke();
        } catch (Exception e) {
            ((w23) this).a(str, e);
            return null;
        }
    }
}
