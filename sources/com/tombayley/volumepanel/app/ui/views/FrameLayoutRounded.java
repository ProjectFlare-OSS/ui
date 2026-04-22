package com.tombayley.volumepanel.app.ui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import defpackage.l03;
import defpackage.pl0;
import defpackage.s01;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class FrameLayoutRounded extends FrameLayout {
    public float a;
    public float b;
    public float c;
    public float d;
    public final Path e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameLayoutRounded(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        this.e = new Path();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l03.c, i, i2);
        typedArrayObtainStyledAttributes.getClass();
        setTopLeftCornerRadius(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
        setTopRightCornerRadius(typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
        setBottomLeftCornerRadius(typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
        setBottomRightCornerRadius(typedArrayObtainStyledAttributes.getDimension(1, 0.0f));
        typedArrayObtainStyledAttributes.recycle();
        float f = this.a;
        s01 s01Var = new s01();
        s01Var.b = f;
        setOutlineProvider(s01Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        int iSave = canvas.save();
        Path path = this.e;
        path.reset();
        RectF rectF = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        float f = this.a;
        float f2 = this.b;
        float f3 = this.d;
        float f4 = this.c;
        path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CW);
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public final float getBottomLeftCornerRadius() {
        return this.c;
    }

    public final float getBottomRightCornerRadius() {
        return this.d;
    }

    public final Path getPath() {
        return this.e;
    }

    public final float getTopLeftCornerRadius() {
        return this.a;
    }

    public final float getTopRightCornerRadius() {
        return this.b;
    }

    public final void setBottomLeftCornerRadius(float f) {
        this.c = f;
        float f2 = this.a;
        s01 s01Var = new s01();
        s01Var.b = f2;
        setOutlineProvider(s01Var);
        invalidate();
    }

    public final void setBottomRightCornerRadius(float f) {
        this.d = f;
        float f2 = this.a;
        s01 s01Var = new s01();
        s01Var.b = f2;
        setOutlineProvider(s01Var);
        invalidate();
    }

    public final void setTopLeftCornerRadius(float f) {
        this.a = f;
        float f2 = this.a;
        s01 s01Var = new s01();
        s01Var.b = f2;
        setOutlineProvider(s01Var);
        invalidate();
    }

    public final void setTopRightCornerRadius(float f) {
        this.b = f;
        float f2 = this.a;
        s01 s01Var = new s01();
        s01Var.b = f2;
        setOutlineProvider(s01Var);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameLayoutRounded(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameLayoutRounded(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameLayoutRounded(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ FrameLayoutRounded(Context context, AttributeSet attributeSet, int i, int i2, int i3, pl0 pl0Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
