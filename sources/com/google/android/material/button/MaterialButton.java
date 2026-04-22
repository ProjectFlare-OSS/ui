package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import defpackage.cr3;
import defpackage.d5;
import defpackage.er3;
import defpackage.g7;
import defpackage.h83;
import defpackage.j52;
import defpackage.jw;
import defpackage.m42;
import defpackage.ma;
import defpackage.mk5;
import defpackage.n42;
import defpackage.ni3;
import defpackage.nl1;
import defpackage.o42;
import defpackage.oi3;
import defpackage.p42;
import defpackage.pj3;
import defpackage.pk4;
import defpackage.q42;
import defpackage.qg0;
import defpackage.rx;
import defpackage.s42;
import defpackage.so1;
import defpackage.t42;
import defpackage.u42;
import defpackage.vk5;
import defpackage.vp3;
import defpackage.xp3;
import defpackage.xw;
import defpackage.yi1;
import defpackage.z34;
import defpackage.zz2;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, pj3 {
    public static final int[] N = {R.attr.state_checkable};
    public static final int[] O = {R.attr.state_checked};
    public static final n42 P = new n42();
    public int A;
    public int B;
    public LinearLayout.LayoutParams C;
    public boolean D;
    public int E;
    public boolean F;
    public int G;
    public er3 H;
    public int I;
    public q42 J;
    public float K;
    public float L;
    public vp3 M;
    public final u42 d;
    public final LinkedHashSet e;
    public o42 f;
    public PorterDuff.Mode g;
    public ColorStateList h;
    public Drawable i;
    public PorterDuff.Mode j;
    public ColorStateList k;
    public Drawable l;
    public boolean m;
    public String n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public boolean v;
    public int w;
    public int x;
    public int y;
    public float z;

    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        super(qg0.R(i, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_Button, context, attributeSet, new int[]{com.tombayley.volumepanel.R.attr.materialSizeOverlay}), attributeSet, i);
        this.e = new LinkedHashSet();
        this.u = false;
        this.v = false;
        this.y = Integer.MIN_VALUE;
        this.z = -2.1474836E9f;
        this.A = Integer.MIN_VALUE;
        this.B = Integer.MIN_VALUE;
        this.G = Integer.MIN_VALUE;
        this.J = q42.d;
        Context context2 = getContext();
        TypedArray typedArrayW = jw.w(context2, attributeSet, zz2.p, i, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.r = typedArrayW.getDimensionPixelSize(13, 0);
        int i2 = typedArrayW.getInt(16, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.g = z34.I(i2, mode);
        this.h = mk5.H(getContext(), typedArrayW, 15);
        this.i = mk5.I(getContext(), typedArrayW, 11);
        this.w = typedArrayW.getInteger(12, 1);
        this.o = typedArrayW.getDimensionPixelSize(14, 0);
        this.j = z34.I(typedArrayW.getInt(22, -1), mode);
        this.k = mk5.H(getContext(), typedArrayW, 21);
        this.x = typedArrayW.getInteger(20, 3);
        Drawable drawableI = mk5.I(getContext(), typedArrayW, 19);
        this.l = drawableI;
        this.m = drawableI == null;
        ni3 ni3VarG = cr3.g(context2, typedArrayW, 23);
        ni3VarG = ni3VarG == null ? oi3.g(context2, attributeSet, i, com.tombayley.volumepanel.R.style.Widget_MaterialComponents_Button).a() : ni3VarG;
        boolean z = typedArrayW.getBoolean(17, false);
        u42 u42Var = new u42(this, ni3VarG);
        this.d = u42Var;
        u42Var.e = typedArrayW.getDimensionPixelOffset(2, 0);
        u42Var.f = typedArrayW.getDimensionPixelOffset(3, 0);
        u42Var.g = typedArrayW.getDimensionPixelOffset(4, 0);
        u42Var.h = typedArrayW.getDimensionPixelOffset(5, 0);
        if (typedArrayW.hasValue(9)) {
            int dimensionPixelSize = typedArrayW.getDimensionPixelSize(9, -1);
            u42Var.i = dimensionPixelSize;
            u42Var.b = u42Var.b.a(dimensionPixelSize);
            u42Var.d();
            u42Var.r = true;
        }
        u42Var.j = typedArrayW.getDimensionPixelSize(26, 0);
        u42Var.k = z34.I(typedArrayW.getInt(8, -1), mode);
        u42Var.l = mk5.H(getContext(), typedArrayW, 7);
        u42Var.m = mk5.H(getContext(), typedArrayW, 25);
        u42Var.n = mk5.H(getContext(), typedArrayW, 18);
        u42Var.s = typedArrayW.getBoolean(6, false);
        u42Var.v = typedArrayW.getDimensionPixelSize(10, 0);
        u42Var.t = typedArrayW.getBoolean(27, true);
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayW.hasValue(0)) {
            u42Var.q = true;
            setSupportBackgroundTintList(u42Var.l);
            setSupportBackgroundTintMode(u42Var.k);
        } else {
            u42Var.c();
        }
        setPaddingRelative(paddingStart + u42Var.e, paddingTop + u42Var.g, paddingEnd + u42Var.f, paddingBottom + u42Var.h);
        setCheckedInternal(typedArrayW.getBoolean(1, false));
        if (ni3VarG instanceof cr3) {
            u42Var.c = nl1.L(getContext());
            if (u42Var.b instanceof cr3) {
                u42Var.d();
            }
        }
        setOpticalCenterEnabled(z);
        typedArrayW.recycle();
        setCompoundDrawablePadding(this.r);
        t(this.i != null);
        w(this.l != null);
    }

    public static /* synthetic */ void a(MaterialButton materialButton) {
        materialButton.E = materialButton.getOpticalCenterShift();
        materialButton.v();
        materialButton.invalidate();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayedWidthIncrease() {
        return this.K;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getOpticalCenterShift() {
        j52 j52VarA;
        if (this.D && this.F && (j52VarA = this.d.a(false)) != null) {
            return (int) (j52VarA.i() * 0.11f);
        }
        return 0;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    private void setCheckedInternal(boolean z) {
        if (!j() || this.u == z) {
            return;
        }
        this.u = z;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z2 = this.u;
            if (!materialButtonToggleGroup.n) {
                materialButtonToggleGroup.l(getId(), z2);
            }
        }
        if (this.v) {
            return;
        }
        this.v = true;
        Iterator it = this.e.iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
        this.v = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayedWidthIncrease(float f) {
        if (this.K != f) {
            this.K = f;
            v();
            invalidate();
            if (getParent() instanceof t42) {
                t42 t42Var = (t42) getParent();
                int i = (int) this.K;
                int iIndexOfChild = t42Var.indexOfChild(this);
                if (iIndexOfChild < 0) {
                    return;
                }
                MaterialButton materialButtonH = t42Var.h(iIndexOfChild);
                MaterialButton materialButtonG = t42Var.g(iIndexOfChild);
                if (materialButtonH == null && materialButtonG == null) {
                    return;
                }
                if (materialButtonH == null) {
                    materialButtonG.setDisplayedWidthDecrease(i);
                }
                if (materialButtonG == null) {
                    materialButtonH.setDisplayedWidthDecrease(i);
                }
                if (materialButtonH == null || materialButtonG == null) {
                    return;
                }
                materialButtonH.setDisplayedWidthDecrease(i / 2);
                materialButtonG.setDisplayedWidthDecrease((i + 1) / 2);
            }
        }
    }

    public final boolean d() {
        if (l() && o()) {
            return true;
        }
        if (k() && n()) {
            return true;
        }
        return m() && p();
    }

    public final boolean e(int i) {
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        return i == 1 || i == 3 || (i == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE);
    }

    public final int f(int i, int i2) {
        int intrinsicWidth;
        int intrinsicWidth2;
        Drawable drawable = this.i;
        if (drawable != null) {
            intrinsicWidth = this.o;
            if (intrinsicWidth == 0) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
        } else {
            intrinsicWidth = 0;
        }
        Drawable drawable2 = this.l;
        if (drawable2 != null) {
            intrinsicWidth2 = this.o;
            if (intrinsicWidth2 == 0) {
                intrinsicWidth2 = drawable2.getIntrinsicWidth();
            }
        } else {
            intrinsicWidth2 = 0;
        }
        int textLayoutWidth = (((((i - getTextLayoutWidth()) - getPaddingEnd()) - intrinsicWidth) - intrinsicWidth2) - this.r) - getPaddingStart();
        if (getActualTextAlignment() == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        return (getLayoutDirection() == 1) != (i2 == 4) ? -textLayoutWidth : textLayoutWidth;
    }

    public final int g(int i, int i2) {
        return Math.max(0, (((((i - getTextHeight()) - getPaddingTop()) - i2) - this.r) - getPaddingBottom()) / 2);
    }

    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.n)) {
            return (j() ? CompoundButton.class : Button.class).getName();
        }
        return this.n;
    }

    public int getAllowedWidthDecrease() {
        return this.G;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (q()) {
            return this.d.i;
        }
        return 0;
    }

    public xp3 getCornerSpringForce() {
        return this.d.c;
    }

    public Drawable getIcon() {
        return this.i;
    }

    public int getIconGravity() {
        return this.w;
    }

    public int getIconPadding() {
        return this.r;
    }

    public int getIconSize() {
        return this.o;
    }

    public ColorStateList getIconTint() {
        return this.h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.g;
    }

    public int getInsetBottom() {
        return this.d.h;
    }

    public int getInsetTop() {
        return this.d.g;
    }

    public ColorStateList getRippleColor() {
        if (q()) {
            return this.d.n;
        }
        return null;
    }

    public Drawable getSecondaryIcon() {
        return this.l;
    }

    public int getSecondaryIconGravity() {
        return this.x;
    }

    public ColorStateList getSecondaryIconTint() {
        return this.k;
    }

    public PorterDuff.Mode getSecondaryIconTintMode() {
        return this.j;
    }

    public ni3 getShapeAppearance() {
        if (q()) {
            return this.d.b;
        }
        xw.p("Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.");
        return null;
    }

    public oi3 getShapeAppearanceModel() {
        if (q()) {
            return this.d.b.d();
        }
        xw.p("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (q()) {
            return this.d.m;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (q()) {
            return this.d.j;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return q() ? this.d.l : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return q() ? this.d.k : super.getSupportBackgroundTintMode();
    }

    public final Drawable h(int i) {
        if (i == 0) {
            if (this.l == null || !o()) {
                return null;
            }
            return this.l;
        }
        if (i == 1) {
            if (this.l == null || !p()) {
                return null;
            }
            return this.l;
        }
        if (i == 2 && this.l != null && n()) {
            return this.l;
        }
        return null;
    }

    public final Drawable i(int i) {
        if (i == 0) {
            if (this.i == null || !l()) {
                return null;
            }
            return this.i;
        }
        if (i == 1) {
            if (this.i == null || !k()) {
                return null;
            }
            return this.i;
        }
        if (i == 2 && this.i != null && k()) {
            return this.i;
        }
        return null;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.u;
    }

    public final boolean j() {
        u42 u42Var = this.d;
        return u42Var != null && u42Var.s;
    }

    public final boolean k() {
        int i = this.w;
        return i == 3 || i == 4;
    }

    public final boolean l() {
        int i = this.w;
        return i == 1 || i == 2;
    }

    public final boolean m() {
        int i = this.w;
        return i == 16 || i == 32;
    }

    public final boolean n() {
        int i = this.x;
        return i == 3 || i == 4;
    }

    public final boolean o() {
        int i = this.x;
        return i == 1 || i == 2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (q()) {
            vk5.C(this, this.d.a(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (j()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, N);
        }
        if (this.u) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, O);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.u);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(j());
        accessibilityNodeInfo.setChecked(this.u);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        u(getMeasuredWidth(), getMeasuredHeight());
        x(getMeasuredWidth(), getMeasuredHeight());
        int i6 = getResources().getConfiguration().orientation;
        if (this.y != i6) {
            this.y = i6;
            this.z = -2.1474836E9f;
        }
        if (this.z == -2.1474836E9f) {
            this.z = getMeasuredWidth();
            if (this.C == null && (getParent() instanceof t42) && ((t42) getParent()).getButtonSizeChange() != null) {
                this.C = (LinearLayout.LayoutParams) getLayoutParams();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.C);
                layoutParams.width = (int) this.z;
                setLayoutParams(layoutParams);
            }
        }
        boolean z2 = false;
        if (this.G == Integer.MIN_VALUE) {
            if (this.i == null) {
                i5 = 0;
            } else {
                int iconPadding = getIconPadding();
                int intrinsicWidth = this.o;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = this.i.getIntrinsicWidth();
                }
                i5 = iconPadding + intrinsicWidth;
            }
            this.G = (getMeasuredWidth() - getTextLayoutWidth()) - i5;
        }
        if (this.A == Integer.MIN_VALUE) {
            this.A = getPaddingStart();
        }
        if (this.B == Integer.MIN_VALUE) {
            this.B = getPaddingEnd();
        }
        if ((getParent() instanceof t42) && ((t42) getParent()).getOrientation() == 0) {
            z2 = true;
        }
        this.F = z2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof p42)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        p42 p42Var = (p42) parcelable;
        super.onRestoreInstanceState(p42Var.a);
        setChecked(p42Var.c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        p42 p42Var = new p42(super.onSaveInstanceState());
        p42Var.c = this.u;
        return p42Var;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        u(getMeasuredWidth(), getMeasuredHeight());
        x(getMeasuredWidth(), getMeasuredHeight());
    }

    public final boolean p() {
        int i = this.x;
        return i == 16 || i == 32;
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean z;
        if (isEnabled() && this.d.t) {
            toggle();
            z = true;
        } else {
            z = false;
        }
        boolean zPerformClick = super.performClick();
        if (z && !zPerformClick) {
            playSoundEffect(0);
        }
        return zPerformClick;
    }

    public final boolean q() {
        u42 u42Var = this.d;
        return (u42Var == null || u42Var.q) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(boolean r11) {
        /*
            r10 = this;
            er3 r0 = r10.H
            if (r0 != 0) goto L6
            goto L9c
        L6:
            vp3 r0 = r10.M
            if (r0 != 0) goto L1d
            vp3 r0 = new vp3
            n42 r1 = com.google.android.material.button.MaterialButton.P
            r0.<init>(r10, r1)
            r10.M = r0
            android.content.Context r1 = r10.getContext()
            xp3 r1 = defpackage.nl1.L(r1)
            r0.k = r1
        L1d:
            boolean r0 = r10.F
            if (r0 == 0) goto L9c
            q42 r0 = r10.J
            int r0 = r0.ordinal()
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == r2) goto L36
            if (r0 == r1) goto L36
            r4 = 3
            if (r0 == r4) goto L33
            r0 = r3
            goto L39
        L33:
            int r0 = r10.I
            goto L39
        L36:
            int r0 = r10.I
            int r0 = r0 / r1
        L39:
            er3 r4 = r10.H
            int[] r5 = r10.getDrawableState()
            int[][] r6 = r4.c
            r7 = r3
        L42:
            int r8 = r4.a
            r9 = -1
            if (r7 >= r8) goto L53
            r8 = r6[r7]
            boolean r8 = android.util.StateSet.stateSetMatches(r8, r5)
            if (r8 == 0) goto L50
            goto L54
        L50:
            int r7 = r7 + 1
            goto L42
        L53:
            r7 = r9
        L54:
            if (r7 >= 0) goto L6d
            int[] r5 = android.util.StateSet.WILD_CARD
            int[][] r6 = r4.c
            r7 = r3
        L5b:
            int r8 = r4.a
            if (r7 >= r8) goto L6c
            r8 = r6[r7]
            boolean r8 = android.util.StateSet.stateSetMatches(r8, r5)
            if (r8 == 0) goto L69
            r9 = r7
            goto L6c
        L69:
            int r7 = r7 + 1
            goto L5b
        L6c:
            r7 = r9
        L6d:
            if (r7 >= 0) goto L72
            s42 r4 = r4.b
            goto L76
        L72:
            s42[] r4 = r4.d
            r4 = r4[r7]
        L76:
            java.lang.Object r4 = r4.b
            dr3 r4 = (defpackage.dr3) r4
            int r5 = r10.getWidth()
            float r6 = r4.b
            int r4 = r4.a
            if (r4 != r2) goto L88
            float r1 = (float) r5
            float r6 = r6 * r1
        L86:
            int r3 = (int) r6
            goto L8b
        L88:
            if (r4 != r1) goto L8b
            goto L86
        L8b:
            int r0 = java.lang.Math.min(r0, r3)
            vp3 r1 = r10.M
            float r0 = (float) r0
            r1.a(r0)
            if (r11 == 0) goto L9c
            vp3 r10 = r10.M
            r10.f()
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButton.r(boolean):void");
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.i != null) {
            if (this.i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public final boolean s(Runnable runnable) {
        vp3 vp3Var = this.M;
        if (vp3Var == null || !vp3Var.f) {
            return false;
        }
        post(new ma(23, this, runnable));
        return true;
    }

    public void setA11yClassName(String str) {
        this.n = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!q()) {
            super.setBackgroundColor(i);
            return;
        }
        u42 u42Var = this.d;
        if (u42Var.a(false) != null) {
            u42Var.a(false).setTint(i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!q()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        u42 u42Var = this.d;
        u42Var.q = true;
        MaterialButton materialButton = u42Var.a;
        materialButton.setSupportBackgroundTintList(u42Var.l);
        materialButton.setSupportBackgroundTintMode(u42Var.k);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? rx.y(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (q()) {
            this.d.s = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedInternal(z);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int i) {
        if (getCompoundDrawablePadding() != i) {
            this.z = -2.1474836E9f;
        }
        super.setCompoundDrawablePadding(i);
    }

    public void setCornerRadius(int i) {
        if (q()) {
            u42 u42Var = this.d;
            if (u42Var.r && u42Var.i == i) {
                return;
            }
            u42Var.i = i;
            u42Var.r = true;
            u42Var.b = u42Var.b.a(i);
            u42Var.d();
        }
    }

    public void setCornerRadiusResource(int i) {
        if (q()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCornerSpringForce(xp3 xp3Var) {
        u42 u42Var = this.d;
        u42Var.c = xp3Var;
        if (u42Var.b instanceof cr3) {
            u42Var.d();
        }
    }

    public void setDisplayedWidthDecrease(int i) {
        this.L = Math.min(i, this.G);
        v();
        invalidate();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (q()) {
            this.d.a(false).r(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.i == drawable || s(new m42(this, drawable, 1))) {
            return;
        }
        this.z = -2.1474836E9f;
        this.i = drawable;
        t(true);
        u(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setIconGravity(int i) {
        if (this.w != i) {
            if (this.i != null && this.l != null && d()) {
                xw.l("iconGravity cannot have the same alignment as secondaryIconGravity");
            } else {
                this.w = i;
                u(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public void setIconPadding(int i) {
        if (this.r != i) {
            this.r = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? rx.y(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            xw.l("iconSize cannot be less than 0");
            return;
        }
        if (this.o == i || s(new so1(i, 1, this))) {
            return;
        }
        this.z = -2.1474836E9f;
        this.o = i;
        t(true);
        w(true);
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.h != colorStateList) {
            this.h = colorStateList;
            t(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.g != mode) {
            this.g = mode;
            t(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(yi1.o(getContext(), i));
    }

    public void setInsetBottom(int i) {
        u42 u42Var = this.d;
        u42Var.b(u42Var.g, i);
    }

    public void setInsetTop(int i) {
        u42 u42Var = this.d;
        u42Var.b(i, u42Var.h);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(o42 o42Var) {
        this.f = o42Var;
    }

    public void setOpticalCenterEnabled(boolean z) {
        if (this.D != z) {
            this.D = z;
            u42 u42Var = this.d;
            if (z) {
                g7 g7Var = new g7(17, this);
                u42Var.d = g7Var;
                j52 j52VarA = u42Var.a(false);
                if (j52VarA != null) {
                    j52VarA.E = g7Var;
                }
            } else {
                u42Var.d = null;
                j52 j52VarA2 = u42Var.a(false);
                if (j52VarA2 != null) {
                    j52VarA2.E = null;
                }
            }
            post(new d5(29, this));
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        o42 o42Var = this.f;
        if (o42Var != null) {
            ((MaterialButtonToggleGroup) ((s42) o42Var).b).invalidate();
        }
        super.setPressed(z);
        r(false);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (q()) {
            u42 u42Var = this.d;
            MaterialButton materialButton = u42Var.a;
            if (u42Var.n != colorStateList) {
                u42Var.n = colorStateList;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(h83.b(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (q()) {
            setRippleColor(yi1.o(getContext(), i));
        }
    }

    public void setSecondaryIcon(Drawable drawable) {
        if (this.l == drawable || s(new m42(this, drawable, 0))) {
            return;
        }
        this.z = -2.1474836E9f;
        this.l = drawable;
        this.m = false;
        w(true);
        x(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setSecondaryIconGravity(int i) {
        if (this.x != i) {
            if (this.l != null && this.i != null && d()) {
                xw.l("secondaryIconGravity cannot have the same alignment as iconGravity");
            } else {
                this.x = i;
                x(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public void setSecondaryIconResource(int i) {
        setSecondaryIcon(i != 0 ? rx.y(getContext(), i) : null);
    }

    public void setSecondaryIconTint(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            w(false);
        }
    }

    public void setSecondaryIconTintMode(PorterDuff.Mode mode) {
        if (this.j != mode) {
            this.j = mode;
            w(false);
        }
    }

    public void setSecondaryIconTintResource(int i) {
        setSecondaryIconTint(yi1.o(getContext(), i));
    }

    public void setShapeAppearance(ni3 ni3Var) {
        if (!q()) {
            xw.p("Attempted to set ShapeAppearance on a MaterialButton which has an overwritten background.");
            return;
        }
        u42 u42Var = this.d;
        if (u42Var.c == null && ni3Var.e()) {
            u42Var.c = nl1.L(getContext());
            if (u42Var.b instanceof cr3) {
                u42Var.d();
            }
        }
        u42Var.b = ni3Var;
        u42Var.d();
    }

    @Override // defpackage.pj3
    public void setShapeAppearanceModel(oi3 oi3Var) {
        if (!q()) {
            xw.p("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
            return;
        }
        u42 u42Var = this.d;
        u42Var.b = oi3Var;
        u42Var.d();
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (q()) {
            u42 u42Var = this.d;
            u42Var.p = z;
            u42Var.e();
        }
    }

    public void setSizeChange(er3 er3Var) {
        if (this.H != er3Var) {
            this.H = er3Var;
            r(true);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (q()) {
            u42 u42Var = this.d;
            if (u42Var.m != colorStateList) {
                u42Var.m = colorStateList;
                u42Var.e();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (q()) {
            setStrokeColor(yi1.o(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (q()) {
            u42 u42Var = this.d;
            if (u42Var.j != i) {
                u42Var.j = i;
                u42Var.e();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (q()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!q()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        u42 u42Var = this.d;
        if (u42Var.l != colorStateList) {
            u42Var.l = colorStateList;
            if (u42Var.a(false) != null) {
                u42Var.a(false).setTintList(u42Var.l);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!q()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        u42 u42Var = this.d;
        if (u42Var.k != mode) {
            u42Var.k = mode;
            if (u42Var.a(false) == null || u42Var.k == null) {
                return;
            }
            u42Var.a(false).setTintMode(u42Var.k);
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.z = -2.1474836E9f;
        super.setText(charSequence, bufferType);
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        u(getMeasuredWidth(), getMeasuredHeight());
        x(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        this.z = -2.1474836E9f;
        super.setTextAppearance(context, i);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void setTextSize(int i, float f) {
        this.z = -2.1474836E9f;
        super.setTextSize(i, f);
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.d.t = z;
    }

    @Override // android.widget.TextView
    public void setWidth(int i) {
        this.z = -2.1474836E9f;
        super.setWidth(i);
    }

    public void setWidthChangeDirection(q42 q42Var) {
        if (this.J != q42Var) {
            this.J = q42Var;
            r(true);
        }
    }

    public void setWidthChangeMax(int i) {
        if (this.I != i) {
            this.I = i;
            r(true);
        }
    }

    public final void t(boolean z) {
        Drawable drawable = this.i;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.i = drawableMutate;
            drawableMutate.setTintList(this.h);
            PorterDuff.Mode mode = this.g;
            if (mode != null) {
                this.i.setTintMode(mode);
            }
            int intrinsicWidth = this.o;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.o;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.i;
            int i = this.p;
            int i2 = this.q;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.i.setVisible(true, z);
        }
        if (this.i != null && this.l != null && d()) {
            xw.l("iconGravity cannot have the same alignment as secondaryIconGravity");
            return;
        }
        if (this.i == null && this.l != null && d()) {
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z2 = (l() && compoundDrawablesRelative[0] != this.i) || (k() && compoundDrawablesRelative[2] != this.i) || (m() && compoundDrawablesRelative[1] != this.i);
        if (z || z2) {
            if (l()) {
                setCompoundDrawablesRelative(this.i, h(1), h(2), null);
            } else if (k()) {
                setCompoundDrawablesRelative(h(0), h(1), this.i, null);
            } else if (m()) {
                setCompoundDrawablesRelative(h(0), this.i, h(2), null);
            }
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.u);
    }

    public final void u(int i, int i2) {
        if (this.i == null || getLayout() == null) {
            return;
        }
        if (l() || k()) {
            this.q = 0;
            if (e(this.w)) {
                this.p = 0;
                t(false);
                return;
            }
            int iF = f(i, this.w);
            if (this.p != iF) {
                this.p = iF;
                t(false);
                return;
            }
            return;
        }
        if (m()) {
            this.p = 0;
            if (this.w == 16) {
                this.q = 0;
                t(false);
                return;
            }
            int intrinsicHeight = this.o;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.i.getIntrinsicHeight();
            }
            int iG = g(i2, intrinsicHeight);
            if (this.q != iG) {
                this.q = iG;
                t(false);
            }
        }
    }

    public final void v() {
        int i = (int) (this.K - this.L);
        int i2 = (i / 2) + this.E;
        getLayoutParams().width = (int) (this.z + i);
        setPaddingRelative(this.A + i2, getPaddingTop(), (this.B + i) - i2, getPaddingBottom());
    }

    public final void w(boolean z) {
        Drawable drawable = this.l;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.l = drawableMutate;
            drawableMutate.setTintList(this.k);
            PorterDuff.Mode mode = this.j;
            if (mode != null) {
                this.l.setTintMode(mode);
            }
            int intrinsicWidth = this.o;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.l.getIntrinsicWidth();
            }
            int intrinsicHeight = this.o;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.l.getIntrinsicHeight();
            }
            Drawable drawable2 = this.l;
            int i = this.s;
            int i2 = this.t;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.l.setVisible(true, z);
        }
        if (this.l != null && this.i != null && d()) {
            xw.l("secondaryIconGravity cannot have the same alignment as iconGravity");
            return;
        }
        if (this.l == null) {
            if (this.m) {
                return;
            }
            if (this.i != null && d()) {
                return;
            }
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z2 = (o() && compoundDrawablesRelative[0] != this.l) || (n() && compoundDrawablesRelative[2] != this.l) || (p() && compoundDrawablesRelative[1] != this.l);
        if (z || z2) {
            if (o()) {
                setCompoundDrawablesRelative(this.l, i(1), i(2), null);
            } else if (n()) {
                setCompoundDrawablesRelative(i(0), i(1), this.l, null);
            } else if (p()) {
                setCompoundDrawablesRelative(i(0), this.l, i(2), null);
            }
        }
    }

    public final void x(int i, int i2) {
        if (this.l == null || getLayout() == null) {
            return;
        }
        if (o() || n()) {
            this.t = 0;
            if (e(this.x)) {
                this.s = 0;
                w(false);
                return;
            }
            int iF = f(i, this.x);
            if (this.s != iF) {
                this.s = iF;
                w(false);
                return;
            }
            return;
        }
        if (p()) {
            this.s = 0;
            if (this.x == 16) {
                this.t = 0;
                w(false);
                return;
            }
            int intrinsicHeight = this.o;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.l.getIntrinsicHeight();
            }
            int iG = g(i2, intrinsicHeight);
            if (this.t != iG) {
                this.t = iG;
                w(false);
            }
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tombayley.volumepanel.R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context) {
        this(context, null);
    }
}
