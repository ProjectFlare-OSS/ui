package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z40 extends d50 {
    public final byte[] d;
    public final int e;
    public int f;

    public z40(byte[] bArr, int i) {
        if (((bArr.length - i) | i) < 0) {
            Locale locale = Locale.US;
            xw.l(pk4.j(bArr.length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.d = bArr;
        this.f = 0;
        this.e = i;
    }

    @Override // defpackage.d50
    public final void i(byte b) throws a50 {
        int i = this.f;
        try {
            int i2 = i + 1;
            try {
                this.d[i] = b;
                this.f = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new a50(i, this.e, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // defpackage.d50
    public final void j(int i, boolean z) throws a50 {
        t(i, 0);
        i(z ? (byte) 1 : (byte) 0);
    }

    @Override // defpackage.d50
    public final void k(int i, ky kyVar) throws a50 {
        t(i, 2);
        v(kyVar.size());
        hy hyVar = (hy) kyVar;
        r(hyVar.d, hyVar.o(), hyVar.size());
    }

    @Override // defpackage.d50
    public final void l(int i, int i2) throws a50 {
        t(i, 5);
        m(i2);
    }

    @Override // defpackage.d50
    public final void m(int i) throws a50 {
        int i2 = this.f;
        try {
            byte[] bArr = this.d;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.f = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new a50(i2, this.e, 4, e);
        }
    }

    @Override // defpackage.d50
    public final void n(int i, long j) throws a50 {
        t(i, 1);
        o(j);
    }

    @Override // defpackage.d50
    public final void o(long j) throws a50 {
        int i = this.f;
        try {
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
        } catch (IndexOutOfBoundsException e) {
            throw new a50(i, this.e, 8, e);
        }
    }

    @Override // defpackage.d50
    public final void p(int i, int i2) throws a50 {
        t(i, 0);
        q(i2);
    }

    @Override // defpackage.d50
    public final void q(int i) throws a50 {
        if (i >= 0) {
            v(i);
        } else {
            x(i);
        }
    }

    @Override // defpackage.d50
    public final void r(byte[] bArr, int i, int i2) throws a50 {
        try {
            System.arraycopy(bArr, i, this.d, this.f, i2);
            this.f += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new a50(this.f, this.e, i2, e);
        }
    }

    @Override // defpackage.d50
    public final void s(int i, String str) throws a50 {
        t(i, 2);
        int i2 = this.f;
        try {
            int iF = d50.f(str.length() * 3);
            int iF2 = d50.f(str.length());
            byte[] bArr = this.d;
            if (iF2 != iF) {
                v(f74.b(str));
                this.f = f74.a.l(str, bArr, this.f, y());
                return;
            }
            int i3 = i2 + iF2;
            this.f = i3;
            int iL = f74.a.l(str, bArr, i3, y());
            this.f = i2;
            v((iL - i2) - iF2);
            this.f = iL;
        } catch (d74 e) {
            this.f = i2;
            h(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new a50(e2);
        }
    }

    @Override // defpackage.d50
    public final void t(int i, int i2) throws a50 {
        v((i << 3) | i2);
    }

    @Override // defpackage.d50
    public final void u(int i, int i2) throws a50 {
        t(i, 0);
        v(i2);
    }

    @Override // defpackage.d50
    public final void v(int i) throws a50 {
        int i2;
        int i3 = this.f;
        while (true) {
            int i4 = i & (-128);
            byte[] bArr = this.d;
            if (i4 == 0) {
                i2 = i3 + 1;
                bArr[i3] = (byte) i;
                this.f = i2;
                return;
            } else {
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (i | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    throw new a50(i2, this.e, 1, e);
                }
            }
            throw new a50(i2, this.e, 1, e);
        }
    }

    @Override // defpackage.d50
    public final void w(int i, long j) throws a50 {
        t(i, 0);
        x(j);
    }

    @Override // defpackage.d50
    public final void x(long j) throws a50 {
        int i;
        int i2 = this.f;
        boolean z = d50.c;
        byte[] bArr = this.d;
        if (!z || y() < 10) {
            while ((j & (-128)) != 0) {
                i = i2 + 1;
                try {
                    bArr[i2] = (byte) (((int) j) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    j >>>= 7;
                    i2 = i;
                } catch (IndexOutOfBoundsException e) {
                    throw new a50(i, this.e, 1, e);
                }
            }
            i = i2 + 1;
            bArr[i2] = (byte) j;
        } else {
            while ((j & (-128)) != 0) {
                e64.k(bArr, i2, (byte) (((int) j) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            e64.k(bArr, i2, (byte) j);
        }
        this.f = i;
    }

    public final int y() {
        return this.e - this.f;
    }
}
