package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yz0 extends qz0 {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Object r5, defpackage.ge0 r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.xz0
            if (r0 == 0) goto L13
            r0 = r6
            xz0 r0 = (defpackage.xz0) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            xz0 r0 = new xz0
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.x
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            java.io.FileOutputStream r4 = r0.u
            java.io.FileOutputStream r5 = r0.t
            defpackage.wx4.L(r6)     // Catch: java.lang.Throwable -> L2a
            goto L5c
        L2a:
            r4 = move-exception
            goto L6b
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L32:
            defpackage.wx4.L(r6)
            java.util.concurrent.atomic.AtomicBoolean r6 = r4.c
            boolean r6 = r6.get()
            if (r6 != 0) goto L71
            java.io.FileOutputStream r6 = new java.io.FileOutputStream
            java.io.File r1 = r4.a
            r6.<init>(r1)
            xg3 r4 = r4.b     // Catch: java.lang.Throwable -> L69
            dx r1 = new dx     // Catch: java.lang.Throwable -> L69
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L69
            r0.t = r6     // Catch: java.lang.Throwable -> L69
            r0.u = r6     // Catch: java.lang.Throwable -> L69
            r0.x = r2     // Catch: java.lang.Throwable -> L69
            java.lang.Object r4 = r4.writeTo(r5, r1, r0)     // Catch: java.lang.Throwable -> L69
            lf0 r5 = defpackage.lf0.a
            if (r4 != r5) goto L5a
            return r5
        L5a:
            r4 = r6
            r5 = r4
        L5c:
            java.io.FileDescriptor r4 = r4.getFD()     // Catch: java.lang.Throwable -> L2a
            r4.sync()     // Catch: java.lang.Throwable -> L2a
            defpackage.t83.g(r5, r3)
            y44 r4 = defpackage.y44.a
            return r4
        L69:
            r4 = move-exception
            r5 = r6
        L6b:
            throw r4     // Catch: java.lang.Throwable -> L6c
        L6c:
            r6 = move-exception
            defpackage.t83.g(r5, r4)
            throw r6
        L71:
            java.lang.String r4 = "This scope has already been closed."
            defpackage.xw.p(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.b(java.lang.Object, ge0):java.lang.Object");
    }
}
