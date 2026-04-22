package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class x42 extends CardView implements Checkable, pj3 {
    public static final int[] k = {R.attr.state_checkable};
    public static final int[] l = {R.attr.state_checked};
    public static final int[] m = {com.tombayley.volumepanel.R.attr.state_dragged};
    public static final int[] n = {R.attr.state_hovered};
    public final z42 g;
    public final boolean h;
    public boolean i;
    public boolean j;

    public x42(Context context) {
        cr3 cr3VarG;
        super(qg0.S(context, null, com.tombayley.volumepanel.R.attr.materialCardViewStyle, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_CardView), null, com.tombayley.volumepanel.R.attr.materialCardViewStyle);
        this.i = false;
        this.j = false;
        this.h = true;
        TypedArray typedArrayW = jw.w(getContext(), null, zz2.t, com.tombayley.volumepanel.R.attr.materialCardViewStyle, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_CardView, new int[0]);
        z42 z42Var = new z42(this);
        this.g = z42Var;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        j52 j52Var = z42Var.c;
        j52Var.s(cardBackgroundColor);
        z42Var.b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        z42Var.l();
        x42 x42Var = z42Var.a;
        ColorStateList colorStateListH = mk5.H(x42Var.getContext(), typedArrayW, 11);
        z42Var.o = colorStateListH;
        if (colorStateListH == null) {
            z42Var.o = ColorStateList.valueOf(-1);
        }
        z42Var.i = typedArrayW.getDimensionPixelSize(12, 0);
        boolean z = typedArrayW.getBoolean(0, false);
        z42Var.t = z;
        x42Var.setLongClickable(z);
        z42Var.m = mk5.H(x42Var.getContext(), typedArrayW, 6);
        z42Var.g(mk5.I(x42Var.getContext(), typedArrayW, 2));
        z42Var.g = typedArrayW.getDimensionPixelSize(5, 0);
        z42Var.f = typedArrayW.getDimensionPixelSize(4, 0);
        z42Var.h = typedArrayW.getInteger(3, 8388661);
        ColorStateList colorStateListH2 = mk5.H(x42Var.getContext(), typedArrayW, 7);
        z42Var.l = colorStateListH2;
        if (colorStateListH2 == null) {
            z42Var.l = ColorStateList.valueOf(n95.A(x42Var.getContext(), k85.C(x42Var, com.tombayley.volumepanel.R.attr.colorControlHighlight)));
        }
        ColorStateList colorStateListH3 = mk5.H(x42Var.getContext(), typedArrayW, 1);
        colorStateListH3 = colorStateListH3 == null ? ColorStateList.valueOf(0) : colorStateListH3;
        j52 j52Var2 = z42Var.d;
        j52Var2.s(colorStateListH3);
        RippleDrawable rippleDrawable = z42Var.p;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(z42Var.l);
        }
        j52Var.r(x42Var.getCardElevation());
        float f = z42Var.i;
        ColorStateList colorStateList = z42Var.o;
        j52Var2.z(f);
        j52Var2.x(colorStateList);
        x42Var.setBackgroundInternal(z42Var.d(j52Var));
        Drawable drawableC = z42Var.j() ? z42Var.c() : j52Var2;
        z42Var.j = drawableC;
        x42Var.setForeground(z42Var.d(drawableC));
        if (z42Var.e == -1.0f && (cr3VarG = cr3.g(x42Var.getContext(), typedArrayW, 8)) != null) {
            xp3 xp3VarL = nl1.L(x42Var.getContext());
            j52Var.q(xp3VarL);
            j52Var2.q(xp3VarL);
            j52 j52Var3 = z42Var.r;
            if (j52Var3 != null) {
                j52Var3.q(xp3VarL);
            }
            z42Var.h(cr3VarG);
        }
        typedArrayW.recycle();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.g.c.getBounds());
        return rectF;
    }

    @Override // androidx.cardview.widget.CardView
    public final void c(int i, int i2, int i3, int i4) {
        z42 z42Var = this.g;
        z42Var.b.set(i, i2, i3, i4);
        z42Var.l();
    }

    public final void d() {
        z42 z42Var;
        RippleDrawable rippleDrawable;
        if (Build.VERSION.SDK_INT <= 26 || (rippleDrawable = (z42Var = this.g).p) == null) {
            return;
        }
        Rect bounds = rippleDrawable.getBounds();
        int i = bounds.bottom;
        z42Var.p.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
        z42Var.p.setBounds(bounds.left, bounds.top, bounds.right, i);
    }

    public final void e(int i, int i2, int i3, int i4) {
        super.c(i, i2, i3, i4);
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.g.c.b.c;
    }

    public ColorStateList getCardForegroundColor() {
        return this.g.d.b.c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.g.k;
    }

    public int getCheckedIconGravity() {
        return this.g.h;
    }

    public int getCheckedIconMargin() {
        return this.g.f;
    }

    public int getCheckedIconSize() {
        return this.g.g;
    }

    public ColorStateList getCheckedIconTint() {
        return this.g.m;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.g.b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.g.b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.g.b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.g.b.top;
    }

    public float getProgress() {
        return this.g.c.b.j;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.g.c.l();
    }

    public ColorStateList getRippleColor() {
        return this.g.l;
    }

    public oi3 getShapeAppearanceModel() {
        return this.g.n.d();
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.g.o;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.g.o;
    }

    public int getStrokeWidth() {
        return this.g.i;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z42 z42Var = this.g;
        z42Var.k();
        vk5.C(this, z42Var.c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 8);
        z42 z42Var = this.g;
        if (z42Var != null && z42Var.t) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, k);
        }
        if (this.i) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, l);
        }
        if (this.j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, m);
        }
        if (isDuplicateParentStateEnabled()) {
            if (isPressed()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, FrameLayout.PRESSED_STATE_SET);
            }
            if (isHovered()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, n);
            }
            if (isEnabled()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, FrameLayout.ENABLED_STATE_SET);
            }
            if (isFocused()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, FrameLayout.FOCUSED_STATE_SET);
            }
            if (isSelected()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, FrameLayout.SELECTED_STATE_SET);
            }
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.i);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        z42 z42Var = this.g;
        accessibilityNodeInfo.setCheckable(z42Var != null && z42Var.t);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.i);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.g.e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.h) {
            z42 z42Var = this.g;
            if (!z42Var.s) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                z42Var.s = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i) {
        this.g.c.s(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        z42 z42Var = this.g;
        z42Var.c.r(z42Var.a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        j52 j52Var = this.g.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        j52Var.s(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.g.t = z;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.i != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.g.g(drawable);
    }

    public void setCheckedIconGravity(int i) {
        z42 z42Var = this.g;
        if (z42Var.h != i) {
            z42Var.h = i;
            x42 x42Var = z42Var.a;
            z42Var.e(x42Var.getMeasuredWidth(), x42Var.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i) {
        this.g.f = i;
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.g.f = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconResource(int i) {
        this.g.g(rx.y(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.g.g = i;
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.g.g = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        z42 z42Var = this.g;
        z42Var.m = colorStateList;
        Drawable drawable = z42Var.k;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        z42 z42Var = this.g;
        if (z42Var != null) {
            z42Var.k();
        }
    }

    public void setDragged(boolean z) {
        if (this.j != z) {
            this.j = z;
            refreshDrawableState();
            d();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.g.m();
    }

    public void setOnCheckedChangeListener(w42 w42Var) {
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        z42 z42Var = this.g;
        z42Var.m();
        z42Var.l();
    }

    public void setProgress(float f) {
        z42 z42Var = this.g;
        z42Var.c.t(f);
        j52 j52Var = z42Var.d;
        if (j52Var != null) {
            j52Var.t(f);
        }
        j52 j52Var2 = z42Var.r;
        if (j52Var2 != null) {
            j52Var2.t(f);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        z42 z42Var = this.g;
        z42Var.e = f;
        z42Var.h(z42Var.n.d().a(f));
        z42Var.j.invalidateSelf();
        if (z42Var.i() || (z42Var.a.getPreventCornerOverlap() && !z42Var.c.p())) {
            z42Var.l();
        }
        if (z42Var.i()) {
            z42Var.m();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        z42 z42Var = this.g;
        z42Var.l = colorStateList;
        RippleDrawable rippleDrawable = z42Var.p;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i) {
        ColorStateList colorStateListO = yi1.o(getContext(), i);
        z42 z42Var = this.g;
        z42Var.l = colorStateListO;
        RippleDrawable rippleDrawable = z42Var.p;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListO);
        }
    }

    @Override // defpackage.pj3
    public void setShapeAppearanceModel(oi3 oi3Var) {
        setClipToOutline(oi3Var.i(getBoundsAsRectF()));
        this.g.h(oi3Var);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        z42 z42Var = this.g;
        if (z42Var.o != colorStateList) {
            z42Var.o = colorStateList;
            j52 j52Var = z42Var.d;
            j52Var.z(z42Var.i);
            j52Var.x(colorStateList);
        }
        invalidate();
    }

    public void setStrokeWidth(int i) {
        z42 z42Var = this.g;
        if (i != z42Var.i) {
            z42Var.i = i;
            j52 j52Var = z42Var.d;
            ColorStateList colorStateList = z42Var.o;
            j52Var.z(i);
            j52Var.x(colorStateList);
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        z42 z42Var = this.g;
        z42Var.m();
        z42Var.l();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        z42 z42Var = this.g;
        if (z42Var != null && z42Var.t && isEnabled()) {
            this.i = !this.i;
            refreshDrawableState();
            d();
            z42Var.f(this.i, true);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.g.c.s(colorStateList);
    }

    public void setStrokeColor(int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }
}
