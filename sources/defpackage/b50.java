package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b50 extends d50 {
    public final byte[] d;
    public final int e;
    public int f;
    public final ByteArrayOutputStream g;

    public b50(ByteArrayOutputStream byteArrayOutputStream, int i) {
        if (i < 0) {
            xw.l("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i, 20);
        this.d = new byte[iMax];
        this.e = iMax;
        this.g = byteArrayOutputStream;
    }

    public final void A(int i, int i2) {
        B((i << 3) | i2);
    }

    public final void B(int i) {
        boolean z = d50.c;
        byte[] bArr = this.d;
        if (z) {
            while (true) {
                int i2 = i & (-128);
                int i3 = this.f;
                if (i2 == 0) {
                    this.f = i3 + 1;
                    e64.k(bArr, i3, (byte) i);
                    return;
                } else {
                    this.f = i3 + 1;
                    e64.k(bArr, i3, (byte) (i | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS));
                    i >>>= 7;
                }
            }
        } else {
            while (true) {
                int i4 = i & (-128);
                int i5 = this.f;
                if (i4 == 0) {
                    this.f = i5 + 1;
                    bArr[i5] = (byte) i;
                    return;
                } else {
                    this.f = i5 + 1;
                    bArr[i5] = (byte) (i | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    i >>>= 7;
                }
            }
        }
    }

    public final void C(long j) {
        boolean z = d50.c;
        byte[] bArr = this.d;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i = this.f;
                if (j2 == 0) {
                    this.f = i + 1;
                    e64.k(bArr, i, (byte) j);
                    return;
                } else {
                    this.f = i + 1;
                    e64.k(bArr, i, (byte) (((int) j) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i2 = this.f;
                if (j3 == 0) {
                    this.f = i2 + 1;
                    bArr[i2] = (byte) j;
                    return;
                } else {
                    this.f = i2 + 1;
                    bArr[i2] = (byte) (((int) j) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    j >>>= 7;
                }
            }
        }
    }

    public final void D() throws IOException {
        this.g.write(this.d, 0, this.f);
        this.f = 0;
    }

    public final void E(int i) throws IOException {
        if (this.e - this.f < i) {
            D();
        }
    }

    public final void F(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f;
        int i4 = this.e;
        int i5 = i4 - i3;
        byte[] bArr2 = this.d;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f = i4;
        D();
        if (i7 > i4) {
            this.g.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f = i7;
        }
    }

    @Override // defpackage.d50
    public final void i(byte b) throws IOException {
        if (this.f == this.e) {
            D();
        }
        int i = this.f;
        this.d[i] = b;
        this.f = i + 1;
    }

    @Override // defpackage.d50
    public final void j(int i, boolean z) throws IOException {
        E(11);
        A(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.f;
        this.d[i2] = b;
        this.f = i2 + 1;
    }

    @Override // defpackage.d50
    public final void k(int i, ky kyVar) throws IOException {
        t(i, 2);
        v(kyVar.size());
        hy hyVar = (hy) kyVar;
        r(hyVar.d, hyVar.o(), hyVar.size());
    }

    @Override // defpackage.d50
    public final void l(int i, int i2) throws IOException {
        E(14);
        A(i, 5);
        y(i2);
    }

    @Override // defpackage.d50
    public final void m(int i) throws IOException {
        E(4);
        y(i);
    }

    @Override // defpackage.d50
    public final void n(int i, long j) throws IOException {
        E(18);
        A(i, 1);
        z(j);
    }

    @Override // defpackage.d50
    public final void o(long j) throws IOException {
        E(8);
        z(j);
    }

    @Override // defpackage.d50
    public final void p(int i, int i2) throws IOException {
        E(20);
        A(i, 0);
        if (i2 >= 0) {
            B(i2);
        } else {
            C(i2);
        }
    }

    @Override // defpackage.d50
    public final void q(int i) throws IOException {
        if (i >= 0) {
            v(i);
        } else {
            x(i);
        }
    }

    @Override // defpackage.d50
    public final void r(byte[] bArr, int i, int i2) throws IOException {
        F(bArr, i, i2);
    }

    @Override // defpackage.d50
    public final void s(int i, String str) throws IOException {
        t(i, 2);
        try {
            int length = str.length() * 3;
            int iF = d50.f(length);
            int i2 = iF + length;
            int i3 = this.e;
            if (i2 > i3) {
                byte[] bArr = new byte[length];
                int iL = f74.a.l(str, bArr, 0, length);
                v(iL);
                F(bArr, 0, iL);
                return;
            }
            if (i2 > i3 - this.f) {
                D();
            }
            int iF2 = d50.f(str.length());
            int i4 = this.f;
            byte[] bArr2 = this.d;
            try {
                if (iF2 != iF) {
                    int iB = f74.b(str);
                    B(iB);
                    this.f = f74.a.l(str, bArr2, this.f, iB);
                    return;
                }
                int i5 = i4 + iF2;
                this.f = i5;
                int iL2 = f74.a.l(str, bArr2, i5, i3 - i5);
                this.f = i4;
                B((iL2 - i4) - iF2);
                this.f = iL2;
            } catch (d74 e) {
                this.f = i4;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new a50(e2);
            }
        } catch (d74 e3) {
            h(str, e3);
        }
    }

    @Override // defpackage.d50
    public final void t(int i, int i2) throws IOException {
        v((i << 3) | i2);
    }

    @Override // defpackage.d50
    public final void u(int i, int i2) throws IOException {
        E(20);
        A(i, 0);
        B(i2);
    }

    @Override // defpackage.d50
    public final void v(int i) throws IOException {
        E(5);
        B(i);
    }

    @Override // defpackage.d50
    public final void w(int i, long j) throws IOException {
        E(20);
        A(i, 0);
        C(j);
    }

    @Override // defpackage.d50
    public final void x(long j) throws IOException {
        E(10);
        C(j);
    }

    public final void y(int i) {
        int i2 = this.f;
        byte[] bArr = this.d;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.f = i2 + 4;
    }

    public final void z(long j) {
        int i = this.f;
        byte[] bArr = this.d;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.f = i + 8;
    }
}
