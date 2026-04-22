package defpackage;

import android.graphics.Canvas;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class au extends oa1 {
    public h64 a;
    public float b;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (this.a != null) {
            float f = this.b;
            if (f > 0.0f) {
                float width = f / r0.a.getWidth();
                float f2 = this.b;
                this.a.getClass();
                float fMax = Math.max(width, f2 / r2.a.getHeight());
                canvas.save();
                canvas.translate(getBounds().left, getBounds().top);
                canvas.scale(fMax, fMax);
                h64 h64Var = this.a;
                h64Var.getClass();
                h64Var.draw(canvas);
                canvas.restore();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) this.b;
    }
}
