package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tv3 extends View {
    public float a;
    public float b;
    public float c;
    public int d;
    public int e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public final Paint j;
    public final RectF k;
    public final RectF l;
    public final Paint m;
    public final Paint n;
    public AnimatorSet o;
    public final Paint p;
    public Bitmap q;
    public float r;
    public int s;
    public float t;
    public float u;
    public float v;
    public q81 w;

    public tv3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = true;
        this.j = new Paint(1);
        this.k = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.l = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.m = new Paint(1);
        this.n = new Paint(1);
        this.o = new AnimatorSet();
        this.p = new Paint(1);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, uz2.a, i, R.style.Switcher);
            typedArrayObtainStyledAttributes.getClass();
            setSwitchElevation(typedArrayObtainStyledAttributes.getDimension(1, 0.0f));
            setOnColor(typedArrayObtainStyledAttributes.getColor(5, 0));
            setOffColor(typedArrayObtainStyledAttributes.getColor(4, 0));
            setIconColor(typedArrayObtainStyledAttributes.getColor(3, 0));
            setChecked(typedArrayObtainStyledAttributes.getBoolean(0, true));
            if (!this.f) {
                setIconProgress(1.0f);
            }
            setCurrentColor(this.f ? getOnColor() : getOffColor());
            getIconPaint().setColor(getIconColor());
            setDefHeight(typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0));
            setDefWidth(typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
        setOnClickListener(new vv(27, (xv3) this));
    }

    private final void setShadowBlurRadius(float f) {
        getContext().getClass();
        setSwitchElevation(Math.min((f / ((int) TypedValue.applyDimension(1, 24.0f, r0.getResources().getDisplayMetrics()))) * 25.0f, 25.0f));
    }

    public AnimatorSet getAnimatorSet() {
        return this.o;
    }

    public int getCurrentColor() {
        return this.s;
    }

    public int getDefHeight() {
        return this.d;
    }

    public int getDefWidth() {
        return this.e;
    }

    public Paint getIconClipPaint() {
        return this.n;
    }

    public float getIconClipRadius() {
        return this.b;
    }

    public RectF getIconClipRect() {
        return this.l;
    }

    public float getIconCollapsedWidth() {
        return this.c;
    }

    public int getIconColor() {
        return this.i;
    }

    public float getIconHeight() {
        return this.u;
    }

    public Paint getIconPaint() {
        return this.m;
    }

    public float getIconProgress() {
        return this.v;
    }

    public float getIconRadius() {
        return this.a;
    }

    public RectF getIconRect() {
        return this.k;
    }

    public final q81 getListener() {
        return this.w;
    }

    public int getOffColor() {
        return this.h;
    }

    public int getOnColor() {
        return this.g;
    }

    public Bitmap getShadow() {
        return this.q;
    }

    public float getShadowOffset() {
        return this.r;
    }

    public Paint getShadowPaint() {
        return this.p;
    }

    public float getSwitchElevation() {
        return this.t;
    }

    public Paint getSwitcherPaint() {
        return this.j;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            super.onRestoreInstanceState(bundle.getParcelable("switch_state"));
            setChecked(bundle.getBoolean("checked"));
            if (this.f) {
                return;
            }
            xv3 xv3Var = (xv3) this;
            xv3Var.setCurrentColor(xv3Var.getOffColor());
            xv3Var.setIconProgress(1.0f);
            xv3Var.z = -((xv3Var.getWidth() - xv3Var.getShadowOffset()) - (xv3Var.y * 2.0f));
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putBoolean("checked", this.f);
        bundle.putParcelable("switch_state", super.onSaveInstanceState());
        return bundle;
    }

    public void setAnimatorSet(AnimatorSet animatorSet) {
        this.o = animatorSet;
    }

    public void setChecked(boolean z) {
        this.f = z;
    }

    public void setCurrentColor(int i) {
        this.s = i;
        getSwitcherPaint().setColor(i);
        getIconClipPaint().setColor(i);
    }

    public void setDefHeight(int i) {
        this.d = i;
    }

    public void setDefWidth(int i) {
        this.e = i;
    }

    public void setIconClipRadius(float f) {
        this.b = f;
    }

    public void setIconCollapsedWidth(float f) {
        this.c = f;
    }

    public void setIconColor(int i) {
        this.i = i;
    }

    public void setIconHeight(float f) {
        this.u = f;
    }

    public void setIconProgress(float f) {
        this.v = f;
    }

    public void setIconRadius(float f) {
        this.a = f;
    }

    public final void setListener(q81 q81Var) {
        this.w = q81Var;
    }

    public void setOffColor(int i) {
        this.h = i;
    }

    public final void setOnCheckedChangeListener(q81 q81Var) {
        q81Var.getClass();
        this.w = q81Var;
    }

    public void setOnColor(int i) {
        this.g = i;
    }

    public void setShadow(Bitmap bitmap) {
        this.q = bitmap;
    }

    public void setShadowOffset(float f) {
        this.r = f;
    }

    public void setSwitchElevation(float f) {
        this.t = f;
    }
}
