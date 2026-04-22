package com.tombayley.volumepanel.service.ui.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import defpackage.d55;
import defpackage.pl0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class IosOverlayProgressView extends FrameLayout {
    public int a;
    public int b;
    public int c;
    public float d;
    public int e;
    public int f;
    public final Paint g;
    public final float h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IosOverlayProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a = 20;
        this.b = 1;
        this.c = 1;
        this.d = 1.0f;
        this.e = 1;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.g = paint;
        this.h = d55.p(context, Float.valueOf(1.5f));
        setWillNotDraw(false);
    }

    private final void setMaxSteps(int i) {
        this.a = i;
        a();
    }

    public final void a() {
        int i = this.e;
        int i2 = this.a;
        if (i > i2) {
            this.b = i2;
            this.d = i2 / i;
        } else {
            this.b = i;
            this.d = 1.0f;
        }
        this.c = (int) (this.f * this.d);
        invalidate();
    }

    public final int getMaxProgress() {
        return this.e;
    }

    public final int getProgress() {
        return this.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        canvas.getClass();
        super.onDraw(canvas);
        float width = getWidth();
        int i = this.b;
        float f = this.h;
        float f2 = (width - ((i + 1) * f)) / i;
        float height = getHeight() - f;
        int i2 = this.c;
        int i3 = 0;
        float f3 = f;
        while (true) {
            paint = this.g;
            if (i3 >= i2) {
                break;
            }
            Canvas canvas2 = canvas;
            canvas2.drawRect(f3, this.h, f3 + f2, height, paint);
            f3 += f2 + f;
            i3++;
            canvas = canvas2;
        }
        Canvas canvas3 = canvas;
        float f4 = (this.f * this.d) - this.c;
        if (f4 > 0.0f) {
            paint.setAlpha((int) (f4 * 255.0f));
            canvas3.drawRect(f3, this.h, f3 + f2, height, paint);
            paint.setAlpha(255);
        }
    }

    public final void setAccentColor(int i) {
        this.g.setColor(i);
        invalidate();
    }

    public final void setMaxProgress(int i) {
        this.e = i;
        a();
    }

    public final void setProgress(int i) {
        this.f = i;
        this.c = (int) (i * this.d);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IosOverlayProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IosOverlayProgressView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ IosOverlayProgressView(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
