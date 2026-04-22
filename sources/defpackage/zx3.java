package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zx3 extends Drawable {
    public final int a;
    public final TextPaint b;
    public SpannableString c;
    public StaticLayout d;
    public final Layout.Alignment e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final float j;

    public zx3(Context context, int i) {
        this.a = i;
        TextPaint textPaint = new TextPaint();
        this.b = textPaint;
        this.e = Layout.Alignment.ALIGN_CENTER;
        this.j = 1.0f;
        textPaint.density = context.getResources().getDisplayMetrics().density;
        textPaint.setAntiAlias(true);
        textPaint.setDither(true);
        textPaint.setFilterBitmap(true);
        textPaint.setColor(-1);
    }

    public final void a() {
        SpannableString spannableString = this.c;
        if (spannableString == null) {
            return;
        }
        int iMax = 0;
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(spannableString.toString(), 0, spannableString.length(), this.b, this.a).setAlignment(this.e).setLineSpacing(0.0f, this.j).setIncludePad(false).build();
        staticLayoutBuild.getClass();
        this.d = staticLayoutBuild;
        int lineCount = staticLayoutBuild.getLineCount();
        if (lineCount >= 0) {
            int i = 0;
            while (true) {
                iMax = Math.max(iMax, Math.round(staticLayoutBuild.getLineRight(i) - staticLayoutBuild.getLineLeft(i)));
                if (i == lineCount) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.h = Math.round(0.0f) + iMax;
        StaticLayout staticLayout = this.d;
        if (staticLayout == null) {
            um1.w("staticlayout");
            throw null;
        }
        this.i = Math.round(0.0f) + staticLayout.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        canvas.save();
        canvas.translate(this.f, this.g);
        int i = 0;
        if (!TextUtils.isEmpty(this.c)) {
            SpannableString spannableString = this.c;
            spannableString.getClass();
            SpannableString spannableString2 = this.c;
            spannableString2.getClass();
            for (ViewTreeObserver.OnPreDrawListener onPreDrawListener : (ViewTreeObserver.OnPreDrawListener[]) spannableString.getSpans(0, spannableString2.length(), ViewTreeObserver.OnPreDrawListener.class)) {
                onPreDrawListener.onPreDraw();
            }
        }
        canvas.translate(0.0f, 0.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        StaticLayout staticLayout = this.d;
        if (this.e != alignment) {
            if (staticLayout == null) {
                um1.w("staticlayout");
                throw null;
            }
            if (staticLayout.getLineCount() != 0) {
                int lineCount = staticLayout.getLineCount();
                int iMin = Integer.MAX_VALUE;
                if (lineCount >= 0) {
                    while (true) {
                        iMin = Math.min(iMin, (int) staticLayout.getLineLeft(i));
                        if (i == lineCount) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                i = iMin;
            }
            canvas.save();
            canvas.translate(-i, 0.0f);
            StaticLayout staticLayout2 = this.d;
            if (staticLayout2 == null) {
                um1.w("staticlayout");
                throw null;
            }
            staticLayout2.draw(canvas);
            canvas.restore();
        } else {
            if (staticLayout == null) {
                um1.w("staticlayout");
                throw null;
            }
            staticLayout.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        this.f = rect.left;
        this.g = rect.top;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
        a();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
        a();
        invalidateSelf();
    }
}
