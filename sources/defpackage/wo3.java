package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wo3 extends pr {
    public final RectF D;
    public final kt1 E;
    public final float[] F;
    public final Path G;
    public final pt1 H;
    public v74 I;
    public v74 J;

    public wo3(u12 u12Var, pt1 pt1Var) {
        super(u12Var, pt1Var);
        this.D = new RectF();
        kt1 kt1Var = new kt1();
        this.E = kt1Var;
        this.F = new float[8];
        this.G = new Path();
        this.H = pt1Var;
        kt1Var.setAlpha(0);
        kt1Var.setStyle(Paint.Style.FILL);
        kt1Var.setColor(pt1Var.l);
    }

    @Override // defpackage.pr, defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        super.c(xg0Var, obj);
        if (obj == z12.I) {
            this.I = new v74(xg0Var, null);
        } else if (obj == 1) {
            this.J = new v74(xg0Var, null);
        }
    }

    @Override // defpackage.pr, defpackage.jr0
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        pt1 pt1Var = this.H;
        float f = pt1Var.j;
        float f2 = pt1Var.k;
        RectF rectF2 = this.D;
        rectF2.set(0.0f, 0.0f, f, f2);
        this.n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // defpackage.pr
    public final void k(Canvas canvas, Matrix matrix, int i, wr0 wr0Var) {
        pt1 pt1Var = this.H;
        int iAlpha = Color.alpha(pt1Var.l);
        if (iAlpha == 0) {
            return;
        }
        v74 v74Var = this.J;
        Integer num = v74Var == null ? null : (Integer) v74Var.e();
        kt1 kt1Var = this.E;
        if (num != null) {
            kt1Var.setColor(num.intValue());
        } else {
            kt1Var.setColor(pt1Var.l);
        }
        int iIntValue = (int) ((((iAlpha / 255.0f) * (this.w.p == null ? 100 : ((Integer) r2.e()).intValue())) / 100.0f) * (i / 255.0f) * 255.0f);
        kt1Var.setAlpha(iIntValue);
        if (wr0Var == null || Color.alpha(wr0Var.d) <= 0) {
            kt1Var.clearShadowLayer();
        } else {
            kt1Var.setShadowLayer(Math.max(wr0Var.a, Float.MIN_VALUE), wr0Var.b, wr0Var.c, wr0Var.d);
        }
        v74 v74Var2 = this.I;
        if (v74Var2 != null) {
            kt1Var.setColorFilter((ColorFilter) v74Var2.e());
        }
        if (iIntValue > 0) {
            float[] fArr = this.F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f = pt1Var.j;
            fArr[2] = f;
            fArr[3] = 0.0f;
            fArr[4] = f;
            float f2 = pt1Var.k;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = f2;
            matrix.mapPoints(fArr);
            Path path = this.G;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, kt1Var);
        }
    }
}
