package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bj3 extends gj3 {
    public final dj3 c;

    public bj3(dj3 dj3Var) {
        this.c = dj3Var;
    }

    @Override // defpackage.gj3
    public final void a(Matrix matrix, li3 li3Var, int i, Canvas canvas) {
        dj3 dj3Var = this.c;
        float f = dj3Var.f;
        float f2 = dj3Var.g;
        RectF rectF = new RectF(dj3Var.b, dj3Var.c, dj3Var.d, dj3Var.e);
        Paint paint = (Paint) li3Var.e;
        boolean z = f2 < 0.0f;
        Path path = (Path) li3Var.h;
        int[] iArr = li3.k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = li3Var.c;
            iArr[2] = li3Var.b;
            iArr[3] = li3Var.a;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            iArr[0] = 0;
            iArr[1] = li3Var.a;
            iArr[2] = li3Var.b;
            iArr[3] = li3Var.c;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / fWidth);
        float[] fArr = li3.l;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, (Paint) li3Var.g);
        }
        canvas.drawArc(rectF, f, f2, true, paint);
        canvas.restore();
    }
}
