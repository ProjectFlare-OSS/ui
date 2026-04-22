package defpackage;

import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xg1 implements dm3 {
    public final boolean a;
    public final ex b = new ex();
    public boolean c;
    public final /* synthetic */ ah1 d;

    public xg1(ah1 ah1Var, boolean z) {
        this.d = ah1Var;
        this.a = z;
    }

    @Override // defpackage.dm3
    public final void A(ex exVar, long j) {
        byte[] bArr = k74.a;
        ex exVar2 = this.b;
        exVar2.A(exVar, j);
        while (exVar2.b >= 16384) {
            b(false);
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void b(boolean z) {
        long jMin;
        boolean z2;
        ah1 ah1Var = this.d;
        synchronized (ah1Var) {
            ah1Var.l.h();
            while (ah1Var.e >= ah1Var.f && !this.a && !this.c) {
                try {
                    synchronized (ah1Var) {
                        int i = ah1Var.m;
                        if (i != 0) {
                            break;
                        }
                        try {
                            ah1Var.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                } catch (Throwable th) {
                    ah1Var.l.k();
                    throw th;
                }
            }
            ah1Var.l.k();
            ah1Var.b();
            jMin = Math.min(ah1Var.f - ah1Var.e, this.b.b);
            ah1Var.e += jMin;
            z2 = z && jMin == this.b.b;
        }
        this.d.l.h();
        try {
            ah1 ah1Var2 = this.d;
            ah1Var2.b.n(ah1Var2.a, z2, this.b, jMin);
        } finally {
            this.d.l.k();
        }
    }

    @Override // defpackage.dm3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        ah1 ah1Var = this.d;
        byte[] bArr = k74.a;
        synchronized (ah1Var) {
            if (this.c) {
                return;
            }
            synchronized (ah1Var) {
                z = ah1Var.m == 0;
            }
            ah1 ah1Var2 = this.d;
            if (!ah1Var2.j.a) {
                if (this.b.b > 0) {
                    while (this.b.b > 0) {
                        b(true);
                    }
                } else if (z) {
                    ah1Var2.b.n(ah1Var2.a, true, null, 0L);
                }
            }
            synchronized (this.d) {
                this.c = true;
            }
            this.d.b.flush();
            this.d.a();
        }
    }

    @Override // defpackage.dm3, java.io.Flushable
    public final void flush() {
        ah1 ah1Var = this.d;
        byte[] bArr = k74.a;
        synchronized (ah1Var) {
            ah1Var.b();
        }
        while (this.b.b > 0) {
            b(false);
            this.d.b.flush();
        }
    }

    @Override // defpackage.dm3
    public final h04 j() {
        return this.d.l;
    }
}
