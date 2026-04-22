package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fo5 {
    public static final Logger e = Logger.getLogger(fo5.class.getName());
    public static final boolean f = vs5.e;
    public v15 a;
    public final byte[] b;
    public final int c;
    public int d;

    public fo5(byte[] bArr, int i) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            Locale locale = Locale.US;
            xw.l(pk4.j(length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.b = bArr;
        this.d = 0;
        this.c = i;
    }

    public static int a(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int b(String str) {
        int length;
        try {
            length = zs5.b(str);
        } catch (xs5 unused) {
            length = str.getBytes(bq5.a).length;
        }
        return s(length) + length;
    }

    public static int s(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public final void c(int i, int i2) throws a50 {
        m((i << 3) | i2);
    }

    public final void d(int i, int i2) throws a50 {
        m(i << 3);
        l(i2);
    }

    public final void e(int i, int i2) throws a50 {
        m(i << 3);
        m(i2);
    }

    public final void f(int i, int i2) throws a50 {
        m((i << 3) | 5);
        n(i2);
    }

    public final void g(int i, long j) throws a50 {
        m(i << 3);
        o(j);
    }

    public final void h(int i, long j) throws a50 {
        m((i << 3) | 1);
        p(j);
    }

    public final void i(int i, bo5 bo5Var) throws a50 {
        m((i << 3) | 2);
        j(bo5Var);
    }

    public final void j(bo5 bo5Var) throws a50 {
        m(bo5Var.d());
        q(bo5Var.d(), bo5Var.b);
    }

    public final void k(byte b) throws a50 {
        int i = this.d;
        try {
            int i2 = i + 1;
            try {
                this.b[i] = b;
                this.d = i2;
            } catch (IndexOutOfBoundsException e2) {
                e = e2;
                i = i2;
                throw new a50(i, this.c, 1, e, 6);
            }
        } catch (IndexOutOfBoundsException e3) {
            e = e3;
        }
    }

    public final void l(int i) throws a50 {
        if (i >= 0) {
            m(i);
        } else {
            o(i);
        }
    }

    public final void m(int i) throws a50 {
        int i2;
        int i3 = this.d;
        while (true) {
            int i4 = i & (-128);
            byte[] bArr = this.b;
            if (i4 == 0) {
                i2 = i3 + 1;
                bArr[i3] = (byte) i;
                this.d = i2;
                return;
            } else {
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (i | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e2) {
                    throw new a50(i2, this.c, 1, e2, 6);
                }
            }
            throw new a50(i2, this.c, 1, e2, 6);
        }
    }

    public final void n(int i) throws a50 {
        int i2 = this.d;
        try {
            byte[] bArr = this.b;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.d = i2 + 4;
        } catch (IndexOutOfBoundsException e2) {
            throw new a50(i2, this.c, 4, e2, 6);
        }
    }

    public final void o(long j) throws a50 {
        int i;
        int i2 = this.d;
        byte[] bArr = this.b;
        int i3 = this.c;
        if (!f || i3 - i2 < 10) {
            long j2 = j;
            while ((j2 & (-128)) != 0) {
                int i4 = i2 + 1;
                try {
                    bArr[i2] = (byte) (((int) j2) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    j2 >>>= 7;
                    i2 = i4;
                } catch (IndexOutOfBoundsException e2) {
                    e = e2;
                    i = i4;
                    throw new a50(i, i3, 1, e, 6);
                }
            }
            i = i2 + 1;
            try {
                bArr[i2] = (byte) j2;
            } catch (IndexOutOfBoundsException e3) {
                e = e3;
                throw new a50(i, i3, 1, e, 6);
            }
        } else {
            long j3 = j;
            while ((j3 & (-128)) != 0) {
                vs5.c.b(bArr, vs5.f + i2, (byte) (((int) j3) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS));
                j3 >>>= 7;
                i2++;
            }
            i = i2 + 1;
            vs5.c.b(bArr, vs5.f + ((long) i2), (byte) j3);
        }
        this.d = i;
    }

    public final void p(long j) throws a50 {
        int i = this.d;
        try {
            byte[] bArr = this.b;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.d = i + 8;
        } catch (IndexOutOfBoundsException e2) {
            throw new a50(i, this.c, 8, e2, 6);
        }
    }

    public final void q(int i, byte[] bArr) throws a50 {
        try {
            System.arraycopy(bArr, 0, this.b, this.d, i);
            this.d += i;
        } catch (IndexOutOfBoundsException e2) {
            throw new a50(this.d, this.c, i, e2, 6);
        }
    }

    public final void r(String str) throws a50 {
        int i = this.d;
        try {
            int iS = s(str.length() * 3);
            int iS2 = s(str.length());
            int i2 = this.c;
            byte[] bArr = this.b;
            if (iS2 != iS) {
                m(zs5.b(str));
                int i3 = this.d;
                this.d = zs5.c(str, bArr, i3, i2 - i3);
            } else {
                int i4 = i + iS2;
                this.d = i4;
                int iC = zs5.c(str, bArr, i4, i2 - i4);
                this.d = i;
                m((iC - i) - iS2);
                this.d = iC;
            }
        } catch (IndexOutOfBoundsException e2) {
            throw new a50(e2);
        } catch (xs5 e3) {
            this.d = i;
            e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(bq5.a);
            try {
                int length = bytes.length;
                m(length);
                q(length, bytes);
            } catch (IndexOutOfBoundsException e4) {
                throw new a50(e4);
            }
        }
    }
}
