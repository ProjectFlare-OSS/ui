package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ci4 extends z03 implements Serializable {
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    @Override // defpackage.z03
    public final int a(int i) {
        return (f() >>> (32 - i)) & ((-i) >> 31);
    }

    public final int f() {
        int i = this.b;
        int i2 = i ^ (i >>> 2);
        this.b = this.c;
        this.c = this.d;
        this.d = this.e;
        int i3 = this.f;
        this.e = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.f = i4;
        int i5 = this.g + 362437;
        this.g = i5;
        return i4 + i5;
    }
}
