package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pj0 extends j52 {
    public static final /* synthetic */ int I = 0;
    public oj0 H;

    public final void E(float f, float f2, float f3, float f4) {
        RectF rectF = this.H.s;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }

    @Override // defpackage.j52
    public final void g(Canvas canvas) {
        if (this.H.s.isEmpty()) {
            super.g(canvas);
            return;
        }
        canvas.save();
        int i = Build.VERSION.SDK_INT;
        oj0 oj0Var = this.H;
        if (i >= 26) {
            canvas.clipOutRect(oj0Var.s);
        } else {
            canvas.clipRect(oj0Var.s, Region.Op.DIFFERENCE);
        }
        super.g(canvas);
        canvas.restore();
    }

    @Override // defpackage.j52, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.H = new oj0(this.H);
        return this;
    }
}
