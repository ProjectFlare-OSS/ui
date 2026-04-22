package ads_mobile_sdk;

import defpackage.k85;
import defpackage.kq4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class od3 implements kq4 {
    public int a = k85.b(((~1539942439) & 2070175971) | 1100945533, (1539942439 & (-1166483302)) | (-2145608135), 164110942, 67728125) ^ (1143565421 % 981914693);
    public final byte[] b = new byte[8];
    public final qd3 c;

    public od3(qd3 qd3Var) {
        this.c = qd3Var;
    }

    @Override // defpackage.kq4
    public final byte a(yd3 yd3Var, int i) {
        int iB = i >>> (k85.b(((~143154913) & 992498304) | 439467622, (143154913 & 1627930754) | 1212551295, -122082883, 1967905751) ^ (2033018190 % 70061690));
        if (iB != this.a) {
            this.c.a(iB, this.b);
            this.a = iB;
        }
        return (byte) (((this.b[i % 8] ^ yd3Var.a(i)) << 24) >> 24);
    }

    @Override // defpackage.kq4
    public final yd3 a(yd3 yd3Var, int i, int i2) {
        byte[] bArr;
        if (i >= 0 && i <= i2 && i2 <= yd3Var.a.length) {
            int i3 = i2 - i;
            byte[] bArr2 = new byte[i3];
            int i4 = 0;
            while (i < i2) {
                bArr2[i4] = a(yd3Var, i);
                i++;
                i4++;
            }
            if (i3 == 0) {
                bArr = new byte[0];
            } else {
                bArr = new byte[i3];
                System.arraycopy(bArr2, 0, bArr, 0, i3);
            }
            return new yd3(bArr);
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // defpackage.kq4
    public final /* bridge */ /* synthetic */ kq4 a() {
        return new od3(this.c);
    }
}
