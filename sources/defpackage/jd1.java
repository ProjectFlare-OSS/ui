package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jd1 implements ap3 {
    public byte a;
    public final m13 b;
    public final Inflater c;
    public final ik1 d;
    public final CRC32 e;

    public jd1(ap3 ap3Var) {
        ap3Var.getClass();
        m13 m13Var = new m13(ap3Var);
        this.b = m13Var;
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        this.d = new ik1(m13Var, inflater);
        this.e = new CRC32();
    }

    public static void b(int i, String str, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3)));
        }
    }

    @Override // defpackage.ap3
    public final long J(ex exVar, long j) throws IOException {
        long j2;
        jd1 jd1Var = this;
        exVar.getClass();
        byte b = jd1Var.a;
        CRC32 crc32 = jd1Var.e;
        m13 m13Var = jd1Var.b;
        if (b == 0) {
            m13Var.O(10L);
            ex exVar2 = m13Var.b;
            byte bQ = exVar2.q(3L);
            boolean z = ((bQ >> 1) & 1) == 1;
            if (z) {
                jd1Var.c(exVar2, 0L, 10L);
            }
            b(8075, "ID1ID2", m13Var.readShort());
            m13Var.skip(8L);
            if (((bQ >> 2) & 1) == 1) {
                m13Var.O(2L);
                if (z) {
                    c(exVar2, 0L, 2L);
                }
                short s = exVar2.readShort();
                long j3 = ((short) (((s & 255) << 8) | ((s & 65280) >>> 8))) & 65535;
                m13Var.O(j3);
                if (z) {
                    c(exVar2, 0L, j3);
                }
                m13Var.skip(j3);
            }
            if (((bQ >> 3) & 1) == 1) {
                long jC = m13Var.c((byte) 0, 0L, Long.MAX_VALUE);
                if (jC == -1) {
                    throw new EOFException();
                }
                if (z) {
                    j2 = 2;
                    c(exVar2, 0L, jC + 1);
                } else {
                    j2 = 2;
                }
                m13Var.skip(jC + 1);
            } else {
                j2 = 2;
            }
            if (((bQ >> 4) & 1) == 1) {
                long j4 = j2;
                long jC2 = m13Var.c((byte) 0, 0L, Long.MAX_VALUE);
                if (jC2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    j2 = j4;
                    jd1Var = this;
                    jd1Var.c(exVar2, 0L, jC2 + 1);
                } else {
                    jd1Var = this;
                    j2 = j4;
                }
                m13Var.skip(jC2 + 1);
            } else {
                jd1Var = this;
            }
            if (z) {
                m13Var.O(j2);
                short s2 = exVar2.readShort();
                b((short) (((s2 & 255) << 8) | ((s2 & 65280) >>> 8)), "FHCRC", (short) crc32.getValue());
                crc32.reset();
            }
            jd1Var.a = (byte) 1;
        }
        if (jd1Var.a == 1) {
            long j5 = exVar.b;
            long J = jd1Var.d.J(exVar, 8192L);
            if (J != -1) {
                jd1Var.c(exVar, j5, J);
                return J;
            }
            jd1Var.a = (byte) 2;
        }
        if (jd1Var.a == 2) {
            b(m13Var.e(), "CRC", (int) crc32.getValue());
            b(m13Var.e(), "ISIZE", (int) jd1Var.c.getBytesWritten());
            jd1Var.a = (byte) 3;
            if (!m13Var.b()) {
                zz0.j("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    public final void c(ex exVar, long j, long j2) {
        bf3 bf3Var = exVar.a;
        bf3Var.getClass();
        while (true) {
            int i = bf3Var.c;
            int i2 = bf3Var.b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            bf3Var = bf3Var.f;
            bf3Var.getClass();
        }
        while (j2 > 0) {
            int i3 = (int) (((long) bf3Var.b) + j);
            int iMin = (int) Math.min(bf3Var.c - i3, j2);
            this.e.update(bf3Var.a, i3, iMin);
            j2 -= (long) iMin;
            bf3Var = bf3Var.f;
            bf3Var.getClass();
            j = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.close();
    }

    @Override // defpackage.ap3
    public final h04 j() {
        return this.b.a.j();
    }
}
