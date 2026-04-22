package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uz0 implements l40 {
    public final File a;
    public final xg3 b;
    public final fm1 c;
    public final q d;
    public final AtomicBoolean e;
    public final ad2 f;

    public uz0(File file, xg3 xg3Var, fm1 fm1Var, q qVar) {
        xg3Var.getClass();
        fm1Var.getClass();
        this.a = file;
        this.b = xg3Var;
        this.c = fm1Var;
        this.d = qVar;
        this.e = new AtomicBoolean(false);
        this.f = ll0.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.sk0 r8, defpackage.ge0 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.sz0
            if (r0 == 0) goto L13
            r0 = r9
            sz0 r0 = (defpackage.sz0) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            sz0 r0 = new sz0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.w
            int r1 = r0.y
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L38
            if (r1 != r2) goto L32
            boolean r7 = r0.v
            qz0 r8 = r0.u
            uz0 r0 = r0.t
            defpackage.wx4.L(r9)     // Catch: java.lang.Throwable -> L2c
            goto L6b
        L2c:
            r9 = move-exception
            r6 = r9
            r9 = r7
            r7 = r0
            r0 = r6
            goto L83
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r3
        L38:
            defpackage.wx4.L(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r7.e
            boolean r9 = r9.get()
            if (r9 != 0) goto L95
            ad2 r9 = r7.f
            boolean r9 = r9.f()
            qz0 r1 = new qz0     // Catch: java.lang.Throwable -> L8c
            java.io.File r4 = r7.a     // Catch: java.lang.Throwable -> L8c
            xg3 r5 = r7.b     // Catch: java.lang.Throwable -> L8c
            r1.<init>(r4, r5)     // Catch: java.lang.Throwable -> L8c
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r9)     // Catch: java.lang.Throwable -> L80
            r0.t = r7     // Catch: java.lang.Throwable -> L80
            r0.u = r1     // Catch: java.lang.Throwable -> L80
            r0.v = r9     // Catch: java.lang.Throwable -> L80
            r0.y = r2     // Catch: java.lang.Throwable -> L80
            java.lang.Object r8 = r8.invoke(r1, r4, r0)     // Catch: java.lang.Throwable -> L80
            lf0 r0 = defpackage.lf0.a
            if (r8 != r0) goto L67
            return r0
        L67:
            r0 = r7
            r7 = r9
            r9 = r8
            r8 = r1
        L6b:
            r8.close()     // Catch: java.lang.Throwable -> L70
            r8 = r3
            goto L71
        L70:
            r8 = move-exception
        L71:
            if (r8 != 0) goto L7b
            if (r7 == 0) goto L7a
            ad2 r7 = r0.f
            r7.c(r3)
        L7a:
            return r9
        L7b:
            throw r8     // Catch: java.lang.Throwable -> L7c
        L7c:
            r8 = move-exception
            r9 = r7
            r7 = r0
            goto L8d
        L80:
            r8 = move-exception
            r0 = r8
            r8 = r1
        L83:
            r8.close()     // Catch: java.lang.Throwable -> L87
            goto L8b
        L87:
            r8 = move-exception
            defpackage.sg0.f(r0, r8)     // Catch: java.lang.Throwable -> L8c
        L8b:
            throw r0     // Catch: java.lang.Throwable -> L8c
        L8c:
            r8 = move-exception
        L8d:
            if (r9 == 0) goto L94
            ad2 r7 = r7.f
            r7.c(r3)
        L94:
            throw r8
        L95:
            java.lang.String r7 = "StorageConnection has already been disposed."
            defpackage.xw.p(r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz0.a(sk0, ge0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cf A[Catch: all -> 0x010a, IOException -> 0x010c, TRY_ENTER, TryCatch #2 {all -> 0x010a, blocks: (B:43:0x00cf, B:45:0x00d5, B:47:0x00dd, B:51:0x00e9, B:52:0x0109, B:48:0x00e2, B:59:0x0115, B:68:0x0124, B:70:0x012a, B:71:0x012d, B:66:0x0122, B:65:0x011f, B:33:0x008d, B:34:0x00a9), top: B:80:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0115 A[Catch: all -> 0x010a, IOException -> 0x010c, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x010a, blocks: (B:43:0x00cf, B:45:0x00d5, B:47:0x00dd, B:51:0x00e9, B:52:0x0109, B:48:0x00e2, B:59:0x0115, B:68:0x0124, B:70:0x012a, B:71:0x012d, B:66:0x0122, B:65:0x011f, B:33:0x008d, B:34:0x00a9), top: B:80:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.fl0 r10, defpackage.ge0 r11) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz0.b(fl0, ge0):java.lang.Object");
    }

    @Override // defpackage.l40
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
