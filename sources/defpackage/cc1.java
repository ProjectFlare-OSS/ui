package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cc1 {
    public final float[] a;
    public final int[] b;

    public cc1(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.b = iArr;
    }

    public final void a(cc1 cc1Var) {
        int i = 0;
        while (true) {
            int[] iArr = cc1Var.b;
            if (i >= iArr.length) {
                return;
            }
            this.a[i] = cc1Var.a[i];
            this.b[i] = iArr[i];
            i++;
        }
    }

    public final cc1 b(float[] fArr) {
        int iL;
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            float f = fArr[i];
            float[] fArr2 = this.a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f);
            int[] iArr2 = this.b;
            if (iBinarySearch >= 0) {
                iL = iArr2[iBinarySearch];
            } else {
                int i2 = -(iBinarySearch + 1);
                if (i2 == 0) {
                    iL = iArr2[0];
                } else if (i2 == iArr2.length - 1) {
                    iL = iArr2[iArr2.length - 1];
                } else {
                    int i3 = i2 - 1;
                    float f2 = fArr2[i3];
                    iL = y25.l(iArr2[i3], (f - f2) / (fArr2[i2] - f2), iArr2[i2]);
                }
            }
            iArr[i] = iL;
        }
        return new cc1(fArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cc1.class != obj.getClass()) {
            return false;
        }
        cc1 cc1Var = (cc1) obj;
        return Arrays.equals(this.a, cc1Var.a) && Arrays.equals(this.b, cc1Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31);
    }
}
