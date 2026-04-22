package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vz3 extends sz3 {
    public int d;
    public final Paint e;
    public final Paint f;

    public vz3() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.e = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(0.0f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        this.f = paint2;
    }

    @Override // defpackage.sz3
    public final void a(Canvas canvas, float f, float f2) {
        canvas.drawCircle(f, f2, this.d * this.b, this.e);
        Paint paint = this.f;
        if (paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawCircle(f, f2, this.d * this.b, paint);
    }

    @Override // defpackage.sz3
    public final void c(int i) {
        this.c = i;
        this.e.setColor(i);
        b().invalidate();
    }

    public final void d(int i) {
        Context context = b().getContext();
        context.getClass();
        this.f.setStrokeWidth(d55.p(context, Integer.valueOf(i)));
        b().invalidate();
    }

    public final void e(int i) {
        Paint paint = this.e;
        if (i == 0) {
            paint.clearShadowLayer();
        } else {
            Context context = b().getContext();
            context.getClass();
            paint.setShadowLayer(8.0f, 0.0f, d55.p(context, Integer.valueOf(i)), Build.VERSION.SDK_INT >= 26 ? Color.argb(0.4f, Color.red(-16777216) / 255.0f, Color.green(-16777216) / 255.0f, Color.blue(-16777216) / 255.0f) : Color.argb((int) (0.4f * 255.0f), Color.red(-16777216), Color.green(-16777216), Color.blue(-16777216)));
        }
        b().invalidate();
    }

    public final void f(int i) {
        Context context = b().getContext();
        context.getClass();
        this.d = d55.o(context, Integer.valueOf(i));
        b().invalidate();
    }
}
