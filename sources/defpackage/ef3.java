package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ef3 extends ly {
    public final transient byte[][] e;
    public final transient int[] f;

    public ef3(byte[][] bArr, int[] iArr) {
        super(ly.d.a);
        this.e = bArr;
        this.f = iArr;
    }

    @Override // defpackage.ly
    public final int a() {
        return this.f[this.e.length - 1];
    }

    @Override // defpackage.ly
    public final String b() {
        return new ly(j()).b();
    }

    @Override // defpackage.ly
    public final byte[] c() {
        return j();
    }

    @Override // defpackage.ly
    public final byte d(int i) {
        byte[][] bArr = this.e;
        int length = bArr.length - 1;
        int[] iArr = this.f;
        jw.h(iArr[length], i, 1L);
        int iT = rd.t(this, i);
        return bArr[iT][(i - (iT == 0 ? 0 : iArr[iT - 1])) + iArr[bArr.length + iT]];
    }

    @Override // defpackage.ly
    public final boolean e(int i, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i >= 0 && i <= a() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int iT = rd.t(this, i);
            while (i < i4) {
                int[] iArr = this.f;
                int i5 = iT == 0 ? 0 : iArr[iT - 1];
                int i6 = iArr[iT] - i5;
                byte[][] bArr2 = this.e;
                int i7 = iArr[bArr2.length + iT];
                int iMin = Math.min(i4, i6 + i5) - i;
                int i8 = (i - i5) + i7;
                byte[] bArr3 = bArr2[iT];
                bArr3.getClass();
                for (int i9 = 0; i9 < iMin; i9++) {
                    if (bArr3[i9 + i8] == bArr[i9 + i2]) {
                    }
                }
                i2 += iMin;
                i += iMin;
                iT++;
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.ly
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ly)) {
            return false;
        }
        ly lyVar = (ly) obj;
        return lyVar.a() == a() && f(lyVar, a());
    }

    @Override // defpackage.ly
    public final boolean f(ly lyVar, int i) {
        lyVar.getClass();
        if (a() - i >= 0) {
            int iT = rd.t(this, 0);
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int[] iArr = this.f;
                int i4 = iT == 0 ? 0 : iArr[iT - 1];
                int i5 = iArr[iT] - i4;
                byte[][] bArr = this.e;
                int i6 = iArr[bArr.length + iT];
                int iMin = Math.min(i, i5 + i4) - i2;
                if (lyVar.e(i3, bArr[iT], (i2 - i4) + i6, iMin)) {
                    i3 += iMin;
                    i2 += iMin;
                    iT++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.ly
    public final ly g() {
        return new ly(j()).g();
    }

    @Override // defpackage.ly
    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.e;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.f;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.b = i3;
        return i3;
    }

    @Override // defpackage.ly
    public final void i(ex exVar, int i) {
        int iT = rd.t(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.f;
            int i3 = iT == 0 ? 0 : iArr[iT - 1];
            int i4 = iArr[iT] - i3;
            byte[][] bArr = this.e;
            int i5 = iArr[bArr.length + iT];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            bf3 bf3Var = new bf3(bArr[iT], i6, i6 + iMin, true);
            bf3 bf3Var2 = exVar.a;
            if (bf3Var2 == null) {
                bf3Var.g = bf3Var;
                bf3Var.f = bf3Var;
                exVar.a = bf3Var;
            } else {
                bf3 bf3Var3 = bf3Var2.g;
                bf3Var3.getClass();
                bf3Var3.b(bf3Var);
            }
            i2 += iMin;
            iT++;
        }
        exVar.b += (long) i;
    }

    public final byte[] j() {
        byte[] bArr = new byte[a()];
        byte[][] bArr2 = this.e;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.f;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            bm.Y(bArr2[i], i3, bArr, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // defpackage.ly
    public final String toString() {
        return new ly(j()).toString();
    }
}
