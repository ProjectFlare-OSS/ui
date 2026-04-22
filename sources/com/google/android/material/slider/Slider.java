package com.google.android.material.slider;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import defpackage.j52;
import defpackage.mt1;
import defpackage.pk4;
import defpackage.rx;
import defpackage.xw;
import defpackage.yi1;
import defpackage.yr;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class Slider extends yr {
    public Slider(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.value});
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            setValue(typedArrayObtainStyledAttributes.getFloat(0, 0.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public int getActiveThumbIndex() {
        return this.p0;
    }

    public int getContinuousModeTickCount() {
        return this.s0;
    }

    public int getFocusedThumbIndex() {
        return this.q0;
    }

    public int getHaloRadius() {
        return this.H;
    }

    public ColorStateList getHaloTintList() {
        return this.A0;
    }

    public int getLabelBehavior() {
        return this.C;
    }

    public float getStepSize() {
        return this.r0;
    }

    @Override // defpackage.yr
    public float getThumbElevation() {
        return this.R0;
    }

    public int getThumbHeight() {
        return this.G;
    }

    @Override // defpackage.yr
    public int getThumbRadius() {
        return this.F / 2;
    }

    @Override // defpackage.yr
    public ColorStateList getThumbStrokeColor() {
        return this.T0;
    }

    @Override // defpackage.yr
    public float getThumbStrokeWidth() {
        return this.S0;
    }

    @Override // defpackage.yr
    public ColorStateList getThumbTintList() {
        return this.U0;
    }

    public int getThumbTrackGapSize() {
        return this.I;
    }

    public int getThumbWidth() {
        return this.F;
    }

    public int getTickActiveRadius() {
        return this.v0;
    }

    public ColorStateList getTickActiveTintList() {
        return this.B0;
    }

    public int getTickInactiveRadius() {
        return this.w0;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.C0;
    }

    public ColorStateList getTickTintList() {
        if (this.C0.equals(this.B0)) {
            return this.B0;
        }
        xw.p("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
        return null;
    }

    public int getTickVisibilityMode() {
        return this.u0;
    }

    public ColorStateList getTrackActiveTintList() {
        return this.D0;
    }

    @Override // defpackage.yr
    public int getTrackCornerSize() {
        int i = this.M;
        return i == -1 ? this.D / 2 : i;
    }

    public int getTrackHeight() {
        return this.D;
    }

    public ColorStateList getTrackIconActiveColor() {
        return this.T;
    }

    public Drawable getTrackIconActiveEnd() {
        return this.R;
    }

    public Drawable getTrackIconActiveStart() {
        return this.P;
    }

    public ColorStateList getTrackIconInactiveColor() {
        return this.b0;
    }

    public Drawable getTrackIconInactiveEnd() {
        return this.W;
    }

    public Drawable getTrackIconInactiveStart() {
        return this.U;
    }

    public int getTrackIconSize() {
        return this.c0;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.E0;
    }

    public int getTrackInsideCornerSize() {
        return this.N;
    }

    public int getTrackSidePadding() {
        return this.E;
    }

    public int getTrackStopIndicatorSize() {
        return this.L;
    }

    public ColorStateList getTrackTintList() {
        if (this.E0.equals(this.D0)) {
            return this.D0;
        }
        xw.p("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
        return null;
    }

    public int getTrackWidth() {
        return this.x0;
    }

    public float getValue() {
        return getValues().get(0).floatValue();
    }

    public float getValueFrom() {
        return this.m0;
    }

    public float getValueTo() {
        return this.n0;
    }

    @Override // defpackage.yr
    public void setCentered(boolean z) {
        if (this.O == z) {
            return;
        }
        this.O = z;
        float f = this.m0;
        if (z) {
            setValues(Float.valueOf((f + this.n0) / 2.0f));
        } else {
            setValues(Float.valueOf(f));
        }
        O(true);
    }

    public void setContinuousModeTickCount(int i) {
        if (i < 0) {
            xw.l(pk4.l(i, "The continuousModeTickCount(", ") must be greater than or equal to 0"));
        } else if (this.s0 != i) {
            this.s0 = i;
            this.z0 = true;
            postInvalidate();
        }
    }

    public void setCustomThumbDrawable(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        a(this.F, drawableNewDrawable);
        this.P0 = drawableNewDrawable;
        this.Q0.clear();
        postInvalidate();
    }

    @Override // defpackage.yr, android.view.View
    public /* bridge */ /* synthetic */ void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.o0.size()) {
            xw.l("index out of range");
            return;
        }
        this.q0 = i;
        this.h.w(i);
        postInvalidate();
    }

    @Override // defpackage.yr
    public void setHaloRadius(int i) {
        if (i == this.H) {
            return;
        }
        this.H = i;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setRadius(this.H);
        } else {
            postInvalidate();
        }
    }

    public void setHaloRadiusResource(int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    @Override // defpackage.yr
    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.A0)) {
            return;
        }
        this.A0 = colorStateList;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        int iN = n(colorStateList);
        Paint paint = this.d;
        paint.setColor(iN);
        paint.setAlpha(63);
        invalidate();
    }

    @Override // defpackage.yr
    public void setLabelBehavior(int i) {
        if (this.C != i) {
            this.C = i;
            O(true);
        }
    }

    public /* bridge */ /* synthetic */ void setLabelFormatter(mt1 mt1Var) {
    }

    @Override // defpackage.yr
    public void setOrientation(int i) {
        if (this.z == i) {
            return;
        }
        this.z = i;
        O(true);
    }

    public void setStepSize(float f) {
        if (f >= 0.0f) {
            if (this.r0 != f) {
                this.r0 = f;
                this.z0 = true;
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The stepSize(" + f + ") must be 0, or a factor of the valueFrom(" + this.m0 + ")-valueTo(" + this.n0 + ") range");
    }

    @Override // defpackage.yr
    public void setThumbElevation(float f) {
        if (f == this.R0) {
            return;
        }
        this.R0 = f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.O0;
            if (i >= arrayList.size()) {
                return;
            }
            ((j52) arrayList.get(i)).r(this.R0);
            i++;
        }
    }

    public void setThumbElevationResource(int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    @Override // defpackage.yr
    public void setThumbHeight(int i) {
        if (i == this.G) {
            return;
        }
        this.G = i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.O0;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((j52) arrayList.get(i2)).setBounds(0, 0, this.F, this.G);
            i2++;
        }
        Drawable drawable = this.P0;
        if (drawable != null) {
            a(this.F, drawable);
        }
        Iterator it = this.Q0.iterator();
        while (it.hasNext()) {
            a(this.F, (Drawable) it.next());
        }
        O(false);
    }

    public void setThumbHeightResource(int i) {
        setThumbHeight(getResources().getDimensionPixelSize(i));
    }

    public void setThumbRadius(int i) {
        int i2 = i * 2;
        setThumbWidth(i2);
        setThumbHeight(i2);
    }

    public void setThumbRadiusResource(int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    @Override // defpackage.yr
    public void setThumbStrokeColor(ColorStateList colorStateList) {
        if (colorStateList == this.T0) {
            return;
        }
        this.T0 = colorStateList;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.O0;
            if (i >= arrayList.size()) {
                postInvalidate();
                return;
            } else {
                ((j52) arrayList.get(i)).x(colorStateList);
                i++;
            }
        }
    }

    public void setThumbStrokeColorResource(int i) {
        if (i != 0) {
            setThumbStrokeColor(yi1.o(getContext(), i));
        }
    }

    @Override // defpackage.yr
    public void setThumbStrokeWidth(float f) {
        if (f == this.S0) {
            return;
        }
        this.S0 = f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.O0;
            if (i >= arrayList.size()) {
                postInvalidate();
                return;
            } else {
                ((j52) arrayList.get(i)).z(f);
                i++;
            }
        }
    }

    public void setThumbStrokeWidthResource(int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    @Override // defpackage.yr
    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.U0)) {
            return;
        }
        this.U0 = colorStateList;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.O0;
            if (i >= arrayList.size()) {
                invalidate();
                return;
            } else {
                ((j52) arrayList.get(i)).s(this.U0);
                i++;
            }
        }
    }

    @Override // defpackage.yr
    public void setThumbTrackGapSize(int i) {
        if (this.I == i) {
            return;
        }
        this.I = i;
        invalidate();
    }

    @Override // defpackage.yr
    public void setThumbWidth(int i) {
        if (i == this.F) {
            return;
        }
        this.F = i;
        Drawable drawable = this.P0;
        if (drawable != null) {
            a(i, drawable);
        }
        for (int i2 = 0; i2 < this.Q0.size(); i2++) {
            a(i, (Drawable) this.Q0.get(i2));
        }
        y(i, null);
    }

    public void setThumbWidthResource(int i) {
        setThumbWidth(getResources().getDimensionPixelSize(i));
    }

    @Override // defpackage.yr
    public void setTickActiveRadius(int i) {
        if (this.v0 != i) {
            this.v0 = i;
            this.f.setStrokeWidth(i * 2);
            O(false);
        }
    }

    @Override // defpackage.yr
    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.B0)) {
            return;
        }
        this.B0 = colorStateList;
        this.f.setColor(n(colorStateList));
        invalidate();
    }

    @Override // defpackage.yr
    public void setTickInactiveRadius(int i) {
        if (this.w0 != i) {
            this.w0 = i;
            this.e.setStrokeWidth(i * 2);
            O(false);
        }
    }

    @Override // defpackage.yr
    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.C0)) {
            return;
        }
        this.C0 = colorStateList;
        this.e.setColor(n(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisibilityMode(int i) {
        if (this.u0 != i) {
            this.u0 = i;
            postInvalidate();
        }
    }

    @Deprecated
    public void setTickVisible(boolean z) {
        setTickVisibilityMode(z ? 0 : 2);
    }

    @Override // defpackage.yr
    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.D0)) {
            return;
        }
        this.D0 = colorStateList;
        this.b.setColor(n(colorStateList));
        invalidate();
    }

    @Override // defpackage.yr
    public void setTrackCornerSize(int i) {
        if (this.M == i) {
            return;
        }
        this.M = i;
        invalidate();
    }

    @Override // defpackage.yr
    public void setTrackHeight(int i) {
        if (this.D != i) {
            this.D = i;
            this.a.setStrokeWidth(i);
            this.b.setStrokeWidth(this.D);
            O(false);
        }
    }

    @Override // defpackage.yr
    public void setTrackIconActiveColor(ColorStateList colorStateList) {
        if (colorStateList == this.T) {
            return;
        }
        this.T = colorStateList;
        L();
        K();
        invalidate();
    }

    @Override // defpackage.yr
    public void setTrackIconActiveEnd(Drawable drawable) {
        if (drawable == this.R) {
            return;
        }
        this.R = drawable;
        this.S = false;
        K();
        invalidate();
    }

    @Override // defpackage.yr
    public void setTrackIconActiveStart(Drawable drawable) {
        if (drawable == this.P) {
            return;
        }
        this.P = drawable;
        this.Q = false;
        L();
        invalidate();
    }

    @Override // defpackage.yr
    public void setTrackIconInactiveColor(ColorStateList colorStateList) {
        if (colorStateList == this.b0) {
            return;
        }
        this.b0 = colorStateList;
        N();
        M();
        invalidate();
    }

    @Override // defpackage.yr
    public void setTrackIconInactiveEnd(Drawable drawable) {
        if (drawable == this.W) {
            return;
        }
        this.W = drawable;
        this.a0 = false;
        M();
        invalidate();
    }

    @Override // defpackage.yr
    public void setTrackIconInactiveStart(Drawable drawable) {
        if (drawable == this.U) {
            return;
        }
        this.U = drawable;
        this.V = false;
        N();
        invalidate();
    }

    @Override // defpackage.yr
    public void setTrackIconSize(int i) {
        if (this.c0 == i) {
            return;
        }
        this.c0 = i;
        invalidate();
    }

    @Override // defpackage.yr
    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.E0)) {
            return;
        }
        this.E0 = colorStateList;
        this.a.setColor(n(colorStateList));
        invalidate();
    }

    @Override // defpackage.yr
    public void setTrackInsideCornerSize(int i) {
        if (this.N == i) {
            return;
        }
        this.N = i;
        invalidate();
    }

    @Override // defpackage.yr
    public void setTrackStopIndicatorSize(int i) {
        if (this.L == i) {
            return;
        }
        this.L = i;
        this.g.setStrokeWidth(i);
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValue(float f) {
        setValues(Float.valueOf(f));
    }

    public void setValueFrom(float f) {
        this.m0 = f;
        this.z0 = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.n0 = f;
        this.z0 = true;
        postInvalidate();
    }

    public void setTrackIconActiveEnd(int i) {
        setTrackIconActiveEnd(i != 0 ? rx.y(getContext(), i) : null);
    }

    public void setTrackIconActiveStart(int i) {
        setTrackIconActiveStart(i != 0 ? rx.y(getContext(), i) : null);
    }

    public void setTrackIconInactiveEnd(int i) {
        setTrackIconInactiveEnd(i != 0 ? rx.y(getContext(), i) : null);
    }

    public void setTrackIconInactiveStart(int i) {
        setTrackIconInactiveStart(i != 0 ? rx.y(getContext(), i) : null);
    }

    public void setCustomThumbDrawable(int i) {
        setCustomThumbDrawable(getResources().getDrawable(i));
    }

    public Slider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tombayley.volumepanel.R.attr.sliderStyle);
    }

    public Slider(Context context) {
        this(context, null);
    }
}
