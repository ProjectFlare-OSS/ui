package com.bernaferrari.emojislider;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.tombayley.volumepanel.R;
import defpackage.au;
import defpackage.f31;
import defpackage.g31;
import defpackage.gm2;
import defpackage.h31;
import defpackage.h64;
import defpackage.i30;
import defpackage.kf;
import defpackage.l73;
import defpackage.n14;
import defpackage.n52;
import defpackage.o81;
import defpackage.oe;
import defpackage.pl0;
import defpackage.pv0;
import defpackage.q81;
import defpackage.tz2;
import defpackage.um1;
import defpackage.up3;
import defpackage.wp3;
import defpackage.zx3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class EmojiSlider extends View {
    public o81 A;
    public o81 B;
    public final up3 C;
    public final up3 D;
    public final int a;
    public final int b;
    public final int c;
    public boolean d;
    public final int e;
    public float f;
    public boolean g;
    public boolean h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public boolean m;
    public boolean n;
    public String o;
    public int p;
    public h31 q;
    public f31 r;
    public String s;
    public View t;
    public float u;
    public Drawable v;
    public final n14 w;
    public final i30 x;
    public final l73 y;
    public q81 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiSlider(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.g = true;
        this.h = true;
        this.i = 0.9d;
        this.k = 0.5f;
        this.l = true;
        this.m = true;
        this.n = true;
        this.o = "";
        this.p = 2500;
        this.q = new h31(context);
        f31 f31Var = f31.a;
        this.r = f31Var;
        this.s = "😍";
        this.u = 0.25f;
        n14 n14Var = new n14();
        this.w = n14Var;
        i30 i30Var = new i30(context);
        this.x = i30Var;
        l73 l73Var = new l73(context);
        this.y = l73Var;
        oe oeVar = new oe(new kf(Choreographer.getInstance()));
        pv0 pv0Var = new pv0(this, 0);
        up3 up3VarE = oeVar.e();
        up3VarE.a = wp3.a(3.0d, 5.0d);
        up3VarE.b(1.0d);
        up3VarE.c(1.0d);
        up3VarE.b = true;
        this.C = up3VarE;
        up3 up3VarE2 = oeVar.e();
        up3VarE2.a = wp3.a(40.0d, 7.0d);
        up3VarE2.b(0.0d);
        this.D = up3VarE2;
        float f = context.getResources().getDisplayMetrics().density;
        this.a = (int) (56.0f * f * 4.0f);
        int iA = n52.A(context.getResources().getDimension(R.dimen.slider_sticker_slider_handle_size) + (f * 8.0f));
        this.b = iA;
        this.e = iA / 2;
        up3VarE.j.add(pv0Var);
        up3VarE2.j.add(pv0Var);
        l73Var.setCallback(this);
        i30Var.setCallback(this);
        n14Var.setCallback(this);
        setResultHandleSize(context.getResources().getDimensionPixelSize(R.dimen.slider_sticker_slider_handle_size));
        n14Var.h = context.getResources().getDimensionPixelSize(R.dimen.slider_sticker_slider_height);
        float dimension = context.getResources().getDimension(R.dimen.slider_sticker_slider_track_height);
        n14Var.g = dimension / 2.0f;
        n14Var.i = dimension;
        n14Var.invalidateSelf();
        n14Var.invalidateSelf();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, tz2.a);
            typedArrayObtainStyledAttributes.getClass();
            try {
                setProgress(Math.max(Math.min(typedArrayObtainStyledAttributes.getFloat(8, this.u), 1.0f), 0.0f));
                Context context2 = getContext();
                context2.getClass();
                setColorStart(typedArrayObtainStyledAttributes.getColor(3, context2.getColor(R.color.slider_gradient_start)));
                Context context3 = getContext();
                context3.getClass();
                setColorEnd(typedArrayObtainStyledAttributes.getColor(2, context3.getColor(R.color.slider_gradient_end)));
                Context context4 = getContext();
                context4.getClass();
                setColorTrack(typedArrayObtainStyledAttributes.getColor(4, context4.getColor(R.color.slider_track)));
                Context context5 = getContext();
                context5.getClass();
                setColorStart(typedArrayObtainStyledAttributes.getColor(3, context5.getColor(R.color.slider_gradient_start)));
                Context context6 = getContext();
                context6.getClass();
                setColorEnd(typedArrayObtainStyledAttributes.getColor(2, context6.getColor(R.color.slider_gradient_end)));
                this.g = typedArrayObtainStyledAttributes.getBoolean(9, this.g);
                this.j = typedArrayObtainStyledAttributes.getBoolean(0, this.j);
                this.h = typedArrayObtainStyledAttributes.getBoolean(6, this.h);
                this.k = Math.max(Math.min(typedArrayObtainStyledAttributes.getFloat(1, this.k), 1.0f), 0.0f);
                this.n = typedArrayObtainStyledAttributes.getBoolean(12, this.n);
                setShouldDisplayAverage(typedArrayObtainStyledAttributes.getBoolean(10, this.m));
                this.l = typedArrayObtainStyledAttributes.getBoolean(11, this.l);
                this.p = typedArrayObtainStyledAttributes.getInt(14, this.p);
                this.i = Math.max(Math.min(typedArrayObtainStyledAttributes.getFloat(13, (float) this.i), 1.0f), 0.0f);
                if (typedArrayObtainStyledAttributes.getInt(7, 0) != 0) {
                    f31Var = f31.b;
                }
                this.r = f31Var;
                String string = typedArrayObtainStyledAttributes.getString(15);
                if (string != null) {
                    this.o = string;
                }
                String string2 = typedArrayObtainStyledAttributes.getString(5);
                setEmoji(string2 == null ? this.s : string2);
                if (this.m) {
                    i30Var.invalidateSelf();
                }
                if (this.l) {
                    l73Var.invalidateSelf();
                }
                n14Var.invalidateSelf();
                getThumbDrawable().invalidateSelf();
                invalidate();
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            setColorStart(context.getColor(R.color.slider_gradient_start));
            setColorEnd(context.getColor(R.color.slider_gradient_end));
            setColorTrack(context.getColor(R.color.slider_track));
            setEmoji(this.s);
        }
        this.c = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private final gm2 getPaddingForFloatingEmoji() {
        getLocationOnScreen(new int[2]);
        View view = this.t;
        view.getClass();
        view.getLocationOnScreen(new int[2]);
        float f = this.u;
        n14 n14Var = this.w;
        Float fValueOf = Float.valueOf(((r1[0] + n14Var.getBounds().left) + (f * n14Var.getBounds().width())) - r0[0]);
        float f2 = r1[1] + n14Var.getBounds().top;
        getContext().getClass();
        return new gm2(fValueOf, Float.valueOf((f2 + ((int) (32.0f * r8.getResources().getDisplayMetrics().density))) - r0[1]));
    }

    private final void setViewPressed(boolean z) {
        dispatchSetPressed(z);
    }

    public final void a() {
        if (this.t == null) {
            return;
        }
        gm2 paddingForFloatingEmoji = getPaddingForFloatingEmoji();
        float fFloatValue = ((Number) paddingForFloatingEmoji.a).floatValue();
        float fFloatValue2 = ((Number) paddingForFloatingEmoji.b).floatValue();
        h31 h31Var = this.q;
        String str = this.s;
        f31 f31Var = this.r;
        h31Var.getClass();
        str.getClass();
        f31Var.getClass();
        g31 g31Var = new g31(str);
        g31Var.b = fFloatValue;
        g31Var.c = fFloatValue2;
        g31Var.e = 0.0f;
        g31Var.g = f31Var;
        h31Var.j = g31Var;
        if (h31Var.i) {
            return;
        }
        h31Var.i = true;
        h31Var.doFrame(System.currentTimeMillis());
    }

    public final void b(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        n14 n14Var = this.w;
        if (!getThumbDrawable().getBounds().contains(x - n14Var.getBounds().left, ((int) motionEvent.getY()) - n14Var.getBounds().top)) {
            if (!this.g) {
                return;
            }
            Rect bounds = n14Var.getBounds();
            bounds.getClass();
            if (!bounds.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return;
            }
        }
        setViewPressed(true);
        a();
        this.C.c(this.i);
        o81 o81Var = this.A;
        if (o81Var != null) {
            o81Var.invoke();
        }
        this.d = true;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    public final void c(MotionEvent motionEvent) {
        if (this.d) {
            int x = (int) motionEvent.getX();
            n14 n14Var = this.w;
            setProgress((x - n14Var.getBounds().left) / n14Var.getBounds().width());
            float f = this.u;
            if (this.t != null) {
                gm2 paddingForFloatingEmoji = getPaddingForFloatingEmoji();
                float fFloatValue = ((Number) paddingForFloatingEmoji.a).floatValue();
                float fFloatValue2 = ((Number) paddingForFloatingEmoji.b).floatValue();
                h31 h31Var = this.q;
                g31 g31Var = h31Var.j;
                if (g31Var != null) {
                    g31Var.b = fFloatValue;
                    g31Var.c = fFloatValue2;
                    g31Var.e = (f * (h31Var.b - r0)) + h31Var.a;
                }
                h31Var.invalidateSelf();
            }
            q81 q81Var = this.z;
            if (q81Var != null) {
                q81Var.invoke(Float.valueOf(this.u));
            }
        }
    }

    public final void d(int i, Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
        int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
        int iHeight = this.w.getBounds().height() / 2;
        drawable.setBounds(i - intrinsicWidth, iHeight - intrinsicHeight, i + intrinsicWidth, iHeight + intrinsicHeight);
    }

    public final boolean getAllowReselection() {
        return this.j;
    }

    public final i30 getAverageDrawable() {
        return this.x;
    }

    public final float getAverageProgressValue() {
        return this.k;
    }

    public final int getColorEnd() {
        return this.w.f;
    }

    public final int getColorStart() {
        return this.w.e;
    }

    public final int getColorTrack() {
        return this.w.a.getColor();
    }

    public final String getEmoji() {
        return this.s;
    }

    public final f31 getFloatingEmojiDirection() {
        return this.r;
    }

    public final q81 getPositionListener() {
        return this.z;
    }

    public final float getProgress() {
        return this.u;
    }

    public final boolean getRegisterTouchOnTrack() {
        return this.g;
    }

    public final l73 getResultDrawable() {
        return this.y;
    }

    public final boolean getShouldDisplayAverage() {
        return this.m;
    }

    public final boolean getShouldDisplayResultPicture() {
        return this.l;
    }

    public final boolean getShouldDisplayTooltip() {
        return this.n;
    }

    public final View getSliderParticleSystem() {
        return this.t;
    }

    public final o81 getStartTrackingListener() {
        return this.A;
    }

    public final o81 getStopTrackingListener() {
        return this.B;
    }

    public final Drawable getThumbDrawable() {
        Drawable drawable = this.v;
        if (drawable != null) {
            return drawable;
        }
        um1.w("thumbDrawable");
        throw null;
    }

    public final double getThumbSizePercentWhenPressed() {
        return this.i;
    }

    public final int getTooltipAutoDismissTimer() {
        return this.p;
    }

    @Override // android.view.View
    public final String getTooltipText() {
        return this.o;
    }

    public final n14 getTrackDrawable() {
        return this.w;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        drawable.getClass();
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        n14 n14Var = this.w;
        n14Var.draw(canvas);
        if (this.m) {
            int colorStart = getColorStart();
            int colorEnd = getColorEnd();
            float f = this.k;
            int iRgb = Color.rgb(Color.red(colorStart) + ((int) ((Color.red(colorEnd) - r4) * f)), Color.green(colorStart) + ((int) ((Color.green(colorEnd) - r5) * f)), Color.blue(colorStart) + ((int) ((Color.blue(colorEnd) - r1) * f)));
            i30 i30Var = this.x;
            i30Var.e = iRgb;
            i30Var.invalidateSelf();
            float f2 = (float) this.D.d.a;
            float fWidth = this.k * n14Var.getBounds().width();
            float fHeight = n14Var.getBounds().height() / 2;
            canvas.save();
            canvas.translate(n14Var.getBounds().left, n14Var.getBounds().top);
            canvas.scale(f2, f2, fWidth, fHeight);
            d(n52.A(fWidth), i30Var);
            i30Var.draw(canvas);
            canvas.restore();
        }
        float fWidth2 = this.u * n14Var.getBounds().width();
        float f3 = (float) this.C.d.a;
        canvas.save();
        canvas.translate(n14Var.getBounds().left, n14Var.getBounds().top);
        canvas.scale(f3, f3, fWidth2, (n14Var.getBounds().bottom - n14Var.getBounds().top) / 2.0f);
        d(n52.A(fWidth2), getThumbDrawable());
        getThumbDrawable().draw(canvas);
        canvas.restore();
        if (this.l) {
            float fWidth3 = this.u * n14Var.getBounds().width();
            canvas.save();
            canvas.translate(n14Var.getBounds().left, n14Var.getBounds().top);
            canvas.scale(1.0f, 1.0f, fWidth3, n14Var.getBounds().height() / 2.0f);
            int iA = n52.A(fWidth3);
            Drawable drawable = this.y;
            d(iA, drawable);
            drawable.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.resolveSizeAndState(this.a, i, 0), View.resolveSizeAndState(this.b, i2, 0));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int paddingLeft = getPaddingLeft();
        int i5 = this.e;
        int iMax = Math.max(paddingLeft, i5);
        int i6 = i2 / 2;
        n14 n14Var = this.w;
        n14Var.setBounds(iMax, i6 - (n14Var.h / 2), i - Math.max(getPaddingRight(), i5), (n14Var.h / 2) + i6);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (!this.h || !isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            if (isScrollContainer()) {
                this.f = motionEvent.getX();
                return true;
            }
            b(motionEvent);
            return true;
        }
        if (action != 1) {
            if (action != 2) {
                if (action == 3) {
                    if (this.d) {
                        this.d = false;
                        setPressed(false);
                    }
                    invalidate();
                    return true;
                }
            } else {
                if (this.d) {
                    c(motionEvent);
                    return true;
                }
                if (Math.abs(motionEvent.getX() - this.f) > this.c) {
                    b(motionEvent);
                }
            }
            return true;
        }
        if (this.d) {
            super.performClick();
        }
        if (!this.d && this.g) {
            Rect bounds = this.w.getBounds();
            bounds.getClass();
            if (bounds.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.d = true;
                a();
                c(motionEvent);
            }
        }
        up3 up3Var = this.C;
        up3Var.c(1.0d);
        if (this.d) {
            if (!this.j) {
                l73 l73Var = this.y;
                l73Var.c.c(1.0d);
                l73Var.invalidateSelf();
                this.D.c(1.0d);
                up3Var.c(0.0d);
                this.h = false;
                invalidate();
            }
            h31 h31Var = this.q;
            g31 g31Var = h31Var.j;
            if (g31Var != null) {
                h31Var.d.add(0, g31Var);
                h31Var.j = null;
            }
            o81 o81Var = this.B;
            if (o81Var != null) {
                o81Var.invoke();
            }
        }
        this.d = false;
        setPressed(false);
        invalidate();
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return true;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        drawable.getClass();
        runnable.getClass();
    }

    public final void setAllowReselection(boolean z) {
        this.j = z;
    }

    public final void setAverageProgressValue(float f) {
        this.k = f;
    }

    public final void setColorEnd(int i) {
        n14 n14Var = this.w;
        if (n14Var.f == i) {
            return;
        }
        n14Var.f = i;
        Rect bounds = n14Var.getBounds();
        bounds.getClass();
        n14Var.a(bounds);
    }

    public final void setColorStart(int i) {
        n14 n14Var = this.w;
        if (n14Var.e == i) {
            return;
        }
        n14Var.e = i;
        Rect bounds = n14Var.getBounds();
        bounds.getClass();
        n14Var.a(bounds);
    }

    public final void setColorTrack(int i) {
        this.w.a.setColor(i);
    }

    public final void setEmoji(String str) {
        str.getClass();
        this.s = str;
        Context context = getContext();
        context.getClass();
        zx3 zx3Var = new zx3(context, context.getResources().getDisplayMetrics().widthPixels);
        SpannableString spannableString = new SpannableString(str);
        SpannableString spannableString2 = zx3Var.c;
        if (spannableString2 == null || !spannableString2.equals(spannableString)) {
            zx3Var.c = spannableString;
            zx3Var.a();
            zx3Var.invalidateSelf();
        }
        zx3Var.b.setTextSize(context.getResources().getDimension(R.dimen.slider_sticker_slider_handle_size));
        zx3Var.a();
        zx3Var.invalidateSelf();
        setThumbDrawable(zx3Var);
        getThumbDrawable().setCallback(this);
        invalidate();
    }

    public final void setFloatingEmojiDirection(f31 f31Var) {
        f31Var.getClass();
        this.r = f31Var;
    }

    public final void setPositionListener(q81 q81Var) {
        this.z = q81Var;
    }

    public final void setProgress(float f) {
        float fMax = Math.max(Math.min(f, 1.0f), 0.0f);
        this.u = fMax;
        n14 n14Var = this.w;
        n14Var.d = fMax;
        n14Var.invalidateSelf();
        invalidate();
    }

    public final void setRegisterTouchOnTrack(boolean z) {
        this.g = z;
    }

    public final void setResultDrawable(Bitmap bitmap) {
        bitmap.getClass();
        l73 l73Var = this.y;
        l73Var.getClass();
        au auVar = l73Var.a;
        auVar.getClass();
        h64 h64Var = new h64(bitmap);
        auVar.a = h64Var;
        h64Var.setCallback(auVar);
        h64 h64Var2 = auVar.a;
        h64Var2.getClass();
        h64Var2.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
        auVar.invalidateSelf();
    }

    public final void setResultHandleSize(int i) {
        float f = i;
        l73 l73Var = this.y;
        l73Var.d = f;
        au auVar = l73Var.a;
        auVar.b = f;
        l73Var.b.c = f / 2.0f;
        auVar.invalidateSelf();
        l73Var.b.invalidateSelf();
    }

    public final void setShouldDisplayAverage(boolean z) {
        this.m = z;
        invalidate();
    }

    public final void setShouldDisplayResultPicture(boolean z) {
        this.l = z;
    }

    public final void setShouldDisplayTooltip(boolean z) {
        this.n = z;
    }

    public final void setSliderParticleSystem(View view) {
        this.t = view;
        if ((view != null ? view.getBackground() : null) instanceof h31) {
            Drawable background = view.getBackground();
            background.getClass();
            this.q = (h31) background;
        } else if (view != null) {
            view.setBackground(this.q);
        }
    }

    public final void setStartTrackingListener(o81 o81Var) {
        this.A = o81Var;
    }

    public final void setStopTrackingListener(o81 o81Var) {
        this.B = o81Var;
    }

    public final void setThumbDrawable(Drawable drawable) {
        drawable.getClass();
        this.v = drawable;
    }

    public final void setThumbSizePercentWhenPressed(double d) {
        this.i = d;
    }

    public final void setTooltipAutoDismissTimer(int i) {
        this.p = i;
    }

    public final void setTooltipText(String str) {
        str.getClass();
        this.o = str;
    }

    public final void setUserSeekable(boolean z) {
        this.h = z;
    }

    public final void setValueSelected(boolean z) {
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        drawable.getClass();
        runnable.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmojiSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmojiSlider(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ EmojiSlider(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
