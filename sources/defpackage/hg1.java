package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hg1 extends cg1 {
    public boolean d;

    @Override // defpackage.cg1, defpackage.ap3
    public final long J(ex exVar, long j) throws IOException {
        exVar.getClass();
        if (this.b) {
            xw.p("closed");
            return 0L;
        }
        if (this.d) {
            return -1L;
        }
        long J = super.J(exVar, 8192L);
        if (J != -1) {
            return J;
        }
        this.d = true;
        b();
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        if (!this.d) {
            b();
        }
        this.b = true;
    }
}
