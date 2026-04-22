package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uz3 extends sz3 {
    public final float d;
    public final Paint e;
    public final Paint f;

    public uz3(float f) {
        this.d = f;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setShadowLayer(8.0f, 0.0f, 4.0f, Build.VERSION.SDK_INT >= 26 ? Color.argb(0.4f, Color.red(-16777216) / 255.0f, Color.green(-16777216) / 255.0f, Color.blue(-16777216) / 255.0f) : Color.argb((int) (0.4f * 255.0f), Color.red(-16777216), Color.green(-16777216), Color.blue(-16777216)));
        this.e = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(2.0f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        this.f = paint2;
    }

    @Override // defpackage.sz3
    public final void a(Canvas canvas, float f, float f2) {
        float f3 = this.b;
        float f4 = this.d;
        canvas.drawCircle(f, f2, f3 * f4, this.e);
        canvas.drawCircle(f, f2, f4 * this.b, this.f);
    }

    @Override // defpackage.sz3
    public final void c(int i) {
        this.c = i;
        this.e.setColor(i);
        b().invalidate();
    }
}
