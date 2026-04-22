package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mu5 extends sg0 {
    public static final Logger q = Logger.getLogger(mu5.class.getName());
    public static final boolean r = px5.e;
    public c65 l;
    public final byte[] m;
    public final int n;
    public int o;
    public final OutputStream p;

    public mu5(OutputStream outputStream, int i) {
        if (i < 0) {
            xw.l("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i, 20);
        this.m = new byte[iMax];
        this.n = iMax;
        if (outputStream != null) {
            this.p = outputStream;
        } else {
            ki4.q("out");
            throw null;
        }
    }

    public static int k0(String str) {
        int length;
        try {
            length = rx5.b(str);
        } catch (qx5 unused) {
            length = str.getBytes(tv5.a).length;
        }
        return l0(length) + length;
    }

    public static int l0(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int m0(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public final void A0(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iL0 = l0(length);
            int i = iL0 + length;
            int i2 = this.n;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int iA = rx5.a(str, bArr, 0, length);
                D0(iA);
                G0(iA, bArr);
                return;
            }
            if (i > i2 - this.o) {
                n0();
            }
            int iL02 = l0(str.length());
            int i3 = this.o;
            byte[] bArr2 = this.m;
            try {
                if (iL02 == iL0) {
                    int i4 = i3 + iL02;
                    this.o = i4;
                    int iA2 = rx5.a(str, bArr2, i4, i2 - i4);
                    this.o = i3;
                    r0((iA2 - i3) - iL02);
                    this.o = iA2;
                } else {
                    int iB = rx5.b(str);
                    r0(iB);
                    this.o = rx5.a(str, bArr2, this.o, iB);
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new a50(e);
            } catch (qx5 e2) {
                this.o = i3;
                throw e2;
            }
        } catch (qx5 e3) {
            q.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(tv5.a);
            try {
                int length2 = bytes.length;
                D0(length2);
                G0(length2, bytes);
            } catch (IndexOutOfBoundsException e4) {
                throw new a50(e4);
            }
        }
    }

    public final void B0(int i, int i2) throws IOException {
        D0((i << 3) | i2);
    }

    public final void C0(int i, int i2) throws IOException {
        o0(20);
        r0(i << 3);
        r0(i2);
    }

    public final void D0(int i) throws IOException {
        o0(5);
        r0(i);
    }

    public final void E0(int i, long j) throws IOException {
        o0(20);
        r0(i << 3);
        s0(j);
    }

    public final void F0(long j) throws IOException {
        o0(10);
        s0(j);
    }

    public final void G0(int i, byte[] bArr) throws IOException {
        int i2 = this.o;
        int i3 = this.n;
        int i4 = i3 - i2;
        byte[] bArr2 = this.m;
        if (i4 >= i) {
            System.arraycopy(bArr, 0, bArr2, i2, i);
            this.o += i;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i2, i4);
        this.o = i3;
        n0();
        int i5 = i - i4;
        if (i5 > i3) {
            this.p.write(bArr, i4, i5);
        } else {
            System.arraycopy(bArr, i4, bArr2, 0, i5);
            this.o = i5;
        }
    }

    public final void n0() throws IOException {
        this.p.write(this.m, 0, this.o);
        this.o = 0;
    }

    public final void o0(int i) throws IOException {
        if (this.n - this.o < i) {
            n0();
        }
    }

    public final void p0(int i) {
        int i2 = this.o;
        byte[] bArr = this.m;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.o = i2 + 4;
    }

    public final void q0(long j) {
        int i = this.o;
        byte[] bArr = this.m;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.o = i + 8;
    }

    public final void r0(int i) {
        boolean z = r;
        byte[] bArr = this.m;
        if (z) {
            while (true) {
                int i2 = i & (-128);
                int i3 = this.o;
                if (i2 == 0) {
                    this.o = i3 + 1;
                    byte b = (byte) i;
                    px5.c.g(bArr, px5.f + ((long) i3), b);
                    return;
                }
                this.o = i3 + 1;
                byte b2 = (byte) (i | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                px5.c.g(bArr, px5.f + ((long) i3), b2);
                i >>>= 7;
            }
        } else {
            while (true) {
                int i4 = i & (-128);
                int i5 = this.o;
                if (i4 == 0) {
                    this.o = i5 + 1;
                    bArr[i5] = (byte) i;
                    return;
                } else {
                    this.o = i5 + 1;
                    bArr[i5] = (byte) (i | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    i >>>= 7;
                }
            }
        }
    }

    public final void s0(long j) {
        boolean z = r;
        byte[] bArr = this.m;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i = (int) j;
                int i2 = this.o;
                if (j2 == 0) {
                    this.o = i2 + 1;
                    px5.c.g(bArr, px5.f + ((long) i2), (byte) i);
                    return;
                }
                this.o = i2 + 1;
                byte b = (byte) (i | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                px5.c.g(bArr, px5.f + ((long) i2), b);
                j >>>= 7;
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i3 = (int) j;
                int i4 = this.o;
                if (j3 == 0) {
                    this.o = i4 + 1;
                    bArr[i4] = (byte) i3;
                    return;
                } else {
                    this.o = i4 + 1;
                    bArr[i4] = (byte) (i3 | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    j >>>= 7;
                }
            }
        }
    }

    public final void t0(au5 au5Var) throws IOException {
        D0(au5Var.d());
        G0(au5Var.d(), au5Var.b);
    }

    public final void u0(int i, int i2) throws IOException {
        o0(14);
        r0((i << 3) | 5);
        p0(i2);
    }

    public final void v0(int i) throws IOException {
        o0(4);
        p0(i);
    }

    public final void w0(int i, long j) throws IOException {
        o0(18);
        r0((i << 3) | 1);
        q0(j);
    }

    public final void x0(long j) throws IOException {
        o0(8);
        q0(j);
    }

    public final void y0(int i, int i2) throws IOException {
        o0(20);
        r0(i << 3);
        if (i2 >= 0) {
            r0(i2);
        } else {
            s0(i2);
        }
    }

    public final void z0(int i) throws IOException {
        if (i >= 0) {
            D0(i);
        } else {
            F0(i);
        }
    }
}
