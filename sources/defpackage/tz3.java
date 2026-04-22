package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tz3 extends sz3 {
    public final /* synthetic */ int d;
    public final float e;
    public final Paint f;

    public tz3(int i, float f) {
        this.d = i;
        switch (i) {
            case 1:
                this.e = f;
                Paint paint = new Paint();
                paint.setStyle(Paint.Style.FILL);
                paint.setAntiAlias(true);
                paint.setDither(true);
                paint.setShadowLayer(8.0f, 0.0f, 5.0f, Build.VERSION.SDK_INT >= 26 ? Color.argb(0.4f, Color.red(-16777216) / 255.0f, Color.green(-16777216) / 255.0f, Color.blue(-16777216) / 255.0f) : Color.argb((int) (0.4f * 255.0f), Color.red(-16777216), Color.green(-16777216), Color.blue(-16777216)));
                this.f = paint;
                break;
            default:
                this.e = f;
                Paint paint2 = new Paint();
                paint2.setStyle(Paint.Style.FILL);
                paint2.setAntiAlias(true);
                paint2.setDither(true);
                this.f = paint2;
                break;
        }
    }

    @Override // defpackage.sz3
    public final void a(Canvas canvas, float f, float f2) {
        int i = this.d;
        Paint paint = this.f;
        float f3 = this.e;
        switch (i) {
            case 0:
                canvas.drawCircle(f, f2, f3 * this.b, paint);
                break;
            default:
                canvas.drawCircle(f, f2, f3 * this.b, paint);
                break;
        }
    }

    @Override // defpackage.sz3
    public final void c(int i) {
        int i2 = this.d;
        Paint paint = this.f;
        switch (i2) {
            case 0:
                this.c = i;
                paint.setColor(i);
                b().invalidate();
                break;
            default:
                this.c = i;
                paint.setColor(i);
                b().invalidate();
                break;
        }
    }
}
