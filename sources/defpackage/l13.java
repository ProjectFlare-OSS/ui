package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l13 implements ox {
    public final dm3 a;
    public final ex b;
    public boolean c;

    public l13(dm3 dm3Var) {
        dm3Var.getClass();
        this.a = dm3Var;
        this.b = new ex();
    }

    @Override // defpackage.dm3
    public final void A(ex exVar, long j) {
        exVar.getClass();
        if (this.c) {
            xw.p("closed");
        } else {
            this.b.A(exVar, j);
            b();
        }
    }

    @Override // defpackage.ox
    public final ox B(long j) {
        if (this.c) {
            xw.p("closed");
            return null;
        }
        this.b.Z(j);
        b();
        return this;
    }

    @Override // defpackage.ox
    public final ox P(long j) {
        if (this.c) {
            xw.p("closed");
            return null;
        }
        this.b.Y(j);
        b();
        return this;
    }

    @Override // defpackage.ox
    public final ox S(ly lyVar) {
        lyVar.getClass();
        if (this.c) {
            xw.p("closed");
            return null;
        }
        lyVar.i(this.b, lyVar.a());
        b();
        return this;
    }

    public final ox b() {
        if (this.c) {
            xw.p("closed");
            return null;
        }
        ex exVar = this.b;
        long jE = exVar.e();
        if (jE > 0) {
            this.a.A(exVar, jE);
        }
        return this;
    }

    @Override // defpackage.dm3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        dm3 dm3Var = this.a;
        if (this.c) {
            return;
        }
        try {
            ex exVar = this.b;
            long j = exVar.b;
            if (j > 0) {
                dm3Var.A(exVar, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            dm3Var.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.ox, defpackage.dm3, java.io.Flushable
    public final void flush() {
        if (this.c) {
            xw.p("closed");
            return;
        }
        ex exVar = this.b;
        long j = exVar.b;
        dm3 dm3Var = this.a;
        if (j > 0) {
            dm3Var.A(exVar, j);
        }
        dm3Var.flush();
    }

    @Override // defpackage.ox
    public final ex i() {
        return this.b;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    @Override // defpackage.dm3
    public final h04 j() {
        return this.a.j();
    }

    public final String toString() {
        return "buffer(" + this.a + ')';
    }

    @Override // defpackage.ox
    public final ox w(int i, byte[] bArr) {
        bArr.getClass();
        if (this.c) {
            xw.p("closed");
            return null;
        }
        this.b.write(bArr, 0, i);
        b();
        return this;
    }

    @Override // defpackage.ox
    public final ox write(byte[] bArr) {
        bArr.getClass();
        if (this.c) {
            xw.p("closed");
            return null;
        }
        this.b.write(bArr, 0, bArr.length);
        b();
        return this;
    }

    @Override // defpackage.ox
    public final ox writeByte(int i) {
        if (this.c) {
            xw.p("closed");
            return null;
        }
        this.b.X(i);
        b();
        return this;
    }

    @Override // defpackage.ox
    public final ox writeInt(int i) {
        if (this.c) {
            xw.p("closed");
            return null;
        }
        this.b.a0(i);
        b();
        return this;
    }

    @Override // defpackage.ox
    public final ox writeShort(int i) {
        if (this.c) {
            xw.p("closed");
            return null;
        }
        this.b.b0(i);
        b();
        return this;
    }

    @Override // defpackage.ox
    public final ox x(String str) {
        str.getClass();
        if (this.c) {
            xw.p("closed");
            return null;
        }
        this.b.d0(str);
        b();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (!this.c) {
            int iWrite = this.b.write(byteBuffer);
            b();
            return iWrite;
        }
        xw.p("closed");
        return 0;
    }
}
