package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rx0 implements dm3 {
    public final dm3 a;
    public final long b;
    public boolean c;
    public long d;
    public boolean e;
    public final /* synthetic */ oe f;

    public rx0(oe oeVar, dm3 dm3Var, long j) {
        dm3Var.getClass();
        this.f = oeVar;
        this.a = dm3Var;
        this.b = j;
    }

    @Override // defpackage.dm3
    public final void A(ex exVar, long j) throws IOException {
        if (this.e) {
            xw.p("closed");
            return;
        }
        long j2 = this.b;
        if (j2 == -1 || this.d + j <= j2) {
            try {
                this.a.A(exVar, j);
                this.d += j;
                return;
            } catch (IOException e) {
                throw c(e);
            }
        }
        throw new ProtocolException("expected " + j2 + " bytes but received " + (this.d + j));
    }

    public final void b() {
        this.a.close();
    }

    public final IOException c(IOException iOException) {
        if (this.c) {
            return iOException;
        }
        this.c = true;
        return this.f.d(false, true, iOException);
    }

    @Override // defpackage.dm3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.e) {
            return;
        }
        this.e = true;
        long j = this.b;
        if (j != -1 && this.d != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            b();
            c(null);
        } catch (IOException e) {
            throw c(e);
        }
    }

    public final void d() {
        this.a.flush();
    }

    @Override // defpackage.dm3, java.io.Flushable
    public final void flush() throws IOException {
        try {
            d();
        } catch (IOException e) {
            throw c(e);
        }
    }

    @Override // defpackage.dm3
    public final h04 j() {
        return this.a.j();
    }

    public final String toString() {
        return rx0.class.getSimpleName() + '(' + this.a + ')';
    }
}
