package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dy extends jy {
    public final int e;
    public final int f;

    public dy(byte[] bArr, int i, int i2) {
        super(bArr);
        jy.c(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // defpackage.jy
    public final byte b(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(pk4.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(pk4.j(i, i2, "Index > length: ", ", "));
    }

    @Override // defpackage.jy
    public final void e(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // defpackage.jy
    public final int k() {
        return this.e;
    }

    @Override // defpackage.jy
    public final byte o(int i) {
        return this.b[this.e + i];
    }

    @Override // defpackage.jy
    public final int size() {
        return this.f;
    }
}
