package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bh1 implements Closeable {
    public static final Logger f = Logger.getLogger(jg1.class.getName());
    public final ox a;
    public final ex b;
    public int c;
    public boolean d;
    public final ag1 e;

    public bh1(l13 l13Var) {
        l13Var.getClass();
        this.a = l13Var;
        ex exVar = new ex();
        this.b = exVar;
        this.c = 16384;
        this.e = new ag1(exVar);
    }

    public final synchronized void b(ci3 ci3Var) {
        try {
            ci3Var.getClass();
            if (this.d) {
                throw new IOException("closed");
            }
            int i = this.c;
            int i2 = ci3Var.a;
            if ((i2 & 32) != 0) {
                i = ci3Var.b[5];
            }
            this.c = i;
            if (((i2 & 2) != 0 ? ci3Var.b[1] : -1) != -1) {
                ag1 ag1Var = this.e;
                int i3 = (i2 & 2) != 0 ? ci3Var.b[1] : -1;
                ag1Var.getClass();
                int iMin = Math.min(i3, 16384);
                int i4 = ag1Var.d;
                if (i4 != iMin) {
                    if (iMin < i4) {
                        ag1Var.b = Math.min(ag1Var.b, iMin);
                    }
                    ag1Var.c = true;
                    ag1Var.d = iMin;
                    int i5 = ag1Var.h;
                    if (iMin < i5) {
                        if (iMin == 0) {
                            be1[] be1VarArr = ag1Var.e;
                            bm.d0(be1VarArr, 0, be1VarArr.length);
                            ag1Var.f = ag1Var.e.length - 1;
                            ag1Var.g = 0;
                            ag1Var.h = 0;
                        } else {
                            ag1Var.a(i5 - iMin);
                        }
                    }
                }
            }
            d(0, 0, 4, 1);
            this.a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(boolean z, int i, ex exVar, int i2) {
        if (this.d) {
            throw new IOException("closed");
        }
        d(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            ox oxVar = this.a;
            exVar.getClass();
            oxVar.A(exVar, i2);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.d = true;
        this.a.close();
    }

    public final void d(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger = f;
        if (logger.isLoggable(level)) {
            logger.fine(jg1.a(false, i, i2, i3, i4));
        }
        if (i2 > this.c) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.c + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            xw.o(pk4.k(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = k74.a;
        ox oxVar = this.a;
        oxVar.getClass();
        oxVar.writeByte((i2 >>> 16) & 255);
        oxVar.writeByte((i2 >>> 8) & 255);
        oxVar.writeByte(i2 & 255);
        oxVar.writeByte(i3 & 255);
        oxVar.writeByte(i4 & 255);
        oxVar.writeInt(i & Integer.MAX_VALUE);
    }

    public final synchronized void e(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        if (this.d) {
            throw new IOException("closed");
        }
        if (nm4.q(i2) == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        d(0, bArr.length + 8, 7, 0);
        this.a.writeInt(i);
        this.a.writeInt(nm4.q(i2));
        if (bArr.length != 0) {
            this.a.write(bArr);
        }
        this.a.flush();
    }

    public final synchronized void flush() {
        if (this.d) {
            throw new IOException("closed");
        }
        this.a.flush();
    }

    public final synchronized void h(boolean z, int i, ArrayList arrayList) {
        if (this.d) {
            throw new IOException("closed");
        }
        this.e.d(arrayList);
        long j = this.b.b;
        long jMin = Math.min(this.c, j);
        int i2 = j == jMin ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        d(i, (int) jMin, 1, i2);
        this.a.A(this.b, jMin);
        if (j > jMin) {
            long j2 = j - jMin;
            while (j2 > 0) {
                long jMin2 = Math.min(this.c, j2);
                j2 -= jMin2;
                d(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                this.a.A(this.b, jMin2);
            }
        }
    }

    public final synchronized void n(int i, int i2, boolean z) {
        if (this.d) {
            throw new IOException("closed");
        }
        d(0, 8, 6, z ? 1 : 0);
        this.a.writeInt(i);
        this.a.writeInt(i2);
        this.a.flush();
    }

    public final synchronized void p(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        if (this.d) {
            throw new IOException("closed");
        }
        if (nm4.q(i2) == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        d(i, 4, 3, 0);
        this.a.writeInt(nm4.q(i2));
        this.a.flush();
    }

    public final synchronized void q(int i, long j) {
        if (this.d) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        d(i, 4, 8, 0);
        this.a.writeInt((int) j);
        this.a.flush();
    }
}
