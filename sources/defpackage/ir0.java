package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ir0 {
    public os a;
    public w50 b;
    public w50 c;
    public os d;
    public w50 e;
    public os f;
    public gz3 g;
    public w50 h;
    public w50 i;
    public w50 j;
    public int k;
    public int l;
    public int m;

    public final void a(Canvas canvas, boolean z) {
        Paint paint;
        if (this.b != null) {
            os osVar = this.a;
            int i = this.k;
            int i2 = this.l;
            int i3 = this.m;
            ak1 ak1Var = (ak1) osVar.b;
            float f = ak1Var.a;
            int i4 = ak1Var.g;
            float f2 = ak1Var.h;
            int i5 = ak1Var.j;
            int i6 = ak1Var.i;
            int i7 = ak1Var.r;
            xg xgVarA = ak1Var.a();
            if ((xgVarA == xg.c && !z) || (xgVarA == xg.j && z)) {
                f *= f2;
            }
            if (i != i7) {
                i5 = i6;
            }
            if (xgVarA != xg.f || i == i7) {
                paint = (Paint) osVar.a;
            } else {
                paint = (Paint) osVar.c;
                paint.setStrokeWidth(i4);
            }
            paint.setColor(i5);
            canvas.drawCircle(i2, i3, f, paint);
        }
    }
}
