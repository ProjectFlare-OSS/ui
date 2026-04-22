package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import defpackage.a30;
import defpackage.bt;
import defpackage.by3;
import defpackage.d52;
import defpackage.e52;
import defpackage.gv;
import defpackage.h83;
import defpackage.jw;
import defpackage.k85;
import defpackage.ki4;
import defpackage.ma2;
import defpackage.mk5;
import defpackage.oi3;
import defpackage.pj3;
import defpackage.qg0;
import defpackage.rx;
import defpackage.s94;
import defpackage.sx3;
import defpackage.u3;
import defpackage.vk5;
import defpackage.w20;
import defpackage.x20;
import defpackage.y20;
import defpackage.yi1;
import defpackage.yv;
import defpackage.yx3;
import defpackage.z20;
import defpackage.zz2;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements z20, pj3, e52 {
    public static final Rect x = new Rect();
    public static final int[] y = {R.attr.state_selected};
    public static final int[] z = {R.attr.state_checkable};
    public a30 e;
    public InsetDrawable f;
    public RippleDrawable g;
    public View.OnClickListener h;
    public CompoundButton.OnCheckedChangeListener i;
    public d52 j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public CharSequence r;
    public final y20 s;
    public boolean t;
    public final Rect u;
    public final RectF v;
    public final w20 w;

    public Chip(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        super(qg0.S(context, attributeSet, i, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, i);
        this.u = new Rect();
        this.v = new RectF();
        int i2 = 0;
        this.w = new w20(i2, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                ki4.t("Please set left drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                ki4.t("Please set start drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                ki4.t("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                ki4.t("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                ki4.t("Chip does not support multi-line text");
                throw null;
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        a30 a30Var = new a30(context2, attributeSet, i);
        Context context3 = a30Var.o0;
        int[] iArr = zz2.f;
        TypedArray typedArrayW = jw.w(context3, attributeSet, iArr, i, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        a30Var.O0 = typedArrayW.hasValue(39);
        Context context4 = a30Var.o0;
        ColorStateList colorStateListH = mk5.H(context4, typedArrayW, 25);
        if (a30Var.H != colorStateListH) {
            a30Var.H = colorStateListH;
            a30Var.onStateChange(a30Var.getState());
        }
        ColorStateList colorStateListH2 = mk5.H(context4, typedArrayW, 12);
        if (a30Var.I != colorStateListH2) {
            a30Var.I = colorStateListH2;
            a30Var.onStateChange(a30Var.getState());
        }
        float dimension = typedArrayW.getDimension(20, 0.0f);
        if (a30Var.J != dimension) {
            a30Var.J = dimension;
            a30Var.invalidateSelf();
            a30Var.L();
        }
        if (typedArrayW.hasValue(13)) {
            a30Var.R(typedArrayW.getDimension(13, 0.0f));
        }
        a30Var.W(mk5.H(context4, typedArrayW, 23));
        a30Var.X(typedArrayW.getDimension(24, 0.0f));
        a30Var.h0(mk5.H(context4, typedArrayW, 38));
        String text = typedArrayW.getText(5);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(a30Var.O, text);
        by3 by3Var = a30Var.u0;
        if (!zEquals) {
            a30Var.O = text;
            by3Var.e = true;
            a30Var.invalidateSelf();
            a30Var.L();
        }
        sx3 sx3Var = (!typedArrayW.hasValue(0) || (resourceId = typedArrayW.getResourceId(0, 0)) == 0) ? null : new sx3(context4, resourceId);
        sx3Var.l = typedArrayW.getDimension(1, sx3Var.l);
        if (Build.VERSION.SDK_INT >= 26) {
            int i3 = typedArrayW.hasValue(34) ? 34 : 7;
            if (typedArrayW.hasValue(i3)) {
                sx3Var.c = typedArrayW.getString(i3);
            }
        }
        by3Var.c(sx3Var, context4);
        int i4 = typedArrayW.getInt(3, 0);
        if (i4 == 1) {
            a30Var.L0 = TextUtils.TruncateAt.START;
        } else if (i4 == 2) {
            a30Var.L0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i4 == 3) {
            a30Var.L0 = TextUtils.TruncateAt.END;
        }
        a30Var.V(typedArrayW.getBoolean(19, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            a30Var.V(typedArrayW.getBoolean(16, false));
        }
        a30Var.S(mk5.I(context4, typedArrayW, 15));
        if (typedArrayW.hasValue(18)) {
            a30Var.U(mk5.H(context4, typedArrayW, 18));
        }
        a30Var.T(typedArrayW.getDimension(17, -1.0f));
        a30Var.e0(typedArrayW.getBoolean(32, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            a30Var.e0(typedArrayW.getBoolean(27, false));
        }
        a30Var.Y(mk5.I(context4, typedArrayW, 26));
        a30Var.d0(mk5.H(context4, typedArrayW, 31));
        a30Var.a0(typedArrayW.getDimension(29, 0.0f));
        a30Var.N(typedArrayW.getBoolean(6, false));
        a30Var.Q(typedArrayW.getBoolean(11, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            a30Var.Q(typedArrayW.getBoolean(9, false));
        }
        a30Var.O(mk5.I(context4, typedArrayW, 8));
        if (typedArrayW.hasValue(10)) {
            a30Var.P(mk5.H(context4, typedArrayW, 10));
        }
        a30Var.e0 = ma2.a(context4, typedArrayW, 41);
        a30Var.f0 = ma2.a(context4, typedArrayW, 35);
        float dimension2 = typedArrayW.getDimension(22, 0.0f);
        if (a30Var.g0 != dimension2) {
            a30Var.g0 = dimension2;
            a30Var.invalidateSelf();
            a30Var.L();
        }
        a30Var.g0(typedArrayW.getDimension(37, 0.0f));
        a30Var.f0(typedArrayW.getDimension(36, 0.0f));
        float dimension3 = typedArrayW.getDimension(43, 0.0f);
        if (a30Var.j0 != dimension3) {
            a30Var.j0 = dimension3;
            a30Var.invalidateSelf();
            a30Var.L();
        }
        float dimension4 = typedArrayW.getDimension(42, 0.0f);
        if (a30Var.k0 != dimension4) {
            a30Var.k0 = dimension4;
            a30Var.invalidateSelf();
            a30Var.L();
        }
        a30Var.b0(typedArrayW.getDimension(30, 0.0f));
        a30Var.Z(typedArrayW.getDimension(28, 0.0f));
        float dimension5 = typedArrayW.getDimension(14, 0.0f);
        if (a30Var.n0 != dimension5) {
            a30Var.n0 = dimension5;
            a30Var.invalidateSelf();
            a30Var.L();
        }
        a30Var.N0 = typedArrayW.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayW.recycle();
        jw.g(context2, attributeSet, i, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_Chip_Action);
        jw.i(context2, attributeSet, iArr, i, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_Chip_Action);
        this.o = typedArrayObtainStyledAttributes.getBoolean(33, false);
        this.q = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(21, k85.B(context2)));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(a30Var);
        a30Var.r(getElevation());
        jw.g(context2, attributeSet, i, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_Chip_Action);
        jw.i(context2, attributeSet, iArr, i, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, i, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(39);
        typedArrayObtainStyledAttributes2.recycle();
        this.s = new y20(this, this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new x20(this, i2));
        }
        setChecked(this.k);
        setText(a30Var.O);
        setEllipsize(a30Var.L0);
        h();
        if (!this.e.M0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.o) {
            setMinHeight(this.q);
        }
        this.p = getLayoutDirection();
        super.setOnCheckedChangeListener(new yv(2, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.v;
        rectF.setEmpty();
        if (d() && this.h != null) {
            a30 a30Var = this.e;
            Rect bounds = a30Var.getBounds();
            rectF.setEmpty();
            if (a30Var.k0()) {
                float f = a30Var.n0 + a30Var.m0 + a30Var.Y + a30Var.l0 + a30Var.k0;
                if (a30Var.getLayoutDirection() == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.u;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    private sx3 getTextAppearance() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.u0.g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z2) {
        if (this.m != z2) {
            this.m = z2;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z2) {
        if (this.l != z2) {
            this.l = z2;
            refreshDrawableState();
        }
    }

    public final void c(int i) {
        this.q = i;
        if (!this.o) {
            InsetDrawable insetDrawable = this.f;
            if (insetDrawable == null) {
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i - ((int) this.e.J));
        int iMax2 = Math.max(0, i - this.e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f;
            if (insetDrawable2 == null) {
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.f != null) {
            Rect rect = new Rect();
            this.f.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                f();
                return;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.f = new InsetDrawable((Drawable) this.e, i2, i3, i2, i3);
        f();
    }

    public final boolean d() {
        a30 a30Var = this.e;
        if (a30Var == null) {
            return false;
        }
        Drawable drawable = a30Var.V;
        if (drawable == null) {
            drawable = null;
        }
        return drawable != null;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return !this.t ? super.dispatchHoverEvent(motionEvent) : this.s.m(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r10) {
        /*
            r9 = this;
            boolean r0 = r9.t
            if (r0 != 0) goto L9
            boolean r9 = super.dispatchKeyEvent(r10)
            return r9
        L9:
            y20 r0 = r9.s
            r0.getClass()
            int r1 = r10.getAction()
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1
            r4 = 0
            if (r1 == r3) goto L84
            int r1 = r10.getKeyCode()
            r5 = 61
            r6 = 0
            if (r1 == r5) goto L6e
            r5 = 66
            if (r1 == r5) goto L57
            switch(r1) {
                case 19: goto L29;
                case 20: goto L29;
                case 21: goto L29;
                case 22: goto L29;
                case 23: goto L57;
                default: goto L28;
            }
        L28:
            goto L84
        L29:
            boolean r7 = r10.hasNoModifiers()
            if (r7 == 0) goto L84
            r7 = 19
            if (r1 == r7) goto L41
            r7 = 21
            if (r1 == r7) goto L3e
            r7 = 22
            if (r1 == r7) goto L43
            r5 = 130(0x82, float:1.82E-43)
            goto L43
        L3e:
            r5 = 17
            goto L43
        L41:
            r5 = 33
        L43:
            int r1 = r10.getRepeatCount()
            int r1 = r1 + r3
            r7 = r4
        L49:
            if (r4 >= r1) goto L55
            boolean r8 = r0.q(r5, r6)
            if (r8 == 0) goto L55
            int r4 = r4 + 1
            r7 = r3
            goto L49
        L55:
            r4 = r7
            goto L84
        L57:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L84
            int r1 = r10.getRepeatCount()
            if (r1 != 0) goto L84
            int r1 = r0.l
            if (r1 == r2) goto L6c
            r4 = 16
            r0.s(r1, r4, r6)
        L6c:
            r4 = r3
            goto L84
        L6e:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L7a
            r1 = 2
            boolean r4 = r0.q(r1, r6)
            goto L84
        L7a:
            boolean r1 = r10.hasModifiers(r3)
            if (r1 == 0) goto L84
            boolean r4 = r0.q(r3, r6)
        L84:
            if (r4 == 0) goto L8b
            int r0 = r0.l
            if (r0 == r2) goto L8b
            return r3
        L8b:
            boolean r9 = super.dispatchKeyEvent(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        a30 a30Var = this.e;
        boolean zC0 = false;
        int i = 0;
        zC0 = false;
        if (a30Var != null && a30.K(a30Var.V)) {
            a30 a30Var2 = this.e;
            ?? IsEnabled = isEnabled();
            int i2 = IsEnabled;
            if (this.n) {
                i2 = IsEnabled + 1;
            }
            int i3 = i2;
            if (this.m) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.l) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            }
            if (this.n) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.m) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.l) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            zC0 = a30Var2.c0(iArr);
        }
        if (zC0) {
            invalidate();
        }
    }

    public final void e() {
        a30 a30Var;
        if (!d() || (a30Var = this.e) == null || !a30Var.U || this.h == null) {
            s94.n(this, null);
            this.t = false;
        } else {
            s94.n(this, this.s);
            this.t = true;
        }
    }

    public final void f() {
        this.g = new RippleDrawable(h83.b(this.e.N), getBackgroundDrawable(), null);
        this.e.getClass();
        setBackground(this.g);
        g();
    }

    public final void g() {
        a30 a30Var;
        if (TextUtils.isEmpty(getText()) || (a30Var = this.e) == null) {
            return;
        }
        int iH = (int) (a30Var.H() + a30Var.n0 + a30Var.k0);
        a30 a30Var2 = this.e;
        int iG = (int) (a30Var2.G() + a30Var2.g0 + a30Var2.j0);
        if (this.f != null) {
            Rect rect = new Rect();
            this.f.getPadding(rect);
            iG += rect.left;
            iH += rect.right;
        }
        setPaddingRelative(iG, getPaddingTop(), iH, getPaddingBottom());
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.r)) {
            return this.r;
        }
        a30 a30Var = this.e;
        if (a30Var == null || !a30Var.a0) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).h.b) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f;
        return insetDrawable == null ? this.e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.c0;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.d0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.I;
        }
        return null;
    }

    public float getChipCornerRadius() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return Math.max(0.0f, a30Var.I());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.e;
    }

    public float getChipEndPadding() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.n0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        a30 a30Var = this.e;
        if (a30Var == null || (drawable = a30Var.Q) == null) {
            return null;
        }
        return drawable;
    }

    public float getChipIconSize() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.S;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.R;
        }
        return null;
    }

    public float getChipMinHeight() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.J;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.g0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.L;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.M;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        a30 a30Var = this.e;
        if (a30Var == null || (drawable = a30Var.V) == null) {
            return null;
        }
        return drawable;
    }

    public CharSequence getCloseIconContentDescription() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.Z;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.m0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.Y;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.l0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.X;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.L0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.t) {
            y20 y20Var = this.s;
            if (y20Var.l == 1 || y20Var.k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        a30 a30Var = this.e;
        if (a30Var == null) {
            return super.getFontVariationSettings();
        }
        sx3 sx3Var = a30Var.u0.g;
        if (sx3Var == null || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        return sx3Var.c;
    }

    public ma2 getHideMotionSpec() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.f0;
        }
        return null;
    }

    public float getIconEndPadding() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.i0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.h0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.N;
        }
        return null;
    }

    public oi3 getShapeAppearanceModel() {
        return this.e.j();
    }

    public ma2 getShowMotionSpec() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.e0;
        }
        return null;
    }

    public float getTextEndPadding() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.k0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        a30 a30Var = this.e;
        if (a30Var != null) {
            return a30Var.j0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        a30 a30Var = this.e;
        if (a30Var != null) {
            paint.drawableState = a30Var.getState();
        }
        sx3 textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.d(getContext(), paint, this.w);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        vk5.C(this, this.e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, y);
        }
        a30 a30Var = this.e;
        if (a30Var != null && a30Var.a0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, z);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z2, int i, Rect rect) {
        super.onFocusChanged(z2, i, rect);
        if (this.t) {
            y20 y20Var = this.s;
            int i2 = y20Var.l;
            if (i2 != Integer.MIN_VALUE) {
                y20Var.j(i2);
            }
            if (z2) {
                y20Var.q(i, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        a30 a30Var = this.e;
        accessibilityNodeInfo.setCheckable(a30Var != null && a30Var.a0);
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (chipGroup.c) {
                i = 0;
                for (int i2 = 0; i2 < chipGroup.getChildCount(); i2++) {
                    View childAt = chipGroup.getChildAt(i2);
                    if ((childAt instanceof Chip) && chipGroup.getChildAt(i2).getVisibility() == 0) {
                        if (((Chip) childAt) == this) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                i = -1;
            } else {
                i = -1;
            }
            Object tag = getTag(com.tombayley.volumepanel.R.id.row_index_key);
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) u3.b(isChecked(), tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i, 1).a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.p != i) {
            this.p = i;
            g();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L4a
            if (r0 == r2) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L45
            goto L50
        L21:
            boolean r0 = r5.l
            if (r0 == 0) goto L50
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r3)
        L2a:
            r0 = r2
            goto L51
        L2c:
            boolean r0 = r5.l
            if (r0 == 0) goto L45
            r5.playSoundEffect(r3)
            android.view.View$OnClickListener r0 = r5.h
            if (r0 == 0) goto L3a
            r0.onClick(r5)
        L3a:
            boolean r0 = r5.t
            if (r0 == 0) goto L43
            y20 r0 = r5.s
            r0.x(r2, r2)
        L43:
            r0 = r2
            goto L46
        L45:
            r0 = r3
        L46:
            r5.setCloseIconPressed(r3)
            goto L51
        L4a:
            if (r1 == 0) goto L50
            r5.setCloseIconPressed(r2)
            goto L2a
        L50:
            r0 = r3
        L51:
            if (r0 != 0) goto L5b
            boolean r5 = super.onTouchEvent(r6)
            if (r5 == 0) goto L5a
            goto L5b
        L5a:
            return r3
        L5b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.r = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z2) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.N(z2);
        }
    }

    public void setCheckableResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.N(a30Var.o0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        a30 a30Var = this.e;
        if (a30Var == null) {
            this.k = z2;
        } else if (a30Var.a0) {
            super.setChecked(z2);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.O(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z2) {
        setCheckedIconVisible(z2);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.O(rx.y(a30Var.o0, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.P(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.P(yi1.o(a30Var.o0, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.Q(a30Var.o0.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        a30 a30Var = this.e;
        if (a30Var == null || a30Var.I == colorStateList) {
            return;
        }
        a30Var.I = colorStateList;
        a30Var.onStateChange(a30Var.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        ColorStateList colorStateListO;
        a30 a30Var = this.e;
        if (a30Var == null || a30Var.I == (colorStateListO = yi1.o(a30Var.o0, i))) {
            return;
        }
        a30Var.I = colorStateListO;
        a30Var.onStateChange(a30Var.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.R(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.R(a30Var.o0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(a30 a30Var) {
        a30 a30Var2 = this.e;
        if (a30Var2 != a30Var) {
            if (a30Var2 != null) {
                a30Var2.K0 = new WeakReference(null);
            }
            this.e = a30Var;
            a30Var.M0 = false;
            a30Var.K0 = new WeakReference(this);
            c(this.q);
        }
    }

    public void setChipEndPadding(float f) {
        a30 a30Var = this.e;
        if (a30Var == null || a30Var.n0 == f) {
            return;
        }
        a30Var.n0 = f;
        a30Var.invalidateSelf();
        a30Var.L();
    }

    public void setChipEndPaddingResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            float dimension = a30Var.o0.getResources().getDimension(i);
            if (a30Var.n0 != dimension) {
                a30Var.n0 = dimension;
                a30Var.invalidateSelf();
                a30Var.L();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.S(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z2) {
        setChipIconVisible(z2);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.S(rx.y(a30Var.o0, i));
        }
    }

    public void setChipIconSize(float f) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.T(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.T(a30Var.o0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.U(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.U(yi1.o(a30Var.o0, i));
        }
    }

    public void setChipIconVisible(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.V(a30Var.o0.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f) {
        a30 a30Var = this.e;
        if (a30Var == null || a30Var.J == f) {
            return;
        }
        a30Var.J = f;
        a30Var.invalidateSelf();
        a30Var.L();
    }

    public void setChipMinHeightResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            float dimension = a30Var.o0.getResources().getDimension(i);
            if (a30Var.J != dimension) {
                a30Var.J = dimension;
                a30Var.invalidateSelf();
                a30Var.L();
            }
        }
    }

    public void setChipStartPadding(float f) {
        a30 a30Var = this.e;
        if (a30Var == null || a30Var.g0 == f) {
            return;
        }
        a30Var.g0 = f;
        a30Var.invalidateSelf();
        a30Var.L();
    }

    public void setChipStartPaddingResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            float dimension = a30Var.o0.getResources().getDimension(i);
            if (a30Var.g0 != dimension) {
                a30Var.g0 = dimension;
                a30Var.invalidateSelf();
                a30Var.L();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.W(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.W(yi1.o(a30Var.o0, i));
        }
    }

    public void setChipStrokeWidth(float f) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.X(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.X(a30Var.o0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.Y(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        a30 a30Var = this.e;
        if (a30Var == null || a30Var.Z == charSequence) {
            return;
        }
        String str = bt.b;
        bt btVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? bt.e : bt.d;
        btVar.getClass();
        gv gvVar = yx3.a;
        a30Var.Z = btVar.c(charSequence);
        a30Var.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z2) {
        setCloseIconVisible(z2);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.Z(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.Z(a30Var.o0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.Y(rx.y(a30Var.o0, i));
        }
        e();
    }

    public void setCloseIconSize(float f) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.a0(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.a0(a30Var.o0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.b0(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.b0(a30Var.o0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.d0(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.d0(yi1.o(a30Var.o0, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            ki4.t("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            ki4.t("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            ki4.t("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            ki4.t("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            ki4.t("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            ki4.t("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            ki4.t("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            ki4.t("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.r(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            ki4.t("Text within a chip are not allowed to scroll.");
            return;
        }
        super.setEllipsize(truncateAt);
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.L0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z2) {
        this.o = z2;
        c(this.q);
    }

    @Override // android.widget.TextView
    public final boolean setFontVariationSettings(String str) {
        super.setFontVariationSettings(str);
        a30 a30Var = this.e;
        if (a30Var == null) {
            return false;
        }
        sx3 sx3Var = a30Var.u0.g;
        if (sx3Var != null && Build.VERSION.SDK_INT >= 26) {
            sx3Var.c = str;
        }
        h();
        return true;
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(ma2 ma2Var) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.f0 = ma2Var;
        }
    }

    public void setHideMotionSpecResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.f0 = ma2.b(a30Var.o0, i);
        }
    }

    public void setIconEndPadding(float f) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.f0(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.f0(a30Var.o0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.g0(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.g0(a30Var.o0.getResources().getDimension(i));
        }
    }

    @Override // defpackage.e52
    public void setInternalOnCheckedChangeListener(d52 d52Var) {
        this.j = d52Var;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.e == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i <= 1) {
            super.setLines(i);
        } else {
            ki4.t("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i <= 1) {
            super.setMaxLines(i);
        } else {
            ki4.t("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.N0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i <= 1) {
            super.setMinLines(i);
        } else {
            ki4.t("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.h = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.h0(colorStateList);
        }
        this.e.getClass();
        f();
    }

    public void setRippleColorResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.h0(yi1.o(a30Var.o0, i));
            this.e.getClass();
            f();
        }
    }

    @Override // defpackage.pj3
    public void setShapeAppearanceModel(oi3 oi3Var) {
        this.e.setShapeAppearanceModel(oi3Var);
    }

    public void setShowMotionSpec(ma2 ma2Var) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.e0 = ma2Var;
        }
    }

    public void setShowMotionSpecResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.e0 = ma2.b(a30Var.o0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z2) {
        if (z2) {
            super.setSingleLine(z2);
        } else {
            ki4.t("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        a30 a30Var = this.e;
        if (a30Var == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(a30Var.M0 ? null : charSequence, bufferType);
        a30 a30Var2 = this.e;
        if (a30Var2 == null || TextUtils.equals(a30Var2.O, charSequence)) {
            return;
        }
        a30Var2.O = charSequence;
        a30Var2.u0.e = true;
        a30Var2.invalidateSelf();
        a30Var2.L();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        a30 a30Var = this.e;
        if (a30Var != null) {
            Context context2 = a30Var.o0;
            a30Var.u0.c(new sx3(context2, i), context2);
        }
        h();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        a30 a30Var = this.e;
        if (a30Var == null || a30Var.k0 == f) {
            return;
        }
        a30Var.k0 = f;
        a30Var.invalidateSelf();
        a30Var.L();
    }

    public void setTextEndPaddingResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            float dimension = a30Var.o0.getResources().getDimension(i);
            if (a30Var.k0 != dimension) {
                a30Var.k0 = dimension;
                a30Var.invalidateSelf();
                a30Var.L();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        a30 a30Var = this.e;
        if (a30Var != null) {
            float fApplyDimension = TypedValue.applyDimension(i, f, getResources().getDisplayMetrics());
            by3 by3Var = a30Var.u0;
            sx3 sx3Var = by3Var.g;
            if (sx3Var != null) {
                sx3Var.l = fApplyDimension;
                by3Var.a.setTextSize(fApplyDimension);
                a30Var.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f) {
        a30 a30Var = this.e;
        if (a30Var == null || a30Var.j0 == f) {
            return;
        }
        a30Var.j0 = f;
        a30Var.invalidateSelf();
        a30Var.L();
    }

    public void setTextStartPaddingResource(int i) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            float dimension = a30Var.o0.getResources().getDimension(i);
            if (a30Var.j0 != dimension) {
                a30Var.j0 = dimension;
                a30Var.invalidateSelf();
                a30Var.L();
            }
        }
    }

    public void setCloseIconVisible(boolean z2) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.e0(z2);
        }
        e();
    }

    public void setCheckedIconVisible(boolean z2) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.Q(z2);
        }
    }

    public void setChipIconVisible(boolean z2) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.V(z2);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            ki4.t("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            ki4.t("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            ki4.t("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            ki4.t("Please set right drawable using R.attr#closeIcon.");
        }
    }

    public void setTextAppearance(sx3 sx3Var) {
        a30 a30Var = this.e;
        if (a30Var != null) {
            a30Var.u0.c(sx3Var, a30Var.o0);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        a30 a30Var = this.e;
        if (a30Var != null) {
            Context context = a30Var.o0;
            a30Var.u0.c(new sx3(context, i), context);
        }
        h();
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tombayley.volumepanel.R.attr.chipStyle);
    }

    public Chip(Context context) {
        this(context, null);
    }
}
