package com.facebook.shimmer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import defpackage.sk3;
import defpackage.uk3;
import defpackage.vk3;
import defpackage.vz2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ShimmerFrameLayout extends FrameLayout {
    public final Paint a;
    public final vk3 b;
    public boolean c;

    public ShimmerFrameLayout(Context context) {
        super(context);
        this.a = new Paint();
        this.b = new vk3();
        this.c = true;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        sk3 sk3Var;
        setWillNotDraw(false);
        this.b.setCallback(this);
        if (attributeSet == null) {
            b(new sk3(0).l());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vz2.a, 0, 0);
        try {
            if (typedArrayObtainStyledAttributes.hasValue(4) && typedArrayObtainStyledAttributes.getBoolean(4, false)) {
                sk3Var = new sk3(1);
                ((uk3) sk3Var.b).p = false;
            } else {
                sk3Var = new sk3(0);
            }
            b(sk3Var.m(typedArrayObtainStyledAttributes).l());
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(uk3 uk3Var) {
        boolean zIsStarted;
        vk3 vk3Var = this.b;
        vk3Var.f = uk3Var;
        if (uk3Var != null) {
            vk3Var.b.setXfermode(new PorterDuffXfermode(vk3Var.f.p ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
        }
        vk3Var.b();
        if (vk3Var.f != null) {
            ValueAnimator valueAnimator = vk3Var.e;
            if (valueAnimator != null) {
                zIsStarted = valueAnimator.isStarted();
                vk3Var.e.cancel();
                vk3Var.e.removeAllUpdateListeners();
            } else {
                zIsStarted = false;
            }
            uk3 uk3Var2 = vk3Var.f;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (uk3Var2.t / uk3Var2.s) + 1.0f);
            vk3Var.e = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setRepeatMode(vk3Var.f.r);
            vk3Var.e.setRepeatCount(vk3Var.f.q);
            ValueAnimator valueAnimator2 = vk3Var.e;
            uk3 uk3Var3 = vk3Var.f;
            valueAnimator2.setDuration(uk3Var3.s + uk3Var3.t);
            vk3Var.e.addUpdateListener(vk3Var.a);
            if (zIsStarted) {
                vk3Var.e.start();
            }
        }
        vk3Var.invalidateSelf();
        if (uk3Var == null || !uk3Var.n) {
            setLayerType(0, null);
        } else {
            setLayerType(2, this.a);
        }
    }

    public final void c() {
        vk3 vk3Var = this.b;
        ValueAnimator valueAnimator = vk3Var.e;
        if (valueAnimator == null || valueAnimator == null || !valueAnimator.isStarted()) {
            return;
        }
        vk3Var.e.cancel();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.c) {
            this.b.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.b;
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Paint();
        this.b = new vk3();
        this.c = true;
        a(context, attributeSet);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Paint();
        this.b = new vk3();
        this.c = true;
        a(context, attributeSet);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = new Paint();
        this.b = new vk3();
        this.c = true;
        a(context, attributeSet);
    }
}
