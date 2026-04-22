package defpackage;

import ads_mobile_sdk.oq0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface zi4 {
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081 A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:31:0x007a, B:33:0x0081, B:35:0x0088, B:37:0x008c, B:39:0x0090, B:42:0x0093, B:43:0x0098, B:44:0x0099, B:45:0x00a0, B:46:0x00a1, B:47:0x00a8, B:48:0x00a9), top: B:53:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a9 A[Catch: all -> 0x0091, TRY_LEAVE, TryCatch #0 {all -> 0x0091, blocks: (B:31:0x007a, B:33:0x0081, B:35:0x0088, B:37:0x008c, B:39:0x0090, B:42:0x0093, B:43:0x0098, B:44:0x0099, B:45:0x00a0, B:46:0x00a1, B:47:0x00a8, B:48:0x00a9), top: B:53:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Object a(defpackage.zi4 r7, defpackage.ge0 r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof ads_mobile_sdk.zs2
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.zs2 r0 = (ads_mobile_sdk.zs2) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.zs2 r0 = new ads_mobile_sdk.zs2
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            ads_mobile_sdk.p23 r7 = r0.b
            ads_mobile_sdk.p23 r0 = r0.a
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L2a
            goto L65
        L2a:
            r8 = move-exception
            goto L7a
        L2c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r3
        L32:
            defpackage.wx4.L(r8)
            ads_mobile_sdk.iq0 r8 = ads_mobile_sdk.iq0.CUI_NAME_SIGNAL
            java.util.WeakHashMap r1 = ads_mobile_sdk.c33.a
            cw0 r1 = defpackage.cw0.a
            ads_mobile_sdk.p23 r8 = ads_mobile_sdk.c33.a(r8, r1, r2)
            ads_mobile_sdk.p23 r1 = ads_mobile_sdk.c33.a()     // Catch: java.lang.Throwable -> L76
            ads_mobile_sdk.h32 r1 = r1.e()     // Catch: java.lang.Throwable -> L76
            ads_mobile_sdk.ps2 r4 = new ads_mobile_sdk.ps2     // Catch: java.lang.Throwable -> L76
            ads_mobile_sdk.oq0 r5 = r7.a()     // Catch: java.lang.Throwable -> L76
            r6 = 6
            r4.<init>(r5, r3, r6)     // Catch: java.lang.Throwable -> L76
            r1.t = r4     // Catch: java.lang.Throwable -> L76
            r0.a = r8     // Catch: java.lang.Throwable -> L76
            r0.b = r8     // Catch: java.lang.Throwable -> L76
            r0.e = r2     // Catch: java.lang.Throwable -> L76
            java.lang.Object r7 = r7.c(r0)     // Catch: java.lang.Throwable -> L76
            lf0 r0 = defpackage.lf0.a
            if (r7 != r0) goto L62
            return r0
        L62:
            r0 = r8
            r8 = r7
            r7 = r0
        L65:
            ev4 r8 = (defpackage.ev4) r8     // Catch: java.lang.Throwable -> L2a
            boolean r1 = r8 instanceof ads_mobile_sdk.ip0     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L72
            r1 = r8
            ads_mobile_sdk.ip0 r1 = (ads_mobile_sdk.ip0) r1     // Catch: java.lang.Throwable -> L2a
            r2 = 0
            ads_mobile_sdk.r33.a(r1, r2)     // Catch: java.lang.Throwable -> L2a
        L72:
            defpackage.t83.g(r7, r3)
            return r8
        L76:
            r7 = move-exception
            r0 = r8
            r8 = r7
            r7 = r0
        L7a:
            r0.b(r8)     // Catch: java.lang.Throwable -> L91
            boolean r1 = r8 instanceof defpackage.gm4     // Catch: java.lang.Throwable -> L91
            if (r1 != 0) goto La9
            r0.a(r8)     // Catch: java.lang.Throwable -> L91
            boolean r0 = r8 instanceof defpackage.i04     // Catch: java.lang.Throwable -> L91
            if (r0 != 0) goto La1
            boolean r0 = r8 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L91
            if (r0 != 0) goto L99
            boolean r0 = r8 instanceof ads_mobile_sdk.tp0     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L93
            throw r8     // Catch: java.lang.Throwable -> L91
        L91:
            r8 = move-exception
            goto Laa
        L93:
            ads_mobile_sdk.bp0 r0 = new ads_mobile_sdk.bp0     // Catch: java.lang.Throwable -> L91
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L91
            throw r0     // Catch: java.lang.Throwable -> L91
        L99:
            ads_mobile_sdk.vo0 r0 = new ads_mobile_sdk.vo0     // Catch: java.lang.Throwable -> L91
            java.util.concurrent.CancellationException r8 = (java.util.concurrent.CancellationException) r8     // Catch: java.lang.Throwable -> L91
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L91
            throw r0     // Catch: java.lang.Throwable -> L91
        La1:
            ads_mobile_sdk.xq0 r0 = new ads_mobile_sdk.xq0     // Catch: java.lang.Throwable -> L91
            i04 r8 = (defpackage.i04) r8     // Catch: java.lang.Throwable -> L91
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L91
            throw r0     // Catch: java.lang.Throwable -> L91
        La9:
            throw r8     // Catch: java.lang.Throwable -> L91
        Laa:
            throw r8     // Catch: java.lang.Throwable -> Lab
        Lab:
            r0 = move-exception
            defpackage.t83.g(r7, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi4.a(zi4, ge0):java.lang.Object");
    }

    oq0 a();

    Object c(ee0 ee0Var);

    default Object a(ee0 ee0Var) {
        return a(this, (ge0) ee0Var);
    }
}
