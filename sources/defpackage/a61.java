package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a61 implements x51 {
    public final float[] a;
    public final float[] b;

    public a61(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            xw.l("Array lengths must match and be nonzero");
            throw null;
        }
        this.a = fArr;
        this.b = fArr2;
    }

    @Override // defpackage.x51
    public final float a(float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        float fAbs = Math.abs(f);
        float fSignum = Math.signum(f);
        float[] fArr = this.a;
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        float[] fArr2 = this.b;
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        int i2 = i - 1;
        if (i2 >= fArr.length - 1) {
            float f6 = fArr[fArr.length - 1];
            float f7 = fArr2[fArr.length - 1];
            if (f6 == 0.0f) {
                return 0.0f;
            }
            return (f7 / f6) * f;
        }
        if (i2 == -1) {
            f3 = fArr[0];
            f5 = fArr2[0];
            f2 = 0.0f;
            f4 = 0.0f;
        } else {
            f2 = fArr[i2];
            f3 = fArr[i];
            f4 = fArr2[i2];
            f5 = fArr2[i];
        }
        return fSignum * (((f5 - f4) * Math.max(0.0f, Math.min(1.0f, f2 == f3 ? 0.0f : (fAbs - f2) / (f3 - f2)))) + f4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof a61)) {
            return false;
        }
        a61 a61Var = (a61) obj;
        return Arrays.equals(this.a, a61Var.a) && Arrays.equals(this.b, a61Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.a);
        string.getClass();
        sb.append(string);
        sb.append(", toDpValues=");
        String string2 = Arrays.toString(this.b);
        string2.getClass();
        sb.append(string2);
        sb.append('}');
        return sb.toString();
    }
}
