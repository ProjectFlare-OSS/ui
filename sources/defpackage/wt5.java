package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wt5 extends au5 {
    @Override // defpackage.au5
    public final byte b(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(pk4.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(pk4.l(i, "Index > length: ", ", 47"));
    }

    @Override // defpackage.au5
    public final byte c(int i) {
        return this.b[i];
    }

    @Override // defpackage.au5
    public final int d() {
        return 47;
    }
}
