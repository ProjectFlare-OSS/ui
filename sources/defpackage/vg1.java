package defpackage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vg1 implements ap3 {
    public final px a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    public vg1(px pxVar) {
        pxVar.getClass();
        this.a = pxVar;
    }

    @Override // defpackage.ap3
    public final long J(ex exVar, long j) throws IOException {
        int i;
        int i2;
        exVar.getClass();
        do {
            int i3 = this.e;
            px pxVar = this.a;
            if (i3 == 0) {
                pxVar.skip(this.f);
                this.f = 0;
                if ((this.c & 4) == 0) {
                    i = this.d;
                    int iR = k74.r(pxVar);
                    this.e = iR;
                    this.b = iR;
                    int i4 = pxVar.readByte() & 255;
                    this.c = pxVar.readByte() & 255;
                    Logger logger = wg1.d;
                    if (logger.isLoggable(Level.FINE)) {
                        ly lyVar = jg1.a;
                        logger.fine(jg1.a(true, this.d, this.b, i4, this.c));
                    }
                    i2 = pxVar.readInt() & Integer.MAX_VALUE;
                    this.d = i2;
                    if (i4 != 9) {
                        throw new IOException(i4 + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long J = pxVar.J(exVar, Math.min(8192L, i3));
                if (J != -1) {
                    this.e -= (int) J;
                    return J;
                }
            }
            return -1L;
        } while (i2 == i);
        zz0.j("TYPE_CONTINUATION streamId changed");
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.ap3
    public final h04 j() {
        return this.a.j();
    }
}
