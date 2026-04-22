package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lm implements dm3 {
    public final /* synthetic */ int a = 1;
    public final ro3 b;
    public final Object c;

    public lm(OutputStream outputStream, ro3 ro3Var) {
        this.c = outputStream;
        this.b = ro3Var;
    }

    @Override // defpackage.dm3
    public final void A(ex exVar, long j) throws IOException {
        long j2;
        int i = this.a;
        Object obj = this.c;
        ro3 ro3Var = this.b;
        switch (i) {
            case 0:
                jw.h(exVar.b, 0L, j);
                for (long j3 = j; j3 > 0; j3 -= j2) {
                    bf3 bf3Var = exVar.a;
                    bf3Var.getClass();
                    j2 = 0;
                    while (true) {
                        if (j2 < 65536) {
                            j2 += (long) (bf3Var.c - bf3Var.b);
                            if (j2 >= j3) {
                                j2 = j3;
                            } else {
                                bf3Var = bf3Var.f;
                                bf3Var.getClass();
                            }
                        }
                    }
                    lm lmVar = (lm) obj;
                    ro3Var.h();
                    try {
                        lmVar.A(exVar, j2);
                        if (ro3Var.i()) {
                            throw ro3Var.k(null);
                        }
                    } catch (IOException e) {
                        if (!ro3Var.i()) {
                            throw e;
                        }
                        throw ro3Var.k(e);
                    } finally {
                        ro3Var.i();
                    }
                }
                return;
            default:
                jw.h(exVar.b, 0L, j);
                long j4 = j;
                while (j4 > 0) {
                    ro3Var.f();
                    bf3 bf3Var2 = exVar.a;
                    bf3Var2.getClass();
                    int iMin = (int) Math.min(j4, bf3Var2.c - bf3Var2.b);
                    ((OutputStream) obj).write(bf3Var2.a, bf3Var2.b, iMin);
                    int i2 = bf3Var2.b + iMin;
                    bf3Var2.b = i2;
                    long j5 = iMin;
                    j4 -= j5;
                    exVar.b -= j5;
                    if (i2 == bf3Var2.c) {
                        exVar.a = bf3Var2.a();
                        df3.a(bf3Var2);
                    }
                }
                return;
        }
    }

    @Override // defpackage.dm3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                lm lmVar = (lm) obj;
                ro3 ro3Var = this.b;
                ro3Var.h();
                try {
                    lmVar.close();
                    if (ro3Var.i()) {
                        throw ro3Var.k(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!ro3Var.i()) {
                        throw e;
                    }
                    throw ro3Var.k(e);
                } finally {
                    ro3Var.i();
                }
            default:
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.dm3, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                lm lmVar = (lm) obj;
                ro3 ro3Var = this.b;
                ro3Var.h();
                try {
                    lmVar.flush();
                    if (ro3Var.i()) {
                        throw ro3Var.k(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!ro3Var.i()) {
                        throw e;
                    }
                    throw ro3Var.k(e);
                } finally {
                    ro3Var.i();
                }
            default:
                ((OutputStream) obj).flush();
                return;
        }
    }

    @Override // defpackage.dm3
    public final h04 j() {
        int i = this.a;
        return this.b;
    }

    public final String toString() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                return "AsyncTimeout.sink(" + ((lm) obj) + ')';
            default:
                return "sink(" + ((OutputStream) obj) + ')';
        }
    }

    public lm(ro3 ro3Var, lm lmVar) {
        this.b = ro3Var;
        this.c = lmVar;
    }
}
