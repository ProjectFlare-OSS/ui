package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t40 extends x40 {
    public int c;
    public int d;
    public final int e;
    public final int f;
    public int g = Integer.MAX_VALUE;

    public t40(byte[] bArr, int i, int i2, boolean z) {
        this.c = i2 + i;
        this.e = i;
        this.f = i;
    }

    @Override // defpackage.x40
    public final int b() {
        return this.e - this.f;
    }

    @Override // defpackage.x40
    public final int i(int i) throws dn1 {
        if (i < 0) {
            throw dn1.d();
        }
        int iB = b() + i;
        if (iB < 0) {
            throw new dn1("Failed to parse the message.");
        }
        int i2 = this.g;
        if (iB > i2) {
            throw dn1.e();
        }
        this.g = iB;
        int i3 = this.c + this.d;
        this.c = i3;
        int i4 = i3 - this.f;
        int i5 = this.g;
        if (i4 > i5) {
            int i6 = i4 - i5;
            this.d = i6;
            this.c = i3 - i6;
        } else {
            this.d = 0;
        }
        return i2;
    }
}
