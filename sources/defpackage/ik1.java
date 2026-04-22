package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ik1 implements ap3 {
    public final m13 a;
    public final Inflater b;
    public int c;
    public boolean d;

    public ik1(m13 m13Var, Inflater inflater) {
        this.a = m13Var;
        this.b = inflater;
    }

    @Override // defpackage.ap3
    public final long J(ex exVar, long j) throws IOException {
        long j2;
        Inflater inflater = this.b;
        exVar.getClass();
        while (!this.d) {
            try {
                bf3 bf3VarV = exVar.V(1);
                int iMin = (int) Math.min(8192L, 8192 - bf3VarV.c);
                boolean zNeedsInput = inflater.needsInput();
                m13 m13Var = this.a;
                if (zNeedsInput && !m13Var.b()) {
                    bf3 bf3Var = m13Var.b.a;
                    bf3Var.getClass();
                    int i = bf3Var.c;
                    int i2 = bf3Var.b;
                    int i3 = i - i2;
                    this.c = i3;
                    inflater.setInput(bf3Var.a, i2, i3);
                }
                int iInflate = inflater.inflate(bf3VarV.a, bf3VarV.c, iMin);
                int i4 = this.c;
                if (i4 != 0) {
                    int remaining = i4 - inflater.getRemaining();
                    this.c -= remaining;
                    m13Var.skip(remaining);
                }
                if (iInflate > 0) {
                    bf3VarV.c += iInflate;
                    j2 = iInflate;
                    exVar.b += j2;
                } else {
                    if (bf3VarV.b == bf3VarV.c) {
                        exVar.a = bf3VarV.a();
                        df3.a(bf3VarV);
                    }
                    j2 = 0;
                }
                if (j2 > 0) {
                    return j2;
                }
                if (inflater.finished() || inflater.needsDictionary()) {
                    return -1L;
                }
                if (m13Var.b()) {
                    throw new EOFException("source exhausted prematurely");
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        xw.p("closed");
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.d) {
            return;
        }
        this.b.end();
        this.d = true;
        this.a.close();
    }

    @Override // defpackage.ap3
    public final h04 j() {
        return this.a.a.j();
    }
}
