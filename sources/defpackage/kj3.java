package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kj3 extends aq3 {
    public final Paint B;
    public int C;
    public int D;

    public kj3() {
        e(-1);
        Paint paint = new Paint();
        this.B = paint;
        paint.setAntiAlias(true);
        paint.setColor(this.C);
    }

    @Override // defpackage.aq3
    public final void b(Canvas canvas) {
        int i = this.C;
        Paint paint = this.B;
        paint.setColor(i);
        h(canvas, paint);
    }

    @Override // defpackage.aq3
    public final int c() {
        return this.D;
    }

    @Override // defpackage.aq3
    public final void e(int i) {
        this.D = i;
        i();
    }

    public abstract void h(Canvas canvas, Paint paint);

    public final void i() {
        int i = this.o;
        int i2 = this.D;
        this.C = ((((i2 >>> 24) * (i + (i >> 7))) >> 8) << 24) | ((i2 << 8) >>> 8);
    }

    @Override // defpackage.aq3, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.o = i;
        i();
    }

    @Override // defpackage.aq3, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.B.setColorFilter(colorFilter);
    }
}
