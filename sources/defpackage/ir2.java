package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ir2 {
    public final ArrayList a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final sb2 e;
    public final aw3 f;

    public ir2(int i, ArrayList arrayList) {
        this.a = arrayList;
        this.b = i;
        if (i < 0) {
            su2.a("Invalid start index");
        }
        this.d = new ArrayList();
        sb2 sb2Var = new sb2();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            qr1 qr1Var = (qr1) this.a.get(i3);
            int i4 = qr1Var.c;
            int i5 = qr1Var.d;
            sb2Var.g(i4, new yc1(i3, i2, i5));
            i2 += i5;
        }
        this.e = sb2Var;
        this.f = new aw3(new hr2(this));
    }

    public final boolean a(int i, int i2) {
        yc1 yc1Var;
        int i3;
        int i4;
        sb2 sb2Var = this.e;
        yc1 yc1Var2 = (yc1) sb2Var.b(i);
        if (yc1Var2 == null) {
            return false;
        }
        int i5 = yc1Var2.b;
        int i6 = i2 - yc1Var2.c;
        yc1Var2.c = i2;
        if (i6 == 0) {
            return true;
        }
        Object[] objArr = sb2Var.c;
        long[] jArr = sb2Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j = jArr[i7];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j) < 128 && (i3 = (yc1Var = (yc1) objArr[(i7 << 3) + i9]).b) >= i5 && yc1Var != yc1Var2 && (i4 = i3 + i6) >= 0) {
                        yc1Var.b = i4;
                    }
                    j >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }
}
