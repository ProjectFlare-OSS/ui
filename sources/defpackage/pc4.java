package defpackage;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pc4 {
    public final float a;
    public final float b;
    public int c;
    public final int d;
    public int f;
    public float g;
    public final float h;
    public final float i;
    public int j;
    public volatile Path e = new Path();
    public float[] k = new float[0];
    public int l = -1;

    public pc4(int i, int i2, int i3, float f, float f2, int i4, int i5) {
        this.a = f;
        this.b = f2;
        this.c = i4;
        this.d = i5;
        this.g = i;
        this.h = i2;
        this.i = i3;
    }

    public final Path a(float f, int i, int i2, boolean z) {
        int i3 = (int) (this.b * this.c);
        if (z) {
            float fMax = Math.max(0.0f, 1.0f - f) * i2;
            if (i3 > fMax) {
                i3 = (int) fMax;
            }
        }
        this.j = i3;
        int i4 = this.l;
        int i5 = this.d;
        int i6 = 0;
        if (i4 != i) {
            this.l = i;
            int i7 = i > i5 ? (i - 1) / i5 : 0;
            float[] fArr = new float[i7];
            int i8 = 0;
            while (i8 < i7) {
                int i9 = i8 + 1;
                fArr[i8] = (float) Math.sin(((((double) i9) * 12.566370614359172d) * ((double) i5)) / ((double) i));
                i8 = i9;
            }
            this.k = fArr;
        }
        Path path = new Path();
        float f2 = i3;
        float f3 = i2 - f2;
        float f4 = i5;
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.0f, f3);
        if (i3 > 0) {
            float[] fArr2 = this.k;
            int length = fArr2.length;
            while (i6 < length) {
                int i10 = i6 + 1;
                path.lineTo(i10 * f4, f3 - (fArr2[i6] * f2));
                i6 = i10;
            }
        }
        float f5 = i;
        path.lineTo(f5, f3);
        path.lineTo(f5, 0.0f);
        path.close();
        return path;
    }
}
