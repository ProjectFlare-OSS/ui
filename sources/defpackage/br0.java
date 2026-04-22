package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class br0 extends ImageSpan {
    public int a;
    public final int b;
    public final boolean c;

    public br0(q30 q30Var, boolean z) {
        super(q30Var);
        this.a = 0;
        this.b = 0;
        this.c = z;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        canvas.getClass();
        charSequence.getClass();
        paint.getClass();
        Drawable drawable = getDrawable();
        canvas.save();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i6 = fontMetricsInt.descent;
        int i7 = (i4 + i6) - ((i6 - fontMetricsInt.ascent) / 2);
        drawable.getClass();
        int iHeight = i7 - (drawable.getBounds().height() / 2);
        int i8 = this.a;
        if (i8 != 0) {
            canvas.translate(f + i8, iHeight);
        } else {
            canvas.translate(f, iHeight);
        }
        if (this.c) {
            drawable.setAlpha(Color.alpha(paint.getColor()));
        }
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        paint.getClass();
        charSequence.getClass();
        Drawable drawable = getDrawable();
        drawable.getClass();
        Rect bounds = drawable.getBounds();
        bounds.getClass();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i3 = fontMetricsInt2.bottom - fontMetricsInt2.top;
            int iMax = Math.max(i3, bounds.bottom - bounds.top);
            int i4 = (i3 / 2) + fontMetricsInt2.top;
            int i5 = iMax / 2;
            int i6 = i4 - i5;
            fontMetricsInt.ascent = i6;
            int i7 = i4 + i5;
            fontMetricsInt.descent = i7;
            fontMetricsInt.top = i6;
            fontMetricsInt.bottom = i7;
        }
        return bounds.width() + this.a + this.b;
    }
}
