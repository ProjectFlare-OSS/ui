package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mm implements ap3 {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Object c;

    public mm(InputStream inputStream, h04 h04Var) {
        inputStream.getClass();
        this.b = inputStream;
        this.c = h04Var;
    }

    @Override // defpackage.ap3
    public final long J(ex exVar, long j) throws IOException {
        int i = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        exVar.getClass();
        switch (i) {
            case 0:
                ro3 ro3Var = (ro3) obj;
                mm mmVar = (mm) obj2;
                ro3Var.h();
                try {
                    long J = mmVar.J(exVar, 8192L);
                    if (ro3Var.i()) {
                        throw ro3Var.k(null);
                    }
                    return J;
                } catch (IOException e) {
                    if (ro3Var.i()) {
                        throw ro3Var.k(e);
                    }
                    throw e;
                } finally {
                    ro3Var.i();
                }
            default:
                try {
                    ((h04) obj2).f();
                    bf3 bf3VarV = exVar.V(1);
                    int i2 = ((InputStream) obj).read(bf3VarV.a, bf3VarV.c, (int) Math.min(8192L, 8192 - bf3VarV.c));
                    if (i2 == -1) {
                        if (bf3VarV.b == bf3VarV.c) {
                            exVar.a = bf3VarV.a();
                            df3.a(bf3VarV);
                        }
                        return -1L;
                    }
                    bf3VarV.c += i2;
                    long j2 = i2;
                    exVar.b += j2;
                    return j2;
                } catch (AssertionError e2) {
                    if (vl5.z(e2)) {
                        throw new IOException(e2);
                    }
                    throw e2;
                }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ro3 ro3Var = (ro3) obj;
                mm mmVar = (mm) this.c;
                ro3Var.h();
                try {
                    mmVar.close();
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
                ((InputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.ap3
    public final h04 j() {
        switch (this.a) {
            case 0:
                return (ro3) this.b;
            default:
                return (h04) this.c;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "AsyncTimeout.source(" + ((mm) this.c) + ')';
            default:
                return "source(" + ((InputStream) this.b) + ')';
        }
    }

    public mm(ro3 ro3Var, mm mmVar) {
        this.b = ro3Var;
        this.c = mmVar;
    }
}
