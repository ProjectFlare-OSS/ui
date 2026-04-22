package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.animation.PathInterpolator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gz2 extends kj3 {
    public gz2() {
        g(0.0f);
    }

    @Override // defpackage.aq3
    public final ValueAnimator d() {
        Float fValueOf = Float.valueOf(1.0f);
        float[] fArr = {0.0f, 0.7f, 1.0f};
        u13 u13Var = new u13(this);
        u13Var.d(fArr, aq3.z, new Float[]{Float.valueOf(0.0f), fValueOf, fValueOf});
        u13Var.e(fArr, aq3.A, new Integer[]{255, 178, 0});
        u13Var.a = 1000L;
        pr1 pr1Var = new pr1(new PathInterpolator(0.21f, 0.53f, 0.56f, 0.8f), new float[0]);
        pr1Var.b = fArr;
        u13Var.d = pr1Var;
        return u13Var.a();
    }

    @Override // defpackage.kj3
    public final void h(Canvas canvas, Paint paint) {
        if (this.p != null) {
            paint.setStyle(Paint.Style.STROKE);
            int iMin = Math.min(this.p.width(), this.p.height()) / 2;
            paint.setStrokeWidth(iMin / 12);
            canvas.drawCircle(this.p.centerX(), this.p.centerY(), iMin, paint);
        }
    }
}
