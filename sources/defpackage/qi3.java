package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qi3 {
    public final hj3[] a = new hj3[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final hj3 g = new hj3();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public final boolean l = true;

    public qi3() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new hj3();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(oi3 oi3Var, float[] fArr, float f, RectF rectF, te2 te2Var, Path path) {
        Matrix[] matrixArr;
        float[] fArr2;
        int i;
        hj3[] hj3VarArr;
        char c;
        Matrix[] matrixArr2;
        char c2;
        int i2;
        path.rewind();
        Path path2 = this.e;
        path2.rewind();
        Path path3 = this.f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i3 = 0;
        while (true) {
            matrixArr = this.c;
            fArr2 = this.h;
            hj3VarArr = this.a;
            c = 0;
            matrixArr2 = this.b;
            if (i3 >= 4) {
                break;
            }
            ve0 r30Var = fArr == null ? i3 != 1 ? i3 != 2 ? i3 != 3 ? oi3Var.f : oi3Var.e : oi3Var.h : oi3Var.g : new r30(fArr[i3]);
            rj2 rj2Var = i3 != 1 ? i3 != 2 ? i3 != 3 ? oi3Var.b : oi3Var.a : oi3Var.d : oi3Var.c;
            hj3 hj3Var = hj3VarArr[i3];
            rj2Var.getClass();
            rj2Var.s(hj3Var, f, r30Var.a(rectF));
            int i4 = i3 + 1;
            float f2 = (i4 % 4) * 90;
            matrixArr2[i3].reset();
            PointF pointF = this.d;
            if (i3 == 1) {
                i2 = i3;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i3 == 2) {
                i2 = i3;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i3 != 3) {
                i2 = i3;
                pointF.set(rectF.right, rectF.top);
            } else {
                i2 = i3;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f2);
            hj3 hj3Var2 = hj3VarArr[i2];
            fArr2[0] = hj3Var2.c;
            fArr2[1] = hj3Var2.d;
            matrixArr2[i2].mapPoints(fArr2);
            matrixArr[i2].reset();
            matrixArr[i2].setTranslate(fArr2[0], fArr2[1]);
            matrixArr[i2].preRotate(f2);
            i3 = i4;
        }
        char c3 = 1;
        int i5 = 0;
        for (i = 4; i5 < i; i = 4) {
            hj3 hj3Var3 = hj3VarArr[i5];
            fArr2[c] = hj3Var3.a;
            fArr2[c3] = hj3Var3.b;
            matrixArr2[i5].mapPoints(fArr2);
            if (i5 == 0) {
                path.moveTo(fArr2[c], fArr2[c3]);
            } else {
                path.lineTo(fArr2[c], fArr2[c3]);
            }
            hj3VarArr[i5].b(matrixArr2[i5], path);
            if (te2Var != null) {
                hj3 hj3Var4 = hj3VarArr[i5];
                Matrix matrix = matrixArr2[i5];
                j52 j52Var = (j52) te2Var.b;
                BitSet bitSet = j52Var.e;
                hj3Var4.getClass();
                bitSet.set(i5, (boolean) c);
                gj3[] gj3VarArr = j52Var.c;
                hj3Var4.a(hj3Var4.f);
                gj3VarArr[i5] = new aj3(new ArrayList(hj3Var4.h), new Matrix(matrix));
            }
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            hj3 hj3Var5 = hj3VarArr[i5];
            fArr2[0] = hj3Var5.c;
            fArr2[1] = hj3Var5.d;
            matrixArr2[i5].mapPoints(fArr2);
            hj3 hj3Var6 = hj3VarArr[i7];
            float f3 = hj3Var6.a;
            float[] fArr3 = this.i;
            fArr3[0] = f3;
            fArr3[1] = hj3Var6.b;
            matrixArr2[i7].mapPoints(fArr3);
            hj3[] hj3VarArr2 = hj3VarArr;
            float fMax = Math.max(((float) Math.hypot(fArr2[0] - fArr3[0], fArr2[1] - fArr3[1])) - 0.001f, 0.0f);
            hj3 hj3Var7 = hj3VarArr2[i5];
            fArr2[0] = hj3Var7.c;
            fArr2[1] = hj3Var7.d;
            matrixArr2[i5].mapPoints(fArr2);
            float fAbs = (i5 == 1 || i5 == 3) ? Math.abs(rectF.centerX() - fArr2[0]) : Math.abs(rectF.centerY() - fArr2[1]);
            hj3 hj3Var8 = this.g;
            hj3Var8.d(0.0f, 0.0f, 270.0f, 0.0f);
            ju0 ju0Var = i5 != 1 ? i5 != 2 ? i5 != 3 ? oi3Var.j : oi3Var.i : oi3Var.l : oi3Var.k;
            ju0Var.c(fMax, fAbs, f, hj3Var8);
            Path path4 = this.j;
            path4.reset();
            hj3Var8.b(matrixArr[i5], path4);
            if (this.l && (ju0Var.b() || b(path4, i5) || b(path4, i7))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr2[0] = hj3Var8.a;
                c3 = 1;
                fArr2[1] = hj3Var8.b;
                matrixArr[i5].mapPoints(fArr2);
                path2.moveTo(fArr2[0], fArr2[1]);
                hj3Var8.b(matrixArr[i5], path2);
            } else {
                c3 = 1;
                hj3Var8.b(matrixArr[i5], path);
            }
            if (te2Var != null) {
                Matrix matrix2 = matrixArr[i5];
                j52 j52Var2 = (j52) te2Var.b;
                c2 = 0;
                j52Var2.e.set(i5 + 4, false);
                gj3[] gj3VarArr2 = j52Var2.d;
                hj3Var8.a(hj3Var8.f);
                gj3VarArr2[i5] = new aj3(new ArrayList(hj3Var8.h), new Matrix(matrix2));
            } else {
                c2 = 0;
            }
            i5 = i6;
            c = c2;
            hj3VarArr = hj3VarArr2;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public final boolean b(Path path, int i) {
        Path path2 = this.k;
        path2.reset();
        this.a[i].b(this.b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}
