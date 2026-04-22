package ads_mobile_sdk;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.mk4;
import defpackage.pk4;
import defpackage.xt4;
import defpackage.xw;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fs extends is {
    public final byte[] c;
    public final int d;
    public int e;

    public fs(byte[] bArr, int i) {
        if (((bArr.length - i) | i) < 0) {
            Locale locale = Locale.US;
            xw.l(pk4.j(bArr.length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.c = bArr;
        this.e = 0;
        this.d = i;
    }

    @Override // ads_mobile_sdk.is
    public final void a(String str) throws defpackage.a50 {
        int i = this.e;
        try {
            int i2 = is.i(str.length() * 3);
            int i3 = is.i(str.length());
            if (i3 != i2) {
                m(m83.a(str));
                byte[] bArr = this.c;
                int i4 = this.e;
                this.e = m83.a.a(str, bArr, i4, bArr.length - i4);
                return;
            }
            int i5 = i + i3;
            this.e = i5;
            byte[] bArr2 = this.c;
            int iA = m83.a.a(str, bArr2, i5, bArr2.length - i5);
            this.e = i;
            m((iA - i) - i3);
            this.e = iA;
        } catch (IndexOutOfBoundsException e) {
            throw new defpackage.a50(e);
        }
    }

    @Override // ads_mobile_sdk.is
    public final void b(int i, go goVar) throws defpackage.a50 {
        g(i, 2);
        m(goVar.size());
        goVar.a(this);
    }

    @Override // ads_mobile_sdk.is
    public final void c(long j) throws defpackage.a50 {
        int i = this.e;
        try {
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
        } catch (IndexOutOfBoundsException e) {
            throw new defpackage.a50(i, this.d, 8, e, 4);
        }
    }

    @Override // ads_mobile_sdk.is
    public final void d(long j) throws defpackage.a50 {
        byte[] bArr;
        int i;
        byte[] bArr2;
        int i2 = this.e;
        if (!is.b || this.d - i2 < 10) {
            while (true) {
                long j2 = j & (-128);
                bArr = this.c;
                if (j2 == 0) {
                    break;
                }
                i = i2 + 1;
                try {
                    bArr[i2] = (byte) (((int) j) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    j >>>= 7;
                    i2 = i;
                } catch (IndexOutOfBoundsException e) {
                    throw new defpackage.a50(i, this.d, 1, e, 4);
                }
                throw new defpackage.a50(i, this.d, 1, e, 4);
            }
            i = i2 + 1;
            bArr[i2] = (byte) j;
        } else {
            while (true) {
                long j3 = j & (-128);
                bArr2 = this.c;
                if (j3 == 0) {
                    break;
                }
                g73.c.a((Object) bArr2, g73.f + i2, (byte) (((int) j) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            g73.c.a((Object) bArr2, g73.f + ((long) i2), (byte) j);
        }
        this.e = i;
    }

    @Override // ads_mobile_sdk.is
    public final void e(int i, int i2) throws defpackage.a50 {
        g(i, 5);
        k(i2);
    }

    @Override // ads_mobile_sdk.is
    public final void f(int i, int i2) throws defpackage.a50 {
        g(i, 0);
        l(i2);
    }

    @Override // ads_mobile_sdk.is
    public final void g(int i, int i2) throws defpackage.a50 {
        m((i << 3) | i2);
    }

    @Override // ads_mobile_sdk.is
    public final void h(int i, int i2) throws defpackage.a50 {
        g(i, 0);
        m(i2);
    }

    @Override // ads_mobile_sdk.is
    public final void k(int i) throws defpackage.a50 {
        int i2 = this.e;
        try {
            byte[] bArr = this.c;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.e = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new defpackage.a50(i2, this.d, 4, e, 4);
        }
    }

    @Override // ads_mobile_sdk.is
    public final void l(int i) throws defpackage.a50 {
        if (i >= 0) {
            m(i);
        } else {
            d(i);
        }
    }

    @Override // ads_mobile_sdk.is
    public final void m(int i) throws defpackage.a50 {
        int i2;
        int i3 = this.e;
        while (true) {
            int i4 = i & (-128);
            byte[] bArr = this.c;
            if (i4 == 0) {
                i2 = i3 + 1;
                bArr[i3] = (byte) i;
                this.e = i2;
                return;
            } else {
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (i | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    throw new defpackage.a50(i2, this.d, 1, e, 4);
                }
            }
            throw new defpackage.a50(i2, this.d, 1, e, 4);
        }
    }

    @Override // ads_mobile_sdk.is
    public final void e(int i, long j) throws defpackage.a50 {
        g(i, 0);
        d(j);
    }

    @Override // ads_mobile_sdk.is
    public final int b() {
        return this.d - this.e;
    }

    @Override // ads_mobile_sdk.is
    public final void b(go goVar) throws defpackage.a50 {
        m(goVar.size());
        goVar.a(this);
    }

    @Override // ads_mobile_sdk.is
    public final void b(mk4 mk4Var) throws defpackage.a50 {
        ro0 ro0Var = (ro0) mk4Var;
        m(ro0Var.a((xt4) null));
        ro0Var.a(this);
    }

    @Override // ads_mobile_sdk.is
    public final void b(String str, int i) throws defpackage.a50 {
        g(i, 2);
        a(str);
    }

    @Override // ads_mobile_sdk.is
    public final void a(int i, boolean z) throws defpackage.a50 {
        g(i, 0);
        a(z ? (byte) 1 : (byte) 0);
    }

    @Override // ads_mobile_sdk.is
    public final void a(byte[] bArr, int i) throws defpackage.a50 {
        m(i);
        try {
            System.arraycopy(bArr, 0, this.c, this.e, i);
            this.e += i;
        } catch (IndexOutOfBoundsException e) {
            throw new defpackage.a50(this.e, this.d, i, e, 4);
        }
    }

    @Override // defpackage.zx4
    public final void a(byte[] bArr, int i, int i2) throws defpackage.a50 {
        try {
            System.arraycopy(bArr, i, this.c, this.e, i2);
            this.e += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new defpackage.a50(this.e, this.d, i2, e, 4);
        }
    }

    @Override // ads_mobile_sdk.is
    public final void a(byte b) throws defpackage.a50 {
        int i = this.e;
        try {
            int i2 = i + 1;
            try {
                this.c[i] = b;
                this.e = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new defpackage.a50(i, this.d, 1, e, 4);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // ads_mobile_sdk.is
    public final void d(int i, long j) throws defpackage.a50 {
        g(i, 1);
        c(j);
    }
}
