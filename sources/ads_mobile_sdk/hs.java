package ads_mobile_sdk;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.ki4;
import defpackage.mk4;
import defpackage.xt4;
import defpackage.xw;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hs extends is {
    public final byte[] c;
    public final int d;
    public int e;
    public final OutputStream f;

    public hs(OutputStream outputStream, int i) {
        if (outputStream == null) {
            ki4.q("out");
            throw null;
        }
        this.f = outputStream;
        if (i < 0) {
            xw.l("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i, 20);
        this.c = new byte[iMax];
        this.d = iMax;
    }

    @Override // ads_mobile_sdk.is
    public final void a(String str) throws IOException {
        int length = str.length() * 3;
        int i = is.i(length);
        int i2 = i + length;
        int i3 = this.d;
        if (i2 > i3) {
            byte[] bArr = new byte[length];
            int iA = m83.a.a(str, bArr, 0, length);
            p(5);
            o(iA);
            b(bArr, 0, iA);
            return;
        }
        int i4 = this.e;
        if (i2 > i3 - i4) {
            this.f.write(this.c, 0, i4);
            this.e = 0;
        }
        int i5 = is.i(str.length());
        int i6 = this.e;
        try {
            if (i5 != i) {
                int iA2 = m83.a(str);
                o(iA2);
                this.e = m83.a.a(str, this.c, this.e, iA2);
                return;
            }
            int i7 = i6 + i5;
            this.e = i7;
            int iA3 = m83.a.a(str, this.c, i7, this.d - i7);
            this.e = i6;
            o((iA3 - i6) - i5);
            this.e = iA3;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new defpackage.a50(e);
        }
    }

    public final void b(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.d;
        int i4 = this.e;
        int i5 = i3 - i4;
        byte[] bArr2 = this.c;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i4, i2);
            this.e += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        int i8 = this.d;
        this.e = i8;
        this.f.write(this.c, 0, i8);
        this.e = 0;
        if (i7 > this.d) {
            this.f.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, this.c, 0, i7);
            this.e = i7;
        }
    }

    @Override // ads_mobile_sdk.is
    public final void c(long j) throws IOException {
        p(8);
        e(j);
    }

    @Override // ads_mobile_sdk.is
    public final void d(int i, long j) throws IOException {
        p(18);
        i(i, 1);
        e(j);
    }

    public final void e(long j) {
        int i = this.e;
        byte[] bArr = this.c;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.e = i + 8;
    }

    public final void f(long j) {
        if (is.b) {
            while (true) {
                long j2 = j & (-128);
                byte[] bArr = this.c;
                if (j2 == 0) {
                    int i = this.e;
                    this.e = i + 1;
                    g73.c.a((Object) bArr, g73.f + ((long) i), (byte) j);
                    return;
                }
                int i2 = this.e;
                this.e = i2 + 1;
                g73.c.a((Object) bArr, g73.f + i2, (byte) (((int) j) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS));
                j >>>= 7;
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                byte[] bArr2 = this.c;
                if (j3 == 0) {
                    int i3 = this.e;
                    this.e = i3 + 1;
                    bArr2[i3] = (byte) j;
                    return;
                } else {
                    int i4 = this.e;
                    this.e = i4 + 1;
                    bArr2[i4] = (byte) (((int) j) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    j >>>= 7;
                }
            }
        }
    }

    @Override // ads_mobile_sdk.is
    public final void g(int i, int i2) throws IOException {
        p(5);
        o((i << 3) | i2);
    }

    @Override // ads_mobile_sdk.is
    public final void h(int i, int i2) throws IOException {
        p(20);
        i(i, 0);
        o(i2);
    }

    public final void i(int i, int i2) {
        o((i << 3) | i2);
    }

    @Override // ads_mobile_sdk.is
    public final void k(int i) throws IOException {
        p(4);
        n(i);
    }

    @Override // ads_mobile_sdk.is
    public final void l(int i) throws IOException {
        if (i >= 0) {
            p(5);
            o(i);
        } else {
            p(10);
            f(i);
        }
    }

    @Override // ads_mobile_sdk.is
    public final void m(int i) throws IOException {
        p(5);
        o(i);
    }

    public final void n(int i) {
        int i2 = this.e;
        byte[] bArr = this.c;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.e = i2 + 4;
    }

    public final void o(int i) {
        if (is.b) {
            while (true) {
                int i2 = i & (-128);
                byte[] bArr = this.c;
                if (i2 == 0) {
                    int i3 = this.e;
                    this.e = i3 + 1;
                    g73.c.a((Object) bArr, g73.f + ((long) i3), (byte) i);
                    return;
                }
                int i4 = this.e;
                this.e = i4 + 1;
                g73.c.a((Object) bArr, g73.f + i4, (byte) (i | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS));
                i >>>= 7;
            }
        } else {
            while (true) {
                int i5 = i & (-128);
                byte[] bArr2 = this.c;
                if (i5 == 0) {
                    int i6 = this.e;
                    this.e = i6 + 1;
                    bArr2[i6] = (byte) i;
                    return;
                } else {
                    int i7 = this.e;
                    this.e = i7 + 1;
                    bArr2[i7] = (byte) (i | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    i >>>= 7;
                }
            }
        }
    }

    public final void p(int i) throws IOException {
        int i2 = this.d;
        int i3 = this.e;
        if (i2 - i3 < i) {
            this.f.write(this.c, 0, i3);
            this.e = 0;
        }
    }

    @Override // ads_mobile_sdk.is
    public final void d(long j) throws IOException {
        p(10);
        f(j);
    }

    @Override // ads_mobile_sdk.is
    public final void b(int i, go goVar) throws IOException {
        g(i, 2);
        b(goVar);
    }

    @Override // ads_mobile_sdk.is
    public final void b(go goVar) throws IOException {
        int size = goVar.size();
        p(5);
        o(size);
        goVar.a(this);
    }

    @Override // ads_mobile_sdk.is
    public final void b(mk4 mk4Var) throws IOException {
        ro0 ro0Var = (ro0) mk4Var;
        int iA = ro0Var.a((xt4) null);
        p(5);
        o(iA);
        ro0Var.a(this);
    }

    @Override // ads_mobile_sdk.is
    public final void b(String str, int i) throws IOException {
        g(i, 2);
        a(str);
    }

    @Override // ads_mobile_sdk.is
    public final int b() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    @Override // ads_mobile_sdk.is
    public final void e(int i, int i2) throws IOException {
        p(14);
        i(i, 5);
        n(i2);
    }

    @Override // ads_mobile_sdk.is
    public final void e(int i, long j) throws IOException {
        p(20);
        i(i, 0);
        f(j);
    }

    @Override // ads_mobile_sdk.is
    public final void f(int i, int i2) throws IOException {
        p(20);
        i(i, 0);
        if (i2 >= 0) {
            o(i2);
        } else {
            f(i2);
        }
    }

    @Override // ads_mobile_sdk.is
    public final void a(int i, boolean z) throws IOException {
        p(11);
        i(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.e;
        this.c[i2] = b;
        this.e = i2 + 1;
    }

    @Override // ads_mobile_sdk.is
    public final void a(byte[] bArr, int i) throws IOException {
        p(5);
        o(i);
        b(bArr, 0, i);
    }

    @Override // defpackage.zx4
    public final void a(byte[] bArr, int i, int i2) throws IOException {
        b(bArr, i, i2);
    }

    @Override // ads_mobile_sdk.is
    public final void a(byte b) throws IOException {
        int i = this.e;
        if (i == this.d) {
            this.f.write(this.c, 0, i);
            this.e = 0;
        }
        int i2 = this.e;
        this.c[i2] = b;
        this.e = i2 + 1;
    }
}
