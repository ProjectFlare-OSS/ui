package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a04 extends sz3 {
    public final /* synthetic */ int d;
    public final float e;
    public final float f;
    public final Paint g;

    public a04(float f, float f2, int i) {
        this.d = i;
        switch (i) {
            case 1:
                this.e = f;
                this.f = f2;
                Paint paint = new Paint();
                paint.setStyle(Paint.Style.FILL);
                paint.setAntiAlias(true);
                paint.setDither(true);
                this.g = paint;
                break;
            default:
                this.e = f;
                this.f = f2;
                Paint paint2 = new Paint();
                paint2.setStyle(Paint.Style.FILL);
                paint2.setAntiAlias(true);
                paint2.setDither(true);
                this.g = paint2;
                break;
        }
    }

    @Override // defpackage.sz3
    public final void a(Canvas canvas, float f, float f2) {
        int i = this.d;
        float f3 = this.f;
        float f4 = this.e;
        switch (i) {
            case 0:
                float f5 = f4 / 2.0f;
                float f6 = f3 / 2.0f;
                canvas.drawRoundRect(f - f5, f2 - f6, f5 + f, f6 + f2, 8.0f, 8.0f, this.g);
                break;
            default:
                float f7 = f4 / 2.0f;
                float f8 = f3 / 2.0f;
                canvas.drawRoundRect(f - f7, f2 - f8, f7 + f, f8 + f2, f8, f8, this.g);
                break;
        }
    }

    @Override // defpackage.sz3
    public final void c(int i) {
        int i2 = this.d;
        Paint paint = this.g;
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
