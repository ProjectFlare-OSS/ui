package defpackage;

import android.graphics.Matrix;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ty implements sy {
    public final int[] a;
    public final float[] b;

    public ty(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.a = new int[size];
        this.b = new float[size];
        for (int i = 0; i < size; i++) {
            this.a[i] = ((Integer) arrayList.get(i)).intValue();
            this.b[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    @Override // defpackage.sy
    public void a(View view, float[] fArr) {
        sg0.Y(fArr);
        b(view, fArr);
    }

    public void b(View view, float[] fArr) {
        View view2;
        Object parent = view.getParent();
        boolean z = parent instanceof View;
        float[] fArr2 = this.b;
        if (z) {
            b((View) parent, fArr);
            float f = -view.getScrollX();
            float f2 = -view.getScrollY();
            sg0.Y(fArr2);
            if (fArr2.length >= 16) {
                float f3 = (fArr2[8] * 0.0f) + (fArr2[4] * f2) + (fArr2[0] * f) + fArr2[12];
                float f4 = (fArr2[9] * 0.0f) + (fArr2[5] * f2) + (fArr2[1] * f) + fArr2[13];
                float f5 = (fArr2[10] * 0.0f) + (fArr2[6] * f2) + (fArr2[2] * f) + fArr2[14];
                float f6 = (fArr2[11] * 0.0f) + (fArr2[7] * f2) + (fArr2[3] * f) + fArr2[15];
                fArr2[12] = f3;
                fArr2[13] = f4;
                fArr2[14] = f5;
                fArr2[15] = f6;
            }
            rd.s(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            sg0.Y(fArr2);
            if (fArr2.length >= 16) {
                float f7 = (fArr2[8] * 0.0f) + (fArr2[4] * top) + (fArr2[0] * left) + fArr2[12];
                float f8 = (fArr2[9] * 0.0f) + (fArr2[5] * top) + (fArr2[1] * left) + fArr2[13];
                float f9 = (fArr2[10] * 0.0f) + (fArr2[6] * top) + (fArr2[2] * left) + fArr2[14];
                float f10 = (fArr2[11] * 0.0f) + (fArr2[7] * top) + (fArr2[3] * left) + fArr2[15];
                fArr2[12] = f7;
                fArr2[13] = f8;
                fArr2[14] = f9;
                fArr2[15] = f10;
            }
            rd.s(fArr, fArr2);
            view2 = view;
        } else {
            int[] iArr = this.a;
            view2 = view;
            view2.getLocationInWindow(iArr);
            float f11 = -view2.getScrollX();
            float f12 = -view2.getScrollY();
            sg0.Y(fArr2);
            if (fArr2.length >= 16) {
                float f13 = (fArr2[8] * 0.0f) + (fArr2[4] * f12) + (fArr2[0] * f11) + fArr2[12];
                float f14 = (fArr2[9] * 0.0f) + (fArr2[5] * f12) + (fArr2[1] * f11) + fArr2[13];
                float f15 = (fArr2[10] * 0.0f) + (fArr2[6] * f12) + (fArr2[2] * f11) + fArr2[14];
                float f16 = (fArr2[11] * 0.0f) + (fArr2[7] * f12) + (fArr2[3] * f11) + fArr2[15];
                fArr2[12] = f13;
                fArr2[13] = f14;
                fArr2[14] = f15;
                fArr2[15] = f16;
            }
            rd.s(fArr, fArr2);
            float f17 = iArr[0];
            float f18 = iArr[1];
            sg0.Y(fArr2);
            if (fArr2.length >= 16) {
                float f19 = (fArr2[8] * 0.0f) + (fArr2[4] * f18) + (fArr2[0] * f17) + fArr2[12];
                float f20 = (fArr2[9] * 0.0f) + (fArr2[5] * f18) + (fArr2[1] * f17) + fArr2[13];
                float f21 = (fArr2[10] * 0.0f) + (fArr2[6] * f18) + (fArr2[2] * f17) + fArr2[14];
                float f22 = (fArr2[11] * 0.0f) + (fArr2[7] * f18) + (fArr2[3] * f17) + fArr2[15];
                fArr2[12] = f19;
                fArr2[13] = f20;
                fArr2[14] = f21;
                fArr2[15] = f22;
            }
            rd.s(fArr, fArr2);
        }
        Matrix matrix = view2.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        n95.C(fArr2, matrix);
        rd.s(fArr, fArr2);
    }

    public ty(int i, int i2) {
        this.a = new int[]{i, i2};
        this.b = new float[]{0.0f, 1.0f};
    }

    public ty(int i, int i2, int i3) {
        this.a = new int[]{i, i2, i3};
        this.b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public ty(float[] fArr) {
        this.b = fArr;
        this.a = new int[2];
    }
}
