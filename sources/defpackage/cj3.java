package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cj3 extends gj3 {
    public final ej3 c;
    public final float d;
    public final float e;

    public cj3(ej3 ej3Var, float f, float f2) {
        this.c = ej3Var;
        this.d = f;
        this.e = f2;
    }

    @Override // defpackage.gj3
    public final void a(Matrix matrix, li3 li3Var, int i, Canvas canvas) {
        ej3 ej3Var = this.c;
        float f = ej3Var.c;
        float f2 = this.e;
        float f3 = ej3Var.b;
        float f4 = this.d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
        Matrix matrix2 = this.a;
        matrix2.set(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(b());
        li3Var.getClass();
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int i2 = li3Var.c;
        int[] iArr = li3.i;
        iArr[0] = i2;
        iArr[1] = li3Var.b;
        iArr[2] = li3Var.a;
        Paint paint = (Paint) li3Var.f;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, li3.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        ej3 ej3Var = this.c;
        return (float) Math.toDegrees(Math.atan((ej3Var.c - this.e) / (ej3Var.b - this.d)));
    }
}
