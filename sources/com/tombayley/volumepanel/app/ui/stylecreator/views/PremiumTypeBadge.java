package com.tombayley.volumepanel.app.ui.stylecreator.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.l03;
import defpackage.pl0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PremiumTypeBadge extends AppCompatTextView {
    public final Paint h;
    public final Path i;
    public float j;
    public final int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PremiumTypeBadge(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.h = paint;
        this.i = new Path();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l03.g);
        typedArrayObtainStyledAttributes.getClass();
        setBadgeColor(typedArrayObtainStyledAttributes.getColor(0, 0));
        setBadgeRadius(typedArrayObtainStyledAttributes.getDimension(1, 0.0f));
        this.k = (int) typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        canvas.drawPath(this.i, this.h);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Path path = this.i;
        path.reset();
        float f = this.j;
        path.addRoundRect(0.0f, 0.0f, i, i2, f, f, Path.Direction.CW);
    }

    public final void setBadgeColor(int i) {
        Paint paint = this.h;
        paint.setColor(i);
        paint.setAlpha(180);
        invalidate();
    }

    public final void setBadgeRadius(float f) {
        this.j = f;
        float width = getWidth();
        float height = getHeight();
        Path path = this.i;
        path.reset();
        float f2 = this.j;
        path.addRoundRect(0.0f, 0.0f, width, height, f2, f2, Path.Direction.CW);
        invalidate();
    }

    public final void setStartDrawable(int i) {
        Drawable drawable = getContext().getDrawable(i);
        drawable.getClass();
        int i2 = this.k;
        drawable.setBounds(0, 0, i2, i2);
        if (getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
            setCompoundDrawables(null, null, drawable, null);
        } else {
            setCompoundDrawables(drawable, null, null, null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PremiumTypeBadge(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PremiumTypeBadge(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PremiumTypeBadge(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
