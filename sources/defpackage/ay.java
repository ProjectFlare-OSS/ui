package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ay extends hy {
    public final int e;
    public final int f;

    public ay(byte[] bArr, int i, int i2) {
        super(bArr);
        ky.c(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // defpackage.hy, defpackage.ky
    public final byte b(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.d[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(pk4.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(pk4.j(i, i2, "Index > length: ", ", "));
    }

    @Override // defpackage.hy, defpackage.ky
    public final void e(int i, byte[] bArr) {
        System.arraycopy(this.d, this.e, bArr, 0, i);
    }

    @Override // defpackage.hy
    public final int o() {
        return this.e;
    }

    @Override // defpackage.hy
    public final byte p(int i) {
        return this.d[this.e + i];
    }

    @Override // defpackage.hy, defpackage.ky
    public final int size() {
        return this.f;
    }
}
