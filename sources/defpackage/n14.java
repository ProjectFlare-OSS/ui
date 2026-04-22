package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n14 extends oa1 {
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final RectF c = new RectF();
    public float d = 0.9f;
    public int e;
    public int f;
    public float g;
    public int h;
    public float i;

    public final void a(Rect rect) {
        this.b.setShader(new LinearGradient(0.0f, rect.exactCenterY(), rect.width(), rect.exactCenterY(), this.e, this.f, Shader.TileMode.CLAMP));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        float fHeight = (getBounds().height() / 2.0f) - (this.i / 2.0f);
        float fWidth = getBounds().width();
        float fHeight2 = (this.i / 2.0f) + (getBounds().height() / 2.0f);
        RectF rectF = this.c;
        rectF.set(0.0f, fHeight, fWidth, fHeight2);
        float f = this.g;
        canvas.drawRoundRect(rectF, f, f, this.a);
        rectF.set(0.0f, (getBounds().height() / 2.0f) - (this.i / 2.0f), this.d * getBounds().width(), (this.i / 2.0f) + (getBounds().height() / 2.0f));
        float f2 = this.g;
        canvas.drawRoundRect(rectF, f2, f2, this.b);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        a(rect);
    }

    @Override // defpackage.oa1, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
        this.a.setAlpha(i);
    }

    @Override // defpackage.oa1, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
        this.a.setColorFilter(colorFilter);
    }
}
