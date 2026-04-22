package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m13 implements px {
    public final ap3 a;
    public final ex b;
    public boolean c;

    public m13(ap3 ap3Var) {
        ap3Var.getClass();
        this.a = ap3Var;
        this.b = new ex();
    }

    @Override // defpackage.px
    public final boolean D(long j) {
        ex exVar;
        if (j < 0) {
            xw.o(pk4.m(j, "byteCount < 0: "));
            return false;
        }
        if (this.c) {
            xw.p("closed");
            return false;
        }
        do {
            exVar = this.b;
            if (exVar.b >= j) {
                return true;
            }
        } while (this.a.J(exVar, 8192L) != -1);
        return false;
    }

    @Override // defpackage.px
    public final long F(ex exVar) {
        ex exVar2;
        long j = 0;
        while (true) {
            ap3 ap3Var = this.a;
            exVar2 = this.b;
            if (ap3Var.J(exVar2, 8192L) == -1) {
                break;
            }
            long jE = exVar2.e();
            if (jE > 0) {
                j += jE;
                exVar.A(exVar2, jE);
            }
        }
        long j2 = exVar2.b;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        exVar.A(exVar2, j2);
        return j3;
    }

    @Override // defpackage.px
    public final String H() {
        return s(Long.MAX_VALUE);
    }

    @Override // defpackage.ap3
    public final long J(ex exVar, long j) {
        exVar.getClass();
        if (j < 0) {
            xw.o(pk4.m(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.c) {
            xw.p("closed");
            return 0L;
        }
        ex exVar2 = this.b;
        if (exVar2.b == 0 && this.a.J(exVar2, 8192L) == -1) {
            return -1L;
        }
        return exVar2.J(exVar, Math.min(j, exVar2.b));
    }

    @Override // defpackage.px
    public final int L(gl2 gl2Var) throws EOFException {
        gl2Var.getClass();
        if (this.c) {
            xw.p("closed");
            return 0;
        }
        while (true) {
            ex exVar = this.b;
            int iB = b.b(exVar, gl2Var, true);
            if (iB != -2) {
                if (iB != -1) {
                    exVar.skip(gl2Var.a[iB].a());
                    return iB;
                }
            } else if (this.a.J(exVar, 8192L) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // defpackage.px
    public final void O(long j) throws EOFException {
        if (!D(j)) {
            throw new EOFException();
        }
    }

    @Override // defpackage.px
    public final long Q() throws EOFException {
        ex exVar;
        byte bQ;
        O(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zD = D(i2);
            exVar = this.b;
            if (!zD) {
                break;
            }
            bQ = exVar.q(i);
            if ((bQ < 48 || bQ > 57) && ((bQ < 97 || bQ > 102) && (bQ < 65 || bQ > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            n52.m(16);
            n52.m(16);
            String string = Integer.toString(bQ, 16);
            string.getClass();
            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
        }
        return exVar.Q();
    }

    @Override // defpackage.px
    public final InputStream T() {
        return new cx(this, 1);
    }

    public final boolean b() {
        if (this.c) {
            xw.p("closed");
            return false;
        }
        ex exVar = this.b;
        return exVar.n() && this.a.J(exVar, 8192L) == -1;
    }

    public final long c(byte b, long j, long j2) {
        if (this.c) {
            xw.p("closed");
            return 0L;
        }
        if (0 > j2) {
            xw.o(pk4.m(j2, "fromIndex=0 toIndex="));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            ex exVar = this.b;
            byte b2 = b;
            long j3 = j2;
            long jU = exVar.u(b2, jMax, j3);
            if (jU != -1) {
                return jU;
            }
            long j4 = exVar.b;
            if (j4 >= j3 || this.a.J(exVar, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.close();
        this.b.c();
    }

    public final long d(ly lyVar) {
        long j;
        long j2;
        long j3;
        int i;
        int i2;
        int i3;
        int i4;
        lyVar.getClass();
        long j4 = 0;
        if (this.c) {
            xw.p("closed");
            return 0L;
        }
        long jMax = 0;
        while (true) {
            lyVar.getClass();
            ex exVar = this.b;
            if (jMax >= j4) {
                bf3 bf3Var = exVar.a;
                if (bf3Var == null) {
                    j = j4;
                    j3 = -1;
                    j2 = -1;
                } else {
                    long j5 = exVar.b;
                    int i5 = 0;
                    if (j5 - jMax < jMax) {
                        while (j5 > jMax) {
                            bf3Var = bf3Var.g;
                            bf3Var.getClass();
                            j5 -= (long) (bf3Var.c - bf3Var.b);
                            j4 = j4;
                        }
                        j = j4;
                        if (lyVar.a() == 2) {
                            byte bD = lyVar.d(0);
                            byte bD2 = lyVar.d(1);
                            long j6 = jMax;
                            while (j5 < exVar.b) {
                                byte[] bArr = bf3Var.a;
                                j2 = -1;
                                i3 = (int) ((((long) bf3Var.b) + j6) - j5);
                                int i6 = bf3Var.c;
                                while (i3 < i6) {
                                    byte b = bArr[i3];
                                    if (b == bD || b == bD2) {
                                        i4 = bf3Var.b;
                                        j3 = ((long) (i3 - i4)) + j5;
                                        break;
                                    }
                                    i3++;
                                }
                                j6 = j5 + ((long) (bf3Var.c - bf3Var.b));
                                bf3Var = bf3Var.f;
                                bf3Var.getClass();
                                j5 = j6;
                            }
                            j2 = -1;
                            j3 = j2;
                        } else {
                            j2 = -1;
                            byte[] bArrC = lyVar.c();
                            long j7 = jMax;
                            while (j5 < exVar.b) {
                                byte[] bArr2 = bf3Var.a;
                                i3 = (int) ((((long) bf3Var.b) + j7) - j5);
                                int i7 = bf3Var.c;
                                while (i3 < i7) {
                                    byte b2 = bArr2[i3];
                                    int length = bArrC.length;
                                    for (int i8 = i5; i8 < length; i8++) {
                                        if (b2 == bArrC[i8]) {
                                            i4 = bf3Var.b;
                                            j3 = ((long) (i3 - i4)) + j5;
                                            break;
                                        }
                                    }
                                    i3++;
                                    i5 = 0;
                                }
                                j7 = ((long) (bf3Var.c - bf3Var.b)) + j5;
                                bf3Var = bf3Var.f;
                                bf3Var.getClass();
                                j5 = j7;
                                i5 = 0;
                            }
                            j3 = j2;
                        }
                    } else {
                        j = j4;
                        j2 = -1;
                        while (true) {
                            long j8 = ((long) (bf3Var.c - bf3Var.b)) + j4;
                            if (j8 > jMax) {
                                break;
                            }
                            bf3Var = bf3Var.f;
                            bf3Var.getClass();
                            j4 = j8;
                        }
                        if (lyVar.a() == 2) {
                            byte bD3 = lyVar.d(0);
                            byte bD4 = lyVar.d(1);
                            long j9 = jMax;
                            while (j4 < exVar.b) {
                                byte[] bArr3 = bf3Var.a;
                                i = (int) ((((long) bf3Var.b) + j9) - j4);
                                int i9 = bf3Var.c;
                                while (i < i9) {
                                    byte b3 = bArr3[i];
                                    if (b3 == bD3 || b3 == bD4) {
                                        i2 = bf3Var.b;
                                        j3 = ((long) (i - i2)) + j4;
                                        break;
                                    }
                                    i++;
                                }
                                j9 = ((long) (bf3Var.c - bf3Var.b)) + j4;
                                bf3Var = bf3Var.f;
                                bf3Var.getClass();
                                j4 = j9;
                            }
                            j3 = j2;
                        } else {
                            int i10 = 0;
                            byte[] bArrC2 = lyVar.c();
                            long j10 = jMax;
                            while (j4 < exVar.b) {
                                byte[] bArr4 = bf3Var.a;
                                i = (int) ((((long) bf3Var.b) + j10) - j4);
                                int i11 = bf3Var.c;
                                while (i < i11) {
                                    byte b4 = bArr4[i];
                                    int length2 = bArrC2.length;
                                    for (int i12 = i10; i12 < length2; i12++) {
                                        if (b4 == bArrC2[i12]) {
                                            i2 = bf3Var.b;
                                            j3 = ((long) (i - i2)) + j4;
                                            break;
                                        }
                                    }
                                    i++;
                                    i10 = 0;
                                }
                                j10 = ((long) (bf3Var.c - bf3Var.b)) + j4;
                                bf3Var = bf3Var.f;
                                bf3Var.getClass();
                                j4 = j10;
                                i10 = 0;
                            }
                            j3 = j2;
                        }
                    }
                }
            } else {
                j = j4;
                j2 = -1;
                xw.o(pk4.m(jMax, "fromIndex < 0: "));
                j3 = j;
            }
            if (j3 != j2) {
                return j3;
            }
            long j11 = exVar.b;
            if (this.a.J(exVar, 8192L) == j2) {
                return j2;
            }
            jMax = Math.max(jMax, j11);
            j4 = j;
        }
    }

    public final int e() throws EOFException {
        O(4L);
        int i = this.b.readInt();
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    @Override // defpackage.px
    public final ly f(long j) throws EOFException {
        O(j);
        return this.b.f(j);
    }

    @Override // defpackage.px, defpackage.ox
    public final ex i() {
        return this.b;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    @Override // defpackage.ap3
    public final h04 j() {
        return this.a.j();
    }

    @Override // defpackage.px
    public final byte[] m() {
        ap3 ap3Var = this.a;
        ex exVar = this.b;
        exVar.W(ap3Var);
        return exVar.E(exVar.b);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        ex exVar = this.b;
        if (exVar.b == 0 && this.a.J(exVar, 8192L) == -1) {
            return -1;
        }
        return exVar.read(byteBuffer);
    }

    @Override // defpackage.px
    public final byte readByte() throws EOFException {
        O(1L);
        return this.b.readByte();
    }

    @Override // defpackage.px
    public final int readInt() throws EOFException {
        O(4L);
        return this.b.readInt();
    }

    @Override // defpackage.px
    public final short readShort() throws EOFException {
        O(2L);
        return this.b.readShort();
    }

    @Override // defpackage.px
    public final String s(long j) throws EOFException {
        if (j < 0) {
            xw.o(pk4.m(j, "limit < 0: "));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jC = c((byte) 10, 0L, j2);
        ex exVar = this.b;
        if (jC != -1) {
            return b.a(exVar, jC);
        }
        if (j2 < Long.MAX_VALUE && D(j2) && exVar.q(j2 - 1) == 13 && D(j2 + 1) && exVar.q(j2) == 10) {
            return b.a(exVar, j2);
        }
        ex exVar2 = new ex();
        exVar.h(exVar2, 0L, Math.min(32L, exVar.b));
        throw new EOFException("\\n not found: limit=" + Math.min(exVar.b, j) + " content=" + exVar2.f(exVar2.b).b() + (char) 8230);
    }

    @Override // defpackage.px
    public final void skip(long j) throws EOFException {
        if (this.c) {
            xw.p("closed");
            return;
        }
        while (j > 0) {
            ex exVar = this.b;
            if (exVar.b == 0 && this.a.J(exVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, exVar.b);
            exVar.skip(jMin);
            j -= jMin;
        }
    }

    public final String toString() {
        return "buffer(" + this.a + ')';
    }

    @Override // defpackage.px
    public final String z(Charset charset) {
        ap3 ap3Var = this.a;
        ex exVar = this.b;
        exVar.W(ap3Var);
        return exVar.K(exVar.b, charset);
    }
}
