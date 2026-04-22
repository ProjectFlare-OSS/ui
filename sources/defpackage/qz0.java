package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class qz0 implements l40 {
    public final File a;
    public final xg3 b;
    public final AtomicBoolean c;

    public qz0(File file, xg3 xg3Var) {
        xg3Var.getClass();
        this.a = file;
        this.b = xg3Var;
        this.c = new AtomicBoolean(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [qz0] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, qz0] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [qz0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(defpackage.qz0 r7, defpackage.ge0 r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof defpackage.pz0
            if (r0 == 0) goto L13
            r0 = r8
            pz0 r0 = (defpackage.pz0) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            pz0 r0 = new pz0
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L45
            if (r1 == r3) goto L39
            if (r1 != r2) goto L33
            java.lang.Object r7 = r0.t
            java.io.Closeable r7 = (java.io.Closeable) r7
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L30
            goto L9c
        L30:
            r8 = move-exception
            goto La4
        L33:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r4
        L39:
            java.io.FileInputStream r7 = r0.u
            java.lang.Object r1 = r0.t
            qz0 r1 = (defpackage.qz0) r1
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L43
            goto L6a
        L43:
            r8 = move-exception
            goto L75
        L45:
            defpackage.wx4.L(r8)
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.c
            boolean r8 = r8.get()
            if (r8 != 0) goto Laf
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L7b
            java.io.File r1 = r7.a     // Catch: java.io.FileNotFoundException -> L7b
            r8.<init>(r1)     // Catch: java.io.FileNotFoundException -> L7b
            xg3 r1 = r7.b     // Catch: java.lang.Throwable -> L70
            r0.t = r7     // Catch: java.lang.Throwable -> L70
            r0.u = r8     // Catch: java.lang.Throwable -> L70
            r0.x = r3     // Catch: java.lang.Throwable -> L70
            java.lang.Object r1 = r1.readFrom(r8, r0)     // Catch: java.lang.Throwable -> L70
            if (r1 != r5) goto L66
            goto L98
        L66:
            r6 = r1
            r1 = r7
            r7 = r8
            r8 = r6
        L6a:
            defpackage.t83.g(r7, r4)     // Catch: java.io.FileNotFoundException -> L6e
            return r8
        L6e:
            r7 = r1
            goto L7b
        L70:
            r1 = move-exception
            r6 = r1
            r1 = r7
            r7 = r8
            r8 = r6
        L75:
            throw r8     // Catch: java.lang.Throwable -> L76
        L76:
            r3 = move-exception
            defpackage.t83.g(r7, r8)     // Catch: java.io.FileNotFoundException -> L6e
            throw r3     // Catch: java.io.FileNotFoundException -> L6e
        L7b:
            java.io.File r8 = r7.a
            xg3 r1 = r7.b
            boolean r8 = r8.exists()
            if (r8 == 0) goto Laa
            java.io.FileInputStream r8 = new java.io.FileInputStream
            java.io.File r7 = r7.a
            r8.<init>(r7)
            r0.t = r8     // Catch: java.lang.Throwable -> La0
            r0.u = r4     // Catch: java.lang.Throwable -> La0
            r0.x = r2     // Catch: java.lang.Throwable -> La0
            java.lang.Object r7 = r1.readFrom(r8, r0)     // Catch: java.lang.Throwable -> La0
            if (r7 != r5) goto L99
        L98:
            return r5
        L99:
            r6 = r8
            r8 = r7
            r7 = r6
        L9c:
            defpackage.t83.g(r7, r4)
            return r8
        La0:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        La4:
            throw r8     // Catch: java.lang.Throwable -> La5
        La5:
            r0 = move-exception
            defpackage.t83.g(r7, r8)
            throw r0
        Laa:
            java.lang.Object r7 = r1.getDefaultValue()
            return r7
        Laf:
            java.lang.String r7 = "This scope has already been closed."
            defpackage.xw.p(r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz0.a(qz0, ge0):java.lang.Object");
    }

    @Override // defpackage.l40
    public final void close() {
        this.c.set(true);
    }
}
