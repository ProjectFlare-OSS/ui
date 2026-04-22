package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gw1 extends ta4 {
    public final sb2 b;

    public gw1() {
        sb2 sb2Var = vl1.a;
        this.b = new sb2();
    }

    @Override // defpackage.ta4
    public final void b() {
        sb2 sb2Var = this.b;
        int[] iArr = sb2Var.b;
        Object[] objArr = sb2Var.c;
        long[] jArr = sb2Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = iArr[i4];
                        ec2 ec2Var = (ec2) objArr[i4];
                        Object[] objArr2 = ec2Var.a;
                        int i6 = ec2Var.b;
                        for (int i7 = 0; i7 < i6; i7++) {
                            fw1 fw1Var = (fw1) objArr2[i7];
                            sz szVar = fw1Var.d;
                            if (szVar != null) {
                                szVar.cancel();
                            }
                            fw1Var.d = null;
                            y22 y22Var = (y22) fw1Var.a.b;
                            y22Var.b = true;
                            y22Var.a = false;
                            y22Var.a();
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }
}
