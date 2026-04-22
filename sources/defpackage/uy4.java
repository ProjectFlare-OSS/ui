package defpackage;

import ads_mobile_sdk.x73;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface uy4 {
    static {
        e43 e43Var = rx4.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Object a(defpackage.uy4 r4, defpackage.ge0 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.x73
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.x73 r0 = (ads_mobile_sdk.x73) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ads_mobile_sdk.x73 r0 = new ads_mobile_sdk.x73
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.a
            int r1 = r0.c
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 != r3) goto L26
            defpackage.wx4.L(r5)
            goto L3a
        L26:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r2
        L2c:
            defpackage.wx4.L(r5)
            r0.c = r3
            java.lang.Object r5 = r4.a(r0)
            lf0 r4 = defpackage.lf0.a
            if (r5 != r4) goto L3a
            return r4
        L3a:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L3f
            goto L6a
        L3f:
            e43 r4 = defpackage.rx4.a
            r4.getClass()
            java.util.regex.Pattern r4 = r4.a
            java.util.regex.Matcher r4 = r4.matcher(r5)
            r4.getClass()
            r0 = 0
            boolean r0 = r4.find(r0)
            if (r0 != 0) goto L56
            r0 = r2
            goto L5b
        L56:
            xg0 r0 = new xg0
            r0.<init>(r4, r5)
        L5b:
            if (r0 == 0) goto L6a
            java.util.List r4 = r0.G()
            c42 r4 = (defpackage.c42) r4
            java.lang.Object r4 = r4.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            return r4
        L6a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy4.a(uy4, ge0):java.lang.Object");
    }

    Object a(ge0 ge0Var);

    Object b(ge0 ge0Var);

    default Object a(x73 x73Var) {
        return null;
    }
}
