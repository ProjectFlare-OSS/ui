package defpackage;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c73 implements Closeable {
    public b73 a;

    public final byte[] b() throws IOException {
        long jD = d();
        if (jD > 2147483647L) {
            zz0.j(pk4.m(jD, "Cannot buffer entire body for content length: "));
            return null;
        }
        px pxVarH = h();
        try {
            byte[] bArrM = pxVarH.m();
            pxVarH.close();
            int length = bArrM.length;
            if (jD == -1 || jD == length) {
                return bArrM;
            }
            throw new IOException("Content-Length (" + jD + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.nio.charset.Charset c() {
        /*
            r6 = this;
            e72 r6 = r6.e()
            if (r6 == 0) goto L33
            java.nio.charset.Charset r0 = defpackage.e20.a
            java.lang.String[] r6 = r6.c
            int r1 = r6.length
            int r1 = r1 + (-1)
            r2 = 2
            r3 = 0
            int r1 = defpackage.rx.A(r3, r1, r2)
            if (r1 < 0) goto L29
        L15:
            r2 = r6[r3]
            java.lang.String r4 = "charset"
            r5 = 1
            boolean r2 = defpackage.is3.G(r2, r4, r5)
            if (r2 == 0) goto L24
            int r3 = r3 + r5
            r6 = r6[r3]
            goto L2a
        L24:
            if (r3 == r1) goto L29
            int r3 = r3 + 2
            goto L15
        L29:
            r6 = 0
        L2a:
            if (r6 != 0) goto L2d
            goto L31
        L2d:
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r6)     // Catch: java.lang.IllegalArgumentException -> L31
        L31:
            if (r0 != 0) goto L35
        L33:
            java.nio.charset.Charset r0 = defpackage.e20.a
        L35:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c73.c():java.nio.charset.Charset");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        k74.c(h());
    }

    public abstract long d();

    public abstract e72 e();

    public abstract px h();
}
