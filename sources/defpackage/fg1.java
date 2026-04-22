package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fg1 extends cg1 {
    public long d;
    public final /* synthetic */ ig1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg1(ig1 ig1Var, long j) {
        super(ig1Var);
        this.e = ig1Var;
        this.d = j;
        if (j == 0) {
            b();
        }
    }

    @Override // defpackage.cg1, defpackage.ap3
    public final long J(ex exVar, long j) throws IOException {
        exVar.getClass();
        if (this.b) {
            xw.p("closed");
            return 0L;
        }
        long j2 = this.d;
        if (j2 == 0) {
            return -1L;
        }
        long J = super.J(exVar, Math.min(j2, 8192L));
        if (J == -1) {
            this.e.b.k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            b();
            throw protocolException;
        }
        long j3 = this.d - J;
        this.d = j3;
        if (j3 == 0) {
            b();
        }
        return J;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zS;
        if (this.b) {
            return;
        }
        if (this.d != 0) {
            byte[] bArr = k74.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zS = k74.s(this, 100);
            } catch (IOException unused) {
                zS = false;
            }
            if (!zS) {
                this.e.b.k();
                b();
            }
        }
        this.b = true;
    }
}
