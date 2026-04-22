package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.bt;
import defpackage.cd;
import defpackage.dk1;
import defpackage.ds0;
import defpackage.f42;
import defpackage.f50;
import defpackage.f62;
import defpackage.fv;
import defpackage.fy3;
import defpackage.g24;
import defpackage.gr0;
import defpackage.gv;
import defpackage.gy3;
import defpackage.h52;
import defpackage.hy3;
import defpackage.io0;
import defpackage.iy3;
import defpackage.j5;
import defpackage.j52;
import defpackage.j93;
import defpackage.jo2;
import defpackage.ju0;
import defpackage.jw;
import defpackage.k85;
import defpackage.ke2;
import defpackage.ki4;
import defpackage.kr3;
import defpackage.ll0;
import defpackage.mk5;
import defpackage.n95;
import defpackage.nl1;
import defpackage.oi3;
import defpackage.oj0;
import defpackage.pj0;
import defpackage.pk4;
import defpackage.pw0;
import defpackage.qg0;
import defpackage.qq3;
import defpackage.qs3;
import defpackage.rj2;
import defpackage.rw0;
import defpackage.rx;
import defpackage.s94;
import defpackage.tk3;
import defpackage.ui;
import defpackage.ve0;
import defpackage.vk5;
import defpackage.x;
import defpackage.x60;
import defpackage.xw;
import defpackage.yg;
import defpackage.yi1;
import defpackage.yx3;
import defpackage.zy0;
import defpackage.zz2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int[][] D0 = {new int[]{R.attr.state_pressed}, new int[0]};
    public ColorStateList A;
    public boolean A0;
    public ColorStateList B;
    public boolean B0;
    public ColorStateList C;
    public boolean C0;
    public boolean D;
    public CharSequence E;
    public boolean F;
    public j52 G;
    public j52 H;
    public StateListDrawable I;
    public boolean J;
    public j52 K;
    public j52 L;
    public oi3 M;
    public boolean N;
    public final int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public final Rect W;
    public final FrameLayout a;
    public final Rect a0;
    public final qq3 b;
    public final RectF b0;
    public final rw0 c;
    public Typeface c0;
    public final int d;
    public ColorDrawable d0;
    public EditText e;
    public int e0;
    public CharSequence f;
    public final LinkedHashSet f0;
    public int g;
    public ColorDrawable g0;
    public int h;
    public int h0;
    public int i;
    public Drawable i0;
    public int j;
    public ColorStateList j0;
    public final dk1 k;
    public ColorStateList k0;
    public boolean l;
    public int l0;
    public int m;
    public int m0;
    public boolean n;
    public int n0;
    public hy3 o;
    public ColorStateList o0;
    public AppCompatTextView p;
    public int p0;
    public int q;
    public int q0;
    public int r;
    public int r0;
    public CharSequence s;
    public int s0;
    public boolean t;
    public int t0;
    public AppCompatTextView u;
    public int u0;
    public ColorStateList v;
    public boolean v0;
    public int w;
    public final f50 w0;
    public zy0 x;
    public boolean x0;
    public zy0 y;
    public boolean y0;
    public ColorStateList z;
    public ValueAnimator z0;

    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(qg0.S(context, attributeSet, i, com.tombayley.volumepanel.R.style.Widget_Design_TextInputLayout), attributeSet, i);
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = new dk1(this);
        this.o = new tk3(3);
        this.W = new Rect();
        this.a0 = new Rect();
        this.b0 = new RectF();
        this.f0 = new LinkedHashSet();
        f50 f50Var = new f50(this);
        this.w0 = f50Var;
        this.C0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = yg.a;
        f50Var.X = linearInterpolator;
        f50Var.l(false);
        f50Var.W = linearInterpolator;
        f50Var.l(false);
        f50Var.s(8388659);
        jw.g(context2, attributeSet, i, com.tombayley.volumepanel.R.style.Widget_Design_TextInputLayout);
        int[] iArr = zz2.I;
        jw.i(context2, attributeSet, iArr, i, com.tombayley.volumepanel.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 50);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, com.tombayley.volumepanel.R.style.Widget_Design_TextInputLayout);
        jo2 jo2Var = new jo2(context2, typedArrayObtainStyledAttributes);
        qq3 qq3Var = new qq3(this, jo2Var);
        this.b = qq3Var;
        this.D = typedArrayObtainStyledAttributes.getBoolean(48, true);
        setHint(typedArrayObtainStyledAttributes.getText(4));
        this.y0 = typedArrayObtainStyledAttributes.getBoolean(47, true);
        this.x0 = typedArrayObtainStyledAttributes.getBoolean(42, true);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setMinEms(typedArrayObtainStyledAttributes.getInt(6, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(3)) {
            setMinWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            setMaxEms(typedArrayObtainStyledAttributes.getInt(5, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(2)) {
            setMaxWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1));
        }
        this.M = oi3.g(context2, attributeSet, i, com.tombayley.volumepanel.R.style.Widget_Design_TextInputLayout).a();
        this.O = context2.getResources().getDimensionPixelOffset(com.tombayley.volumepanel.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(9, 0);
        this.d = getResources().getDimensionPixelSize(com.tombayley.volumepanel.R.dimen.m3_multiline_hint_filled_text_extra_space);
        this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.tombayley.volumepanel.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.tombayley.volumepanel.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.R = this.S;
        float dimension = typedArrayObtainStyledAttributes.getDimension(13, -1.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(12, -1.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(10, -1.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(11, -1.0f);
        j5 j5VarJ = this.M.j();
        if (dimension >= 0.0f) {
            j5VarJ.e = new x(dimension);
        }
        if (dimension2 >= 0.0f) {
            j5VarJ.f = new x(dimension2);
        }
        if (dimension3 >= 0.0f) {
            j5VarJ.g = new x(dimension3);
        }
        if (dimension4 >= 0.0f) {
            j5VarJ.h = new x(dimension4);
        }
        this.M = j5VarJ.a();
        ColorStateList colorStateListG = mk5.G(context2, jo2Var, 7);
        if (colorStateListG != null) {
            int defaultColor = colorStateListG.getDefaultColor();
            this.p0 = defaultColor;
            this.V = defaultColor;
            if (colorStateListG.isStateful()) {
                this.q0 = colorStateListG.getColorForState(new int[]{-16842910}, -1);
                this.r0 = colorStateListG.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.s0 = colorStateListG.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.r0 = this.p0;
                ColorStateList colorStateListO = yi1.o(context2, com.tombayley.volumepanel.R.color.mtrl_filled_background_color);
                this.q0 = colorStateListO.getColorForState(new int[]{-16842910}, -1);
                this.s0 = colorStateListO.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.V = 0;
            this.p0 = 0;
            this.q0 = 0;
            this.r0 = 0;
            this.s0 = 0;
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            ColorStateList colorStateListO2 = jo2Var.o(1);
            this.k0 = colorStateListO2;
            this.j0 = colorStateListO2;
        }
        ColorStateList colorStateListG2 = mk5.G(context2, jo2Var, 14);
        this.n0 = typedArrayObtainStyledAttributes.getColor(14, 0);
        this.l0 = context2.getColor(com.tombayley.volumepanel.R.color.mtrl_textinput_default_box_stroke_color);
        this.t0 = context2.getColor(com.tombayley.volumepanel.R.color.mtrl_textinput_disabled_color);
        this.m0 = context2.getColor(com.tombayley.volumepanel.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListG2 != null) {
            setBoxStrokeColorStateList(colorStateListG2);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            setBoxStrokeErrorColor(mk5.G(context2, jo2Var, 15));
        }
        if (typedArrayObtainStyledAttributes.getResourceId(50, -1) != -1) {
            setHintTextAppearance(typedArrayObtainStyledAttributes.getResourceId(50, 0));
        }
        this.B = jo2Var.o(24);
        this.C = jo2Var.o(25);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(40, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(35);
        int i2 = typedArrayObtainStyledAttributes.getInt(34, 1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(36, false);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(45, 0);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(44, false);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(43);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(58, 0);
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(57);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(18, false);
        setCounterMaxLength(typedArrayObtainStyledAttributes.getInt(19, -1));
        this.r = typedArrayObtainStyledAttributes.getResourceId(22, 0);
        this.q = typedArrayObtainStyledAttributes.getResourceId(20, 0);
        setBoxBackgroundMode(typedArrayObtainStyledAttributes.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i2);
        setCounterOverflowTextAppearance(this.q);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.r);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArrayObtainStyledAttributes.hasValue(41)) {
            setErrorTextColor(jo2Var.o(41));
        }
        if (typedArrayObtainStyledAttributes.hasValue(46)) {
            setHelperTextColor(jo2Var.o(46));
        }
        if (typedArrayObtainStyledAttributes.hasValue(51)) {
            setHintTextColor(jo2Var.o(51));
        }
        if (typedArrayObtainStyledAttributes.hasValue(23)) {
            setCounterTextColor(jo2Var.o(23));
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            setCounterOverflowTextColor(jo2Var.o(21));
        }
        if (typedArrayObtainStyledAttributes.hasValue(59)) {
            setPlaceholderTextColor(jo2Var.o(59));
        }
        rw0 rw0Var = new rw0(this, jo2Var);
        this.c = rw0Var;
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(0, true);
        setHintMaxLines(typedArrayObtainStyledAttributes.getInt(49, 1));
        jo2Var.A();
        setImportantForAccessibility(2);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
        frameLayout.addView(qq3Var);
        frameLayout.addView(rw0Var);
        addView(frameLayout);
        setEnabled(z4);
        setHelperTextEnabled(z2);
        setErrorEnabled(z);
        setCounterEnabled(z3);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.e;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.G;
        }
        EditText editText2 = this.e;
        int iA = n95.A(editText2.getContext(), k85.C(editText2, com.tombayley.volumepanel.R.attr.colorControlHighlight));
        int i = this.P;
        int[][] iArr = D0;
        if (i != 2) {
            if (i != 1) {
                return null;
            }
            j52 j52Var = this.G;
            int i2 = this.V;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{n95.z(iA, 0.1f, i2), i2}), j52Var, j52Var);
        }
        Context context = getContext();
        j52 j52Var2 = this.G;
        int iR = n95.r(com.tombayley.volumepanel.R.attr.colorSurface, context, "TextInputLayout");
        j52 j52Var3 = new j52(j52Var2.j());
        int iZ = n95.z(iA, 0.1f, iR);
        j52Var3.s(new ColorStateList(iArr, new int[]{iZ, 0}));
        j52Var3.setTint(iR);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iZ, iR});
        j52 j52Var4 = new j52(j52Var2.j());
        j52Var4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, j52Var3, j52Var4), j52Var2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.I == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.I = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.I.addState(new int[0], h(false));
        }
        return this.I;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.H == null) {
            this.H = h(true);
        }
        return this.H;
    }

    public static void m(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.e != null) {
            xw.l("We already have an EditText, can only have one");
            return;
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.e = editText;
        int i = this.g;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.i);
        }
        int i2 = this.h;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.j);
        }
        this.J = false;
        k();
        setTextInputAccessibilityDelegate(new gy3(this));
        Typeface typeface = this.e.getTypeface();
        f50 f50Var = this.w0;
        boolean zT = f50Var.t(typeface);
        boolean z = f50Var.z(typeface);
        if (zT || z) {
            f50Var.l(false);
        }
        f50Var.y(this.e.getTextSize());
        float letterSpacing = this.e.getLetterSpacing();
        if (f50Var.h0 != letterSpacing) {
            f50Var.h0 = letterSpacing;
            f50Var.l(false);
        }
        int gravity = this.e.getGravity();
        f50Var.s((gravity & (-113)) | 48);
        f50Var.x(gravity);
        this.u0 = editText.getMinimumHeight();
        this.e.addTextChangedListener(new fy3(this, editText));
        if (this.j0 == null) {
            this.j0 = this.e.getHintTextColors();
        }
        if (this.D) {
            if (TextUtils.isEmpty(this.E)) {
                CharSequence hint = this.e.getHint();
                this.f = hint;
                setHint(hint);
                this.e.setHint((CharSequence) null);
            }
            this.F = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            r();
        }
        if (this.p != null) {
            p(this.e.getText());
        }
        t();
        this.k.b();
        this.b.bringToFront();
        rw0 rw0Var = this.c;
        rw0Var.bringToFront();
        Iterator it = this.f0.iterator();
        while (it.hasNext()) {
            ((pw0) it.next()).a(this);
        }
        rw0Var.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        w(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.E)) {
            return;
        }
        this.E = charSequence;
        this.w0.B(charSequence);
        if (this.v0) {
            return;
        }
        l();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.t == z) {
            return;
        }
        AppCompatTextView appCompatTextView = this.u;
        if (!z) {
            if (appCompatTextView != null) {
                appCompatTextView.setVisibility(8);
            }
            this.u = null;
        } else if (appCompatTextView != null) {
            this.a.addView(appCompatTextView);
            this.u.setVisibility(0);
        }
        this.t = z;
    }

    public final void a() {
        if (this.e == null || this.P != 1) {
            return;
        }
        if (getHintMaxLines() != 1) {
            EditText editText = this.e;
            editText.setPaddingRelative(editText.getPaddingStart(), (int) (this.w0.g() + this.d), this.e.getPaddingEnd(), getResources().getDimensionPixelSize(com.tombayley.volumepanel.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
        } else if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
            EditText editText2 = this.e;
            editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.tombayley.volumepanel.R.dimen.material_filled_edittext_font_2_0_padding_top), this.e.getPaddingEnd(), getResources().getDimensionPixelSize(com.tombayley.volumepanel.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
        } else if (mk5.N(getContext())) {
            EditText editText3 = this.e;
            editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(com.tombayley.volumepanel.R.dimen.material_filled_edittext_font_1_3_padding_top), this.e.getPaddingEnd(), getResources().getDimensionPixelSize(com.tombayley.volumepanel.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        v();
        setEditText((EditText) view);
    }

    public final void b(float f) {
        f50 f50Var = this.w0;
        if (f50Var.b == f) {
            return;
        }
        if (this.z0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.z0 = valueAnimator;
            valueAnimator.setInterpolator(nl1.K(getContext(), com.tombayley.volumepanel.R.attr.motionEasingEmphasizedInterpolator, yg.b));
            this.z0.setDuration(nl1.J(getContext(), com.tombayley.volumepanel.R.attr.motionDurationMedium4, 167));
            this.z0.addUpdateListener(new fv(13, this));
        }
        this.z0.setFloatValues(f50Var.b, f);
        this.z0.start();
    }

    public final void c() {
        int i;
        int i2;
        j52 j52Var = this.G;
        if (j52Var == null) {
            return;
        }
        oi3 oi3VarJ = j52Var.j();
        oi3 oi3Var = this.M;
        if (oi3VarJ != oi3Var) {
            this.G.setShapeAppearanceModel(oi3Var);
        }
        if (this.P == 2 && (i = this.R) > -1 && (i2 = this.U) != 0) {
            j52 j52Var2 = this.G;
            j52Var2.z(i);
            j52Var2.x(ColorStateList.valueOf(i2));
        }
        int iD = this.V;
        if (this.P == 1) {
            Context context = getContext();
            TypedValue typedValueZ = k85.z(context, com.tombayley.volumepanel.R.attr.colorSurface);
            Integer numValueOf = typedValueZ != null ? Integer.valueOf(n95.A(context, typedValueZ)) : null;
            iD = x60.d(this.V, numValueOf != null ? numValueOf.intValue() : 0);
        }
        this.V = iD;
        this.G.s(ColorStateList.valueOf(iD));
        j52 j52Var3 = this.K;
        if (j52Var3 != null && this.L != null) {
            if (this.R > -1 && this.U != 0) {
                j52Var3.s(this.e.isFocused() ? ColorStateList.valueOf(this.l0) : ColorStateList.valueOf(this.U));
                this.L.s(ColorStateList.valueOf(this.U));
            }
            invalidate();
        }
        u();
    }

    public final Rect d(Rect rect) {
        if (this.e == null) {
            ki4.i();
            return null;
        }
        boolean z = getLayoutDirection() == 1;
        int i = rect.bottom;
        Rect rect2 = this.a0;
        rect2.bottom = i;
        int i2 = this.P;
        if (i2 == 1) {
            rect2.left = i(rect.left, z);
            rect2.top = rect.top + this.Q;
            rect2.right = j(rect.right, z);
            return rect2;
        }
        int i3 = rect.left;
        if (i2 != 2) {
            rect2.left = i(i3, z);
            rect2.top = getPaddingTop();
            rect2.right = j(rect.right, z);
            return rect2;
        }
        rect2.left = this.e.getPaddingLeft() + i3;
        rect2.top = rect.top - e();
        rect2.right = rect.right - this.e.getPaddingRight();
        return rect2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f != null) {
            boolean z = this.F;
            this.F = false;
            CharSequence hint = editText.getHint();
            this.e.setHint(this.f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.e.setHint(hint);
                this.F = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.e) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.B0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.B0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        j52 j52Var;
        super.draw(canvas);
        boolean z = this.D;
        f50 f50Var = this.w0;
        if (z) {
            f50Var.f(canvas);
        }
        if (this.L == null || (j52Var = this.K) == null) {
            return;
        }
        j52Var.draw(canvas);
        if (this.e.isFocused()) {
            Rect bounds = this.L.getBounds();
            Rect bounds2 = this.K.getBounds();
            float f = f50Var.b;
            int iCenterX = bounds2.centerX();
            bounds.left = yg.c(iCenterX, f, bounds2.left);
            bounds.right = yg.c(iCenterX, f, bounds2.right);
            this.L.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void drawableStateChanged() {
        /*
            r4 = this;
            boolean r0 = r4.A0
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.A0 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            f50 r3 = r4.w0
            if (r3 == 0) goto L2f
            r3.S = r1
            android.content.res.ColorStateList r1 = r3.p
            if (r1 == 0) goto L20
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L2a
        L20:
            android.content.res.ColorStateList r1 = r3.o
            if (r1 == 0) goto L2f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L2f
        L2a:
            r3.l(r2)
            r1 = r0
            goto L30
        L2f:
            r1 = r2
        L30:
            android.widget.EditText r3 = r4.e
            if (r3 == 0) goto L45
            boolean r3 = r4.isLaidOut()
            if (r3 == 0) goto L41
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L41
            goto L42
        L41:
            r0 = r2
        L42:
            r4.w(r0, r2)
        L45:
            r4.t()
            r4.z()
            if (r1 == 0) goto L50
            r4.invalidate()
        L50:
            r4.A0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.drawableStateChanged():void");
    }

    public final int e() {
        if (this.D) {
            int i = this.P;
            f50 f50Var = this.w0;
            if (i == 0) {
                return (int) f50Var.g();
            }
            if (i == 2) {
                if (getHintMaxLines() == 1) {
                    return (int) (f50Var.g() / 2.0f);
                }
                float fG = f50Var.g();
                TextPaint textPaint = f50Var.V;
                textPaint.setTextSize(f50Var.n);
                textPaint.setTypeface(f50Var.x);
                textPaint.setLetterSpacing(f50Var.g0);
                return Math.max(0, (int) (fG - ((-textPaint.ascent()) / 2.0f)));
            }
        }
        return 0;
    }

    public final zy0 f() {
        zy0 zy0Var = new zy0();
        zy0Var.c = nl1.J(getContext(), com.tombayley.volumepanel.R.attr.motionDurationShort2, 87);
        zy0Var.d = nl1.K(getContext(), com.tombayley.volumepanel.R.attr.motionEasingLinearInterpolator, yg.a);
        return zy0Var;
    }

    public final boolean g() {
        return this.D && !TextUtils.isEmpty(this.E) && (this.G instanceof pj0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.e;
        if (editText == null) {
            return super.getBaseline();
        }
        return e() + getPaddingTop() + editText.getBaseline();
    }

    public j52 getBoxBackground() {
        int i = this.P;
        if (i == 1 || i == 2) {
            return this.G;
        }
        ki4.i();
        return null;
    }

    public int getBoxBackgroundColor() {
        return this.V;
    }

    public int getBoxBackgroundMode() {
        return this.P;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.Q;
    }

    public float getBoxCornerRadiusBottomEnd() {
        int layoutDirection = getLayoutDirection();
        oi3 oi3Var = this.M;
        RectF rectF = this.b0;
        return layoutDirection == 1 ? oi3Var.h.a(rectF) : oi3Var.g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        int layoutDirection = getLayoutDirection();
        oi3 oi3Var = this.M;
        RectF rectF = this.b0;
        return layoutDirection == 1 ? oi3Var.g.a(rectF) : oi3Var.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        int layoutDirection = getLayoutDirection();
        oi3 oi3Var = this.M;
        RectF rectF = this.b0;
        return layoutDirection == 1 ? oi3Var.e.a(rectF) : oi3Var.f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        int layoutDirection = getLayoutDirection();
        oi3 oi3Var = this.M;
        RectF rectF = this.b0;
        return layoutDirection == 1 ? oi3Var.f.a(rectF) : oi3Var.e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.n0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.o0;
    }

    public int getBoxStrokeWidth() {
        return this.S;
    }

    public int getBoxStrokeWidthFocused() {
        return this.T;
    }

    public int getCounterMaxLength() {
        return this.m;
    }

    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.l && this.n && (appCompatTextView = this.p) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.A;
    }

    public ColorStateList getCounterTextColor() {
        return this.z;
    }

    public ColorStateList getCursorColor() {
        return this.B;
    }

    public ColorStateList getCursorErrorColor() {
        return this.C;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.j0;
    }

    public EditText getEditText() {
        return this.e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.c.g.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.c.g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.c.m;
    }

    public int getEndIconMode() {
        return this.c.i;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.c.n;
    }

    public CheckableImageButton getEndIconView() {
        return this.c.g;
    }

    public CharSequence getError() {
        dk1 dk1Var = this.k;
        if (dk1Var.q) {
            return dk1Var.p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.k.t;
    }

    public CharSequence getErrorContentDescription() {
        return this.k.s;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.k.r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.c.c.getDrawable();
    }

    public CharSequence getHelperText() {
        dk1 dk1Var = this.k;
        if (dk1Var.x) {
            return dk1Var.w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.k.y;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.D) {
            return this.E;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.w0.g();
    }

    public final int getHintCurrentCollapsedTextColor() {
        f50 f50Var = this.w0;
        return f50Var.h(f50Var.p);
    }

    public int getHintMaxLines() {
        return this.w0.o0;
    }

    public ColorStateList getHintTextColor() {
        return this.k0;
    }

    public hy3 getLengthCounter() {
        return this.o;
    }

    public int getMaxEms() {
        return this.h;
    }

    public int getMaxWidth() {
        return this.j;
    }

    public int getMinEms() {
        return this.g;
    }

    public int getMinWidth() {
        return this.i;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.c.g.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.c.g.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.t) {
            return this.s;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.w;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.v;
    }

    public CharSequence getPrefixText() {
        return this.b.c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.b.b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.b.b;
    }

    public oi3 getShapeAppearanceModel() {
        return this.M;
    }

    public CharSequence getStartIconContentDescription() {
        return this.b.d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.b.d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.b.g;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.b.h;
    }

    public CharSequence getSuffixText() {
        return this.c.p;
    }

    public ColorStateList getSuffixTextColor() {
        return this.c.q.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.c.q;
    }

    public Typeface getTypeface() {
        return this.c0;
    }

    public final j52 h(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.tombayley.volumepanel.R.dimen.mtrl_shape_corner_size_small_component);
        float f = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.e;
        float popupElevation = editText instanceof f42 ? ((f42) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.tombayley.volumepanel.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.tombayley.volumepanel.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        j93 j93Var = new j93();
        j93 j93Var2 = new j93();
        j93 j93Var3 = new j93();
        j93 j93Var4 = new j93();
        int i = 0;
        ju0 ju0Var = new ju0(i);
        ju0 ju0Var2 = new ju0(i);
        ju0 ju0Var3 = new ju0(i);
        ju0 ju0Var4 = new ju0(i);
        x xVar = new x(f);
        x xVar2 = new x(f);
        x xVar3 = new x(dimensionPixelOffset);
        x xVar4 = new x(dimensionPixelOffset);
        oi3 oi3Var = new oi3();
        oi3Var.a = j93Var;
        oi3Var.b = j93Var2;
        oi3Var.c = j93Var3;
        oi3Var.d = j93Var4;
        oi3Var.e = xVar;
        oi3Var.f = xVar2;
        oi3Var.g = xVar4;
        oi3Var.h = xVar3;
        oi3Var.i = ju0Var;
        oi3Var.j = ju0Var2;
        oi3Var.k = ju0Var3;
        oi3Var.l = ju0Var4;
        EditText editText2 = this.e;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof f42 ? ((f42) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = j52.F;
            dropDownBackgroundTintList = ColorStateList.valueOf(n95.r(com.tombayley.volumepanel.R.attr.colorSurface, context, j52.class.getSimpleName()));
        }
        j52 j52Var = new j52();
        j52Var.o(context);
        j52Var.s(dropDownBackgroundTintList);
        j52Var.r(popupElevation);
        j52Var.setShapeAppearanceModel(oi3Var);
        h52 h52Var = j52Var.b;
        if (h52Var.h == null) {
            h52Var.h = new Rect();
        }
        j52Var.b.h.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        j52Var.invalidateSelf();
        return j52Var;
    }

    public final int i(int i, boolean z) {
        return ((z || getPrefixText() == null) ? (!z || getSuffixText() == null) ? this.e.getCompoundPaddingLeft() : this.c.b() : this.b.a()) + i;
    }

    public final int j(int i, boolean z) {
        return i - ((z || getSuffixText() == null) ? (!z || getPrefixText() == null) ? this.e.getCompoundPaddingRight() : this.b.a() : this.c.b());
    }

    public final void k() {
        int i = this.P;
        if (i == 0) {
            this.G = null;
            this.K = null;
            this.L = null;
        } else if (i == 1) {
            this.G = new j52(this.M);
            this.K = new j52();
            this.L = new j52();
        } else {
            if (i != 2) {
                xw.l(pk4.n(new StringBuilder(), this.P, " is illegal; only @BoxBackgroundMode constants are supported."));
                return;
            }
            if (!this.D || (this.G instanceof pj0)) {
                this.G = new j52(this.M);
            } else {
                oi3 oi3Var = this.M;
                int i2 = pj0.I;
                if (oi3Var == null) {
                    oi3Var = new oi3();
                }
                oj0 oj0Var = new oj0(oi3Var, new RectF());
                pj0 pj0Var = new pj0(oj0Var);
                pj0Var.H = oj0Var;
                this.G = pj0Var;
            }
            this.K = null;
            this.L = null;
        }
        u();
        z();
        if (this.P == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.Q = getResources().getDimensionPixelSize(com.tombayley.volumepanel.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (mk5.N(getContext())) {
                this.Q = getResources().getDimensionPixelSize(com.tombayley.volumepanel.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        a();
        if (this.P != 0) {
            v();
        }
        EditText editText = this.e;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i3 = this.P;
                if (i3 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i3 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l() {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.l():void");
    }

    public final void n(AppCompatTextView appCompatTextView, int i) {
        try {
            appCompatTextView.setTextAppearance(i);
            if (appCompatTextView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        appCompatTextView.setTextAppearance(com.tombayley.volumepanel.R.style.TextAppearance_AppCompat_Caption);
        appCompatTextView.setTextColor(getContext().getColor(com.tombayley.volumepanel.R.color.design_error));
    }

    public final boolean o() {
        dk1 dk1Var = this.k;
        return (dk1Var.o != 1 || dk1Var.r == null || TextUtils.isEmpty(dk1Var.p)) ? false : true;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.w0.k(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        rw0 rw0Var = this.c;
        rw0Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z = false;
        this.C0 = false;
        if (this.e != null && this.e.getMeasuredHeight() < (iMax = Math.max(rw0Var.getMeasuredHeight(), this.b.getMeasuredHeight()))) {
            this.e.setMinimumHeight(iMax);
            z = true;
        }
        boolean zS = s();
        if (z || zS) {
            this.e.post(new f62(27, this));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float fI;
        int i5;
        int compoundPaddingTop;
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.e;
        if (editText != null) {
            Rect rect = this.W;
            io0.a(this, editText, rect);
            j52 j52Var = this.K;
            if (j52Var != null) {
                int i6 = rect.bottom;
                j52Var.setBounds(rect.left, i6 - this.S, rect.right, i6);
            }
            j52 j52Var2 = this.L;
            if (j52Var2 != null) {
                int i7 = rect.bottom;
                j52Var2.setBounds(rect.left, i7 - this.T, rect.right, i7);
            }
            if (this.D) {
                float textSize = this.e.getTextSize();
                f50 f50Var = this.w0;
                f50Var.y(textSize);
                TextPaint textPaint = f50Var.V;
                int gravity = this.e.getGravity();
                f50Var.s((gravity & (-113)) | 48);
                f50Var.x(gravity);
                Rect rectD = d(rect);
                f50Var.o(rectD.left, rectD.top, rectD.right, rectD.bottom);
                if (this.e == null) {
                    ki4.i();
                    return;
                }
                if (getHintMaxLines() == 1) {
                    textPaint.setTextSize(f50Var.m);
                    textPaint.setTypeface(f50Var.A);
                    textPaint.setLetterSpacing(f50Var.h0);
                    fI = -textPaint.ascent();
                } else {
                    fI = f50Var.i() * f50Var.q;
                }
                int compoundPaddingLeft = this.e.getCompoundPaddingLeft() + rect.left;
                Rect rect2 = this.a0;
                rect2.left = compoundPaddingLeft;
                if (this.P != 1 || this.e.getMinLines() > 1) {
                    if (this.P != 0 || getHintMaxLines() == 1) {
                        i5 = 0;
                    } else {
                        textPaint.setTextSize(f50Var.m);
                        textPaint.setTypeface(f50Var.A);
                        textPaint.setLetterSpacing(f50Var.h0);
                        i5 = (int) ((-textPaint.ascent()) / 2.0f);
                    }
                    compoundPaddingTop = (this.e.getCompoundPaddingTop() + rect.top) - i5;
                } else {
                    compoundPaddingTop = (int) (rect.centerY() - (fI / 2.0f));
                }
                rect2.top = compoundPaddingTop;
                rect2.right = rect.right - this.e.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.P != 1 || this.e.getMinLines() > 1) ? rect.bottom - this.e.getCompoundPaddingBottom() : (int) (rect2.top + fI);
                rect2.bottom = compoundPaddingBottom;
                f50Var.u(true, rect2.left, rect2.top, rect2.right, compoundPaddingBottom);
                f50Var.l(false);
                if (!g() || this.v0) {
                    return;
                }
                l();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        EditText editText;
        super.onMeasure(i, i2);
        boolean z = this.C0;
        rw0 rw0Var = this.c;
        if (!z) {
            rw0Var.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.C0 = true;
        }
        if (this.u != null && (editText = this.e) != null) {
            this.u.setGravity(editText.getGravity());
            this.u.setPadding(this.e.getCompoundPaddingLeft(), this.e.getCompoundPaddingTop(), this.e.getCompoundPaddingRight(), this.e.getCompoundPaddingBottom());
        }
        rw0Var.m();
        if (getHintMaxLines() == 1) {
            return;
        }
        int measuredWidth = (this.e.getMeasuredWidth() - this.e.getCompoundPaddingLeft()) - this.e.getCompoundPaddingRight();
        f50 f50Var = this.w0;
        TextPaint textPaint = f50Var.V;
        textPaint.setTextSize(f50Var.n);
        textPaint.setTypeface(f50Var.x);
        textPaint.setLetterSpacing(f50Var.g0);
        float f2 = measuredWidth;
        f50Var.t0 = f50Var.e(f50Var.p0, textPaint, f50Var.H, (f50Var.n / f50Var.m) * f2, f50Var.J).getHeight();
        textPaint.setTextSize(f50Var.m);
        textPaint.setTypeface(f50Var.A);
        textPaint.setLetterSpacing(f50Var.h0);
        f50Var.u0 = f50Var.e(f50Var.o0, textPaint, f50Var.H, f2, f50Var.J).getHeight();
        EditText editText2 = this.e;
        Rect rect = this.W;
        io0.a(this, editText2, rect);
        Rect rectD = d(rect);
        f50Var.o(rectD.left, rectD.top, rectD.right, rectD.bottom);
        v();
        a();
        if (this.e == null) {
            return;
        }
        int i3 = f50Var.u0;
        if (i3 != -1) {
            f = i3;
        } else {
            TextPaint textPaint2 = f50Var.V;
            textPaint2.setTextSize(f50Var.m);
            textPaint2.setTypeface(f50Var.A);
            textPaint2.setLetterSpacing(f50Var.h0);
            f = -textPaint2.ascent();
        }
        if (this.s != null) {
            TextPaint textPaint3 = new TextPaint(129);
            textPaint3.set(this.u.getPaint());
            textPaint3.setTextSize(this.u.getTextSize());
            textPaint3.setTypeface(this.u.getTypeface());
            textPaint3.setLetterSpacing(this.u.getLetterSpacing());
            kr3 kr3Var = new kr3(this.s, textPaint3, measuredWidth);
            kr3Var.k = getLayoutDirection() == 1;
            kr3Var.j = true;
            float lineSpacingExtra = this.u.getLineSpacingExtra();
            float lineSpacingMultiplier = this.u.getLineSpacingMultiplier();
            kr3Var.g = lineSpacingExtra;
            kr3Var.h = lineSpacingMultiplier;
            kr3Var.m = new qs3(5, this);
            fG = (this.P == 1 ? f50Var.g() + this.Q + this.d : 0.0f) + kr3Var.a().getHeight();
        }
        float fMax = Math.max(f, fG);
        if (this.e.getMeasuredHeight() < fMax) {
            this.e.setMinimumHeight(Math.round(fMax));
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof iy3)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        iy3 iy3Var = (iy3) parcelable;
        super.onRestoreInstanceState(iy3Var.a);
        setError(iy3Var.c);
        if (iy3Var.d) {
            post(new cd(26, this));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.N) {
            ve0 ve0Var = this.M.e;
            RectF rectF = this.b0;
            float fA = ve0Var.a(rectF);
            float fA2 = this.M.f.a(rectF);
            float fA3 = this.M.h.a(rectF);
            float fA4 = this.M.g.a(rectF);
            oi3 oi3Var = this.M;
            rj2 rj2Var = oi3Var.a;
            rj2 rj2Var2 = oi3Var.b;
            rj2 rj2Var3 = oi3Var.d;
            rj2 rj2Var4 = oi3Var.c;
            ju0 ju0Var = new ju0(0);
            ju0 ju0Var2 = new ju0(0);
            ju0 ju0Var3 = new ju0(0);
            ju0 ju0Var4 = new ju0(0);
            x xVar = new x(fA2);
            x xVar2 = new x(fA);
            x xVar3 = new x(fA4);
            x xVar4 = new x(fA3);
            oi3 oi3Var2 = new oi3();
            oi3Var2.a = rj2Var2;
            oi3Var2.b = rj2Var;
            oi3Var2.c = rj2Var3;
            oi3Var2.d = rj2Var4;
            oi3Var2.e = xVar;
            oi3Var2.f = xVar2;
            oi3Var2.g = xVar4;
            oi3Var2.h = xVar3;
            oi3Var2.i = ju0Var;
            oi3Var2.j = ju0Var2;
            oi3Var2.k = ju0Var3;
            oi3Var2.l = ju0Var4;
            this.N = z;
            setShapeAppearanceModel(oi3Var2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        iy3 iy3Var = new iy3(super.onSaveInstanceState());
        if (o()) {
            iy3Var.c = getError();
        }
        rw0 rw0Var = this.c;
        iy3Var.d = rw0Var.i != 0 && rw0Var.g.d;
        return iy3Var;
    }

    public final void p(Editable editable) {
        ((tk3) this.o).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z = this.n;
        int i = this.m;
        if (i == -1) {
            this.p.setText(String.valueOf(length));
            this.p.setContentDescription(null);
            this.n = false;
        } else {
            this.n = length > i;
            Context context = getContext();
            this.p.setContentDescription(context.getString(this.n ? com.tombayley.volumepanel.R.string.character_counter_overflowed_content_description : com.tombayley.volumepanel.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.m)));
            if (z != this.n) {
                q();
            }
            String str = bt.b;
            bt btVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? bt.e : bt.d;
            AppCompatTextView appCompatTextView = this.p;
            String string = getContext().getString(com.tombayley.volumepanel.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.m));
            btVar.getClass();
            gv gvVar = yx3.a;
            appCompatTextView.setText(string != null ? btVar.c(string).toString() : null);
        }
        if (this.e == null || z == this.n) {
            return;
        }
        w(false, false);
        z();
        t();
    }

    public final void q() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.p;
        if (appCompatTextView != null) {
            n(appCompatTextView, this.n ? this.q : this.r);
            if (!this.n && (colorStateList2 = this.z) != null) {
                this.p.setTextColor(colorStateList2);
            }
            if (!this.n || (colorStateList = this.A) == null) {
                return;
            }
            this.p.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r() {
        /*
            r4 = this;
            android.content.res.ColorStateList r0 = r4.B
            if (r0 == 0) goto L5
            goto L26
        L5:
            android.content.Context r0 = r4.getContext()
            r1 = 2130968913(0x7f040151, float:1.7546493E38)
            android.util.TypedValue r1 = defpackage.k85.z(r0, r1)
            r2 = 0
            if (r1 != 0) goto L15
        L13:
            r0 = r2
            goto L26
        L15:
            int r3 = r1.resourceId
            if (r3 == 0) goto L1e
            android.content.res.ColorStateList r0 = defpackage.yi1.o(r0, r3)
            goto L26
        L1e:
            int r0 = r1.data
            if (r0 == 0) goto L13
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
        L26:
            android.widget.EditText r1 = r4.e
            if (r1 == 0) goto L51
            android.graphics.drawable.Drawable r1 = defpackage.ie1.h(r1)
            if (r1 != 0) goto L31
            goto L51
        L31:
            android.widget.EditText r1 = r4.e
            android.graphics.drawable.Drawable r1 = defpackage.ie1.h(r1)
            android.graphics.drawable.Drawable r1 = r1.mutate()
            boolean r2 = r4.o()
            if (r2 != 0) goto L49
            androidx.appcompat.widget.AppCompatTextView r2 = r4.p
            if (r2 == 0) goto L4e
            boolean r2 = r4.n
            if (r2 == 0) goto L4e
        L49:
            android.content.res.ColorStateList r4 = r4.C
            if (r4 == 0) goto L4e
            r0 = r4
        L4e:
            r1.setTintList(r0)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.r():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean s() {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.s():boolean");
    }

    public void setBoxBackgroundColor(int i) {
        if (this.V != i) {
            this.V = i;
            this.p0 = i;
            this.r0 = i;
            this.s0 = i;
            c();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(getContext().getColor(i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.p0 = defaultColor;
        this.V = defaultColor;
        this.q0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.r0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.s0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        c();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.P) {
            return;
        }
        this.P = i;
        if (this.e != null) {
            k();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.Q = i;
    }

    public void setBoxCornerFamily(int i) {
        j5 j5VarJ = this.M.j();
        ve0 ve0Var = this.M.e;
        j5VarJ.a = vk5.i(i);
        j5VarJ.e = ve0Var;
        ve0 ve0Var2 = this.M.f;
        j5VarJ.b = vk5.i(i);
        j5VarJ.f = ve0Var2;
        ve0 ve0Var3 = this.M.h;
        j5VarJ.d = vk5.i(i);
        j5VarJ.h = ve0Var3;
        ve0 ve0Var4 = this.M.g;
        j5VarJ.c = vk5.i(i);
        j5VarJ.g = ve0Var4;
        this.M = j5VarJ.a();
        c();
    }

    public void setBoxStrokeColor(int i) {
        if (this.n0 != i) {
            this.n0 = i;
            z();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.l0 = colorStateList.getDefaultColor();
            this.t0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.m0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.n0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.n0 != colorStateList.getDefaultColor()) {
            this.n0 = colorStateList.getDefaultColor();
        }
        z();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.o0 != colorStateList) {
            this.o0 = colorStateList;
            z();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.S = i;
        z();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.T = i;
        z();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.l != z) {
            dk1 dk1Var = this.k;
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.p = appCompatTextView;
                appCompatTextView.setId(com.tombayley.volumepanel.R.id.textinput_counter);
                Typeface typeface = this.c0;
                if (typeface != null) {
                    this.p.setTypeface(typeface);
                }
                this.p.setMaxLines(1);
                dk1Var.a(this.p, 2);
                ((ViewGroup.MarginLayoutParams) this.p.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.tombayley.volumepanel.R.dimen.mtrl_textinput_counter_margin_start));
                q();
                if (this.p != null) {
                    EditText editText = this.e;
                    p(editText != null ? editText.getText() : null);
                }
            } else {
                dk1Var.g(this.p, 2);
                this.p = null;
            }
            this.l = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.m != i) {
            if (i > 0) {
                this.m = i;
            } else {
                this.m = -1;
            }
            if (!this.l || this.p == null) {
                return;
            }
            EditText editText = this.e;
            p(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.q != i) {
            this.q = i;
            q();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            q();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.r != i) {
            this.r = i;
            q();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.z != colorStateList) {
            this.z = colorStateList;
            q();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            r();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            if (o() || (this.p != null && this.n)) {
                r();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.j0 = colorStateList;
        this.k0 = colorStateList;
        if (this.e != null) {
            w(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.c.g.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.c.g.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        rw0 rw0Var = this.c;
        rw0Var.f(i != 0 ? rw0Var.getResources().getText(i) : null);
    }

    public void setEndIconDrawable(int i) {
        rw0 rw0Var = this.c;
        Drawable drawableY = i != 0 ? rx.y(rw0Var.getContext(), i) : null;
        TextInputLayout textInputLayout = rw0Var.a;
        CheckableImageButton checkableImageButton = rw0Var.g;
        checkableImageButton.setImageDrawable(drawableY);
        if (drawableY != null) {
            ll0.f(textInputLayout, checkableImageButton, rw0Var.k, rw0Var.l);
            ll0.J(textInputLayout, checkableImageButton, rw0Var.k);
        }
    }

    public void setEndIconMinSize(int i) {
        rw0 rw0Var = this.c;
        if (i < 0) {
            rw0Var.getClass();
            xw.l("endIconSize cannot be less than 0");
        } else if (i != rw0Var.m) {
            rw0Var.m = i;
            CheckableImageButton checkableImageButton = rw0Var.g;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
            CheckableImageButton checkableImageButton2 = rw0Var.c;
            checkableImageButton2.setMinimumWidth(i);
            checkableImageButton2.setMinimumHeight(i);
        }
    }

    public void setEndIconMode(int i) {
        this.c.g(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        rw0 rw0Var = this.c;
        CheckableImageButton checkableImageButton = rw0Var.g;
        View.OnLongClickListener onLongClickListener = rw0Var.o;
        checkableImageButton.setOnClickListener(onClickListener);
        ll0.M(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        rw0 rw0Var = this.c;
        rw0Var.o = onLongClickListener;
        CheckableImageButton checkableImageButton = rw0Var.g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        ll0.M(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        rw0 rw0Var = this.c;
        rw0Var.n = scaleType;
        rw0Var.g.setScaleType(scaleType);
        rw0Var.c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        rw0 rw0Var = this.c;
        if (rw0Var.k != colorStateList) {
            rw0Var.k = colorStateList;
            ll0.f(rw0Var.a, rw0Var.g, colorStateList, rw0Var.l);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        rw0 rw0Var = this.c;
        if (rw0Var.l != mode) {
            rw0Var.l = mode;
            ll0.f(rw0Var.a, rw0Var.g, rw0Var.k, mode);
        }
    }

    public void setEndIconVisible(boolean z) {
        this.c.h(z);
    }

    public void setError(CharSequence charSequence) {
        dk1 dk1Var = this.k;
        if (!dk1Var.q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            dk1Var.f();
            return;
        }
        dk1Var.c();
        dk1Var.p = charSequence;
        dk1Var.r.setText(charSequence);
        int i = dk1Var.n;
        if (i != 1) {
            dk1Var.o = 1;
        }
        dk1Var.i(i, dk1Var.o, dk1Var.h(dk1Var.r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        dk1 dk1Var = this.k;
        dk1Var.t = i;
        AppCompatTextView appCompatTextView = dk1Var.r;
        if (appCompatTextView != null) {
            appCompatTextView.setAccessibilityLiveRegion(i);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        dk1 dk1Var = this.k;
        dk1Var.s = charSequence;
        AppCompatTextView appCompatTextView = dk1Var.r;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        dk1 dk1Var = this.k;
        TextInputLayout textInputLayout = dk1Var.h;
        if (dk1Var.q == z) {
            return;
        }
        dk1Var.c();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(dk1Var.g);
            dk1Var.r = appCompatTextView;
            appCompatTextView.setId(com.tombayley.volumepanel.R.id.textinput_error);
            dk1Var.r.setTextAlignment(5);
            Typeface typeface = dk1Var.B;
            if (typeface != null) {
                dk1Var.r.setTypeface(typeface);
            }
            int i = dk1Var.u;
            dk1Var.u = i;
            AppCompatTextView appCompatTextView2 = dk1Var.r;
            if (appCompatTextView2 != null) {
                dk1Var.h.n(appCompatTextView2, i);
            }
            ColorStateList colorStateList = dk1Var.v;
            dk1Var.v = colorStateList;
            AppCompatTextView appCompatTextView3 = dk1Var.r;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = dk1Var.s;
            dk1Var.s = charSequence;
            AppCompatTextView appCompatTextView4 = dk1Var.r;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            int i2 = dk1Var.t;
            dk1Var.t = i2;
            AppCompatTextView appCompatTextView5 = dk1Var.r;
            if (appCompatTextView5 != null) {
                appCompatTextView5.setAccessibilityLiveRegion(i2);
            }
            dk1Var.r.setVisibility(4);
            dk1Var.a(dk1Var.r, 0);
        } else {
            dk1Var.f();
            dk1Var.g(dk1Var.r, 0);
            dk1Var.r = null;
            textInputLayout.t();
            textInputLayout.z();
        }
        dk1Var.q = z;
    }

    public void setErrorIconDrawable(int i) {
        rw0 rw0Var = this.c;
        rw0Var.i(i != 0 ? rx.y(rw0Var.getContext(), i) : null);
        ll0.J(rw0Var.a, rw0Var.c, rw0Var.d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        rw0 rw0Var = this.c;
        CheckableImageButton checkableImageButton = rw0Var.c;
        View.OnLongClickListener onLongClickListener = rw0Var.f;
        checkableImageButton.setOnClickListener(onClickListener);
        ll0.M(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        rw0 rw0Var = this.c;
        rw0Var.f = onLongClickListener;
        CheckableImageButton checkableImageButton = rw0Var.c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        ll0.M(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        rw0 rw0Var = this.c;
        if (rw0Var.d != colorStateList) {
            rw0Var.d = colorStateList;
            ll0.f(rw0Var.a, rw0Var.c, colorStateList, rw0Var.e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        rw0 rw0Var = this.c;
        if (rw0Var.e != mode) {
            rw0Var.e = mode;
            ll0.f(rw0Var.a, rw0Var.c, rw0Var.d, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        dk1 dk1Var = this.k;
        dk1Var.u = i;
        AppCompatTextView appCompatTextView = dk1Var.r;
        if (appCompatTextView != null) {
            dk1Var.h.n(appCompatTextView, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        dk1 dk1Var = this.k;
        dk1Var.v = colorStateList;
        AppCompatTextView appCompatTextView = dk1Var.r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.x0 != z) {
            this.x0 = z;
            w(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        dk1 dk1Var = this.k;
        if (zIsEmpty) {
            if (dk1Var.x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!dk1Var.x) {
            setHelperTextEnabled(true);
        }
        dk1Var.c();
        dk1Var.w = charSequence;
        dk1Var.y.setText(charSequence);
        int i = dk1Var.n;
        if (i != 2) {
            dk1Var.o = 2;
        }
        dk1Var.i(i, dk1Var.o, dk1Var.h(dk1Var.y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        dk1 dk1Var = this.k;
        dk1Var.A = colorStateList;
        AppCompatTextView appCompatTextView = dk1Var.y;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        dk1 dk1Var = this.k;
        TextInputLayout textInputLayout = dk1Var.h;
        if (dk1Var.x == z) {
            return;
        }
        dk1Var.c();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(dk1Var.g);
            dk1Var.y = appCompatTextView;
            appCompatTextView.setId(com.tombayley.volumepanel.R.id.textinput_helper_text);
            dk1Var.y.setTextAlignment(5);
            Typeface typeface = dk1Var.B;
            if (typeface != null) {
                dk1Var.y.setTypeface(typeface);
            }
            dk1Var.y.setVisibility(4);
            dk1Var.y.setImportantForAccessibility(2);
            int i = dk1Var.z;
            dk1Var.z = i;
            AppCompatTextView appCompatTextView2 = dk1Var.y;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextAppearance(i);
            }
            ColorStateList colorStateList = dk1Var.A;
            dk1Var.A = colorStateList;
            AppCompatTextView appCompatTextView3 = dk1Var.y;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            dk1Var.a(dk1Var.y, 1);
        } else {
            dk1Var.c();
            int i2 = dk1Var.n;
            if (i2 == 2) {
                dk1Var.o = 0;
            }
            dk1Var.i(i2, dk1Var.o, dk1Var.h(dk1Var.y, ""));
            dk1Var.g(dk1Var.y, 1);
            dk1Var.y = null;
            textInputLayout.t();
            textInputLayout.z();
        }
        dk1Var.x = z;
    }

    public void setHelperTextTextAppearance(int i) {
        dk1 dk1Var = this.k;
        dk1Var.z = i;
        AppCompatTextView appCompatTextView = dk1Var.y;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i);
        }
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setHintAnimationEnabled(boolean z) {
        this.y0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.D) {
            this.D = z;
            if (z) {
                CharSequence hint = this.e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.E)) {
                        setHint(hint);
                    }
                    this.e.setHint((CharSequence) null);
                }
                this.F = true;
            } else {
                this.F = false;
                if (!TextUtils.isEmpty(this.E) && TextUtils.isEmpty(this.e.getHint())) {
                    this.e.setHint(this.E);
                }
                setHintInternal(null);
            }
            if (this.e != null) {
                v();
            }
        }
    }

    public void setHintMaxLines(int i) {
        f50 f50Var = this.w0;
        if (i != f50Var.p0) {
            f50Var.p0 = i;
            f50Var.l(false);
        }
        f50Var.v(i);
        requestLayout();
    }

    public void setHintTextAppearance(int i) {
        f50 f50Var = this.w0;
        f50Var.q(i);
        this.k0 = f50Var.p;
        if (this.e != null) {
            w(false, false);
            v();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.k0 != colorStateList) {
            if (this.j0 == null) {
                this.w0.r(colorStateList);
            }
            this.k0 = colorStateList;
            if (this.e != null) {
                w(false, false);
            }
        }
    }

    public void setLengthCounter(hy3 hy3Var) {
        this.o = hy3Var;
    }

    public void setMaxEms(int i) {
        this.h = i;
        EditText editText = this.e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.j = i;
        EditText editText = this.e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.g = i;
        EditText editText = this.e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.i = i;
        EditText editText = this.e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        rw0 rw0Var = this.c;
        rw0Var.g.setContentDescription(i != 0 ? rw0Var.getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        rw0 rw0Var = this.c;
        rw0Var.g.setImageDrawable(i != 0 ? rx.y(rw0Var.getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        rw0 rw0Var = this.c;
        if (z && rw0Var.i != 1) {
            rw0Var.g(1);
        } else if (z) {
            rw0Var.getClass();
        } else {
            rw0Var.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        rw0 rw0Var = this.c;
        rw0Var.k = colorStateList;
        ll0.f(rw0Var.a, rw0Var.g, colorStateList, rw0Var.l);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        rw0 rw0Var = this.c;
        rw0Var.l = mode;
        ll0.f(rw0Var.a, rw0Var.g, rw0Var.k, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        int i = 1;
        if (this.u == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.u = appCompatTextView;
            appCompatTextView.setId(com.tombayley.volumepanel.R.id.textinput_placeholder);
            this.u.setImportantForAccessibility(1);
            this.u.setAccessibilityLiveRegion(1);
            zy0 zy0VarF = f();
            this.x = zy0VarF;
            zy0VarF.b = 67L;
            this.y = f();
            setPlaceholderTextAppearance(this.w);
            setPlaceholderTextColor(this.v);
            s94.n(this.u, new ke2(i));
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.t) {
                setPlaceholderTextEnabled(true);
            }
            this.s = charSequence;
        }
        EditText editText = this.e;
        x(editText == null ? null : editText.getText());
    }

    public void setPlaceholderTextAppearance(int i) {
        this.w = i;
        AppCompatTextView appCompatTextView = this.u;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.v != colorStateList) {
            this.v = colorStateList;
            AppCompatTextView appCompatTextView = this.u;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        qq3 qq3Var = this.b;
        qq3Var.getClass();
        qq3Var.c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        qq3Var.b.setText(charSequence);
        qq3Var.f();
    }

    public void setPrefixTextAppearance(int i) {
        this.b.b.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.b.b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(oi3 oi3Var) {
        j52 j52Var = this.G;
        if (j52Var == null || j52Var.j() == oi3Var) {
            return;
        }
        this.M = oi3Var;
        c();
    }

    public void setStartIconCheckable(boolean z) {
        this.b.d.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? rx.y(getContext(), i) : null);
    }

    public void setStartIconMinSize(int i) {
        qq3 qq3Var = this.b;
        if (i < 0) {
            qq3Var.getClass();
            xw.l("startIconSize cannot be less than 0");
        } else if (i != qq3Var.g) {
            qq3Var.g = i;
            CheckableImageButton checkableImageButton = qq3Var.d;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        qq3 qq3Var = this.b;
        CheckableImageButton checkableImageButton = qq3Var.d;
        View.OnLongClickListener onLongClickListener = qq3Var.i;
        checkableImageButton.setOnClickListener(onClickListener);
        ll0.M(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        qq3 qq3Var = this.b;
        qq3Var.i = onLongClickListener;
        CheckableImageButton checkableImageButton = qq3Var.d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        ll0.M(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        qq3 qq3Var = this.b;
        qq3Var.h = scaleType;
        qq3Var.d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        qq3 qq3Var = this.b;
        if (qq3Var.e != colorStateList) {
            qq3Var.e = colorStateList;
            ll0.f(qq3Var.a, qq3Var.d, colorStateList, qq3Var.f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        qq3 qq3Var = this.b;
        if (qq3Var.f != mode) {
            qq3Var.f = mode;
            ll0.f(qq3Var.a, qq3Var.d, qq3Var.e, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.b.d(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        rw0 rw0Var = this.c;
        rw0Var.getClass();
        rw0Var.p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        rw0Var.q.setText(charSequence);
        rw0Var.n();
    }

    public void setSuffixTextAppearance(int i) {
        this.c.q.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.c.q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(gy3 gy3Var) {
        EditText editText = this.e;
        if (editText != null) {
            s94.n(editText, gy3Var);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.c0) {
            this.c0 = typeface;
            f50 f50Var = this.w0;
            boolean zT = f50Var.t(typeface);
            boolean z = f50Var.z(typeface);
            if (zT || z) {
                f50Var.l(false);
            }
            dk1 dk1Var = this.k;
            if (typeface != dk1Var.B) {
                dk1Var.B = typeface;
                AppCompatTextView appCompatTextView = dk1Var.r;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = dk1Var.y;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.p;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.e;
        if (editText == null || this.P != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = gr0.a;
        Drawable drawableMutate = background.mutate();
        if (o()) {
            drawableMutate.setColorFilter(ui.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.n && (appCompatTextView = this.p) != null) {
            drawableMutate.setColorFilter(ui.c(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.e.refreshDrawableState();
        }
    }

    public final void u() {
        EditText editText = this.e;
        if (editText == null || this.G == null) {
            return;
        }
        if ((this.J || editText.getBackground() == null) && this.P != 0) {
            this.e.setBackground(getEditTextBoxBackground());
            this.J = true;
        }
    }

    public final void v() {
        if (this.P != 1) {
            FrameLayout frameLayout = this.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iE = e();
            if (iE != layoutParams.topMargin) {
                layoutParams.topMargin = iE;
                frameLayout.requestLayout();
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.e;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.e;
        boolean z4 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.j0;
        f50 f50Var = this.w0;
        if (colorStateList2 != null) {
            f50Var.n(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.j0;
            int colorForState = this.t0;
            if (colorStateList3 != null) {
                colorForState = colorStateList3.getColorForState(new int[]{-16842910}, colorForState);
            }
            f50Var.n(ColorStateList.valueOf(colorForState));
        } else if (o()) {
            AppCompatTextView appCompatTextView2 = this.k.r;
            f50Var.n(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.n && (appCompatTextView = this.p) != null) {
            f50Var.n(appCompatTextView.getTextColors());
        } else if (z4 && (colorStateList = this.k0) != null) {
            f50Var.r(colorStateList);
        }
        rw0 rw0Var = this.c;
        qq3 qq3Var = this.b;
        if (z3 || !this.x0 || (isEnabled() && z4)) {
            if (z2 || this.v0) {
                ValueAnimator valueAnimator = this.z0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.z0.cancel();
                }
                if (z && this.y0) {
                    b(1.0f);
                } else {
                    f50Var.A(1.0f);
                }
                this.v0 = false;
                if (g()) {
                    l();
                }
                EditText editText3 = this.e;
                x(editText3 != null ? editText3.getText() : null);
                qq3Var.j = false;
                qq3Var.f();
                rw0Var.r = false;
                rw0Var.n();
                return;
            }
            return;
        }
        if (z2 || !this.v0) {
            ValueAnimator valueAnimator2 = this.z0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.z0.cancel();
            }
            if (z && this.y0) {
                b(0.0f);
            } else {
                f50Var.A(0.0f);
            }
            if (g() && !((pj0) this.G).H.s.isEmpty() && g()) {
                ((pj0) this.G).E(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.v0 = true;
            AppCompatTextView appCompatTextView3 = this.u;
            if (appCompatTextView3 != null && this.t) {
                appCompatTextView3.setText((CharSequence) null);
                g24.a(this.a, this.y);
                this.u.setVisibility(4);
            }
            qq3Var.j = true;
            qq3Var.f();
            rw0Var.r = true;
            rw0Var.n();
        }
    }

    public final void x(Editable editable) {
        ((tk3) this.o).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.a;
        if (length != 0 || this.v0) {
            AppCompatTextView appCompatTextView = this.u;
            if (appCompatTextView == null || !this.t) {
                return;
            }
            appCompatTextView.setText((CharSequence) null);
            g24.a(frameLayout, this.y);
            this.u.setVisibility(4);
            return;
        }
        if (this.u == null || !this.t || TextUtils.isEmpty(this.s)) {
            return;
        }
        this.u.setText(this.s);
        g24.a(frameLayout, this.x);
        this.u.setVisibility(0);
        this.u.bringToFront();
    }

    public final void y(boolean z, boolean z2) {
        int defaultColor = this.o0.getDefaultColor();
        int colorForState = this.o0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.o0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.U = colorForState2;
        } else if (z2) {
            this.U = colorForState;
        } else {
            this.U = defaultColor;
        }
    }

    public final void z() {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.G == null || this.P == 0) {
            return;
        }
        boolean z = isFocused() || ((editText2 = this.e) != null && editText2.hasFocus());
        boolean z2 = isHovered() || ((editText = this.e) != null && editText.isHovered());
        if (!isEnabled()) {
            this.U = this.t0;
        } else if (o()) {
            if (this.o0 != null) {
                y(z, z2);
            } else {
                this.U = getErrorCurrentTextColors();
            }
        } else if (!this.n || (appCompatTextView = this.p) == null) {
            if (z) {
                this.U = this.n0;
            } else if (z2) {
                this.U = this.m0;
            } else {
                this.U = this.l0;
            }
        } else if (this.o0 != null) {
            y(z, z2);
        } else {
            this.U = appCompatTextView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            r();
        }
        rw0 rw0Var = this.c;
        TextInputLayout textInputLayout = rw0Var.a;
        CheckableImageButton checkableImageButton = rw0Var.g;
        TextInputLayout textInputLayout2 = rw0Var.a;
        rw0Var.l();
        ll0.J(textInputLayout2, rw0Var.c, rw0Var.d);
        ll0.J(textInputLayout2, checkableImageButton, rw0Var.k);
        if (rw0Var.a() instanceof ds0) {
            if (!textInputLayout.o() || checkableImageButton.getDrawable() == null) {
                ll0.f(textInputLayout, checkableImageButton, rw0Var.k, rw0Var.l);
            } else {
                Drawable drawableMutate = checkableImageButton.getDrawable().mutate();
                drawableMutate.setTint(textInputLayout.getErrorCurrentTextColors());
                checkableImageButton.setImageDrawable(drawableMutate);
            }
        }
        qq3 qq3Var = this.b;
        ll0.J(qq3Var.a, qq3Var.d, qq3Var.e);
        if (this.P == 2) {
            int i = this.R;
            if (z && isEnabled()) {
                this.R = this.T;
            } else {
                this.R = this.S;
            }
            if (this.R != i && g() && !this.v0) {
                if (g()) {
                    ((pj0) this.G).E(0.0f, 0.0f, 0.0f, 0.0f);
                }
                l();
            }
        }
        if (this.P == 1) {
            if (!isEnabled()) {
                this.V = this.q0;
            } else if (z2 && !z) {
                this.V = this.s0;
            } else if (z) {
                this.V = this.r0;
            } else {
                this.V = this.p0;
            }
        }
        c();
        if (getEndIconMode() == 3) {
            EditText editText3 = this.e;
            if ((editText3 instanceof AutoCompleteTextView) && editText3.getInputType() == 0) {
                getEndIconView().setFocusable(false);
                getEndIconView().setClickable(false);
            } else {
                getEndIconView().setFocusable(true);
                getEndIconView().setClickable(true);
            }
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.D) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.b.b(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.b.c(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.c.f(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.c.g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.c.g.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.c.i(drawable);
    }

    public void setEndIconDrawable(Drawable drawable) {
        rw0 rw0Var = this.c;
        TextInputLayout textInputLayout = rw0Var.a;
        CheckableImageButton checkableImageButton = rw0Var.g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ll0.f(textInputLayout, checkableImageButton, rw0Var.k, rw0Var.l);
            ll0.J(textInputLayout, checkableImageButton, rw0Var.k);
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tombayley.volumepanel.R.attr.textInputStyle);
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }
}
