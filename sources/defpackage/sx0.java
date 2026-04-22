package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sx0 extends q61 {
    public final long b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ oe g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx0(oe oeVar, ap3 ap3Var, long j) {
        super(ap3Var);
        ap3Var.getClass();
        this.g = oeVar;
        this.b = j;
        this.d = true;
        if (j == 0) {
            b(null);
        }
    }

    @Override // defpackage.ap3
    public final long J(ex exVar, long j) throws IOException {
        exVar.getClass();
        if (this.f) {
            xw.p("closed");
            return 0L;
        }
        try {
            long J = this.a.J(exVar, 8192L);
            if (this.d) {
                this.d = false;
            }
            if (J == -1) {
                b(null);
                return -1L;
            }
            long j2 = this.c + J;
            long j3 = this.b;
            if (j3 == -1 || j2 <= j3) {
                this.c = j2;
                if (j2 == j3) {
                    b(null);
                }
                return J;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            throw b(e);
        }
    }

    public final IOException b(IOException iOException) {
        if (this.e) {
            return iOException;
        }
        this.e = true;
        if (iOException == null && this.d) {
            this.d = false;
        }
        return this.g.d(true, false, iOException);
    }

    @Override // defpackage.q61, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f) {
            return;
        }
        this.f = true;
        try {
            super.close();
            b(null);
        } catch (IOException e) {
            throw b(e);
        }
    }
}
