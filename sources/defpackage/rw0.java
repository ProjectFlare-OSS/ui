package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.tombayley.volumepanel.R;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rw0 extends LinearLayout {
    public final TextInputLayout a;
    public final FrameLayout b;
    public final CheckableImageButton c;
    public ColorStateList d;
    public PorterDuff.Mode e;
    public View.OnLongClickListener f;
    public final CheckableImageButton g;
    public final qw0 h;
    public int i;
    public final LinkedHashSet j;
    public ColorStateList k;
    public PorterDuff.Mode l;
    public int m;
    public ImageView.ScaleType n;
    public View.OnLongClickListener o;
    public CharSequence p;
    public final AppCompatTextView q;
    public boolean r;
    public EditText s;
    public final AccessibilityManager t;
    public AccessibilityManager.TouchExplorationStateChangeListener u;
    public final ow0 v;

    public rw0(TextInputLayout textInputLayout, jo2 jo2Var) {
        super(textInputLayout.getContext());
        final int i = 0;
        this.i = 0;
        this.j = new LinkedHashSet();
        this.v = new ow0(this, 0);
        pw0 pw0Var = new pw0(this);
        this.t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(R.layout.design_text_input_end_icon, (ViewGroup) this, false);
        checkableImageButton.setId(R.id.text_input_error_icon);
        if (mk5.N(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        this.c = checkableImageButton;
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) layoutInflaterFrom.inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout, false);
        checkableImageButton2.setId(R.id.text_input_end_icon);
        if (mk5.N(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams()).setMarginStart(0);
        }
        this.g = checkableImageButton2;
        this.h = new qw0(this, jo2Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.q = appCompatTextView;
        TypedArray typedArray = (TypedArray) jo2Var.b;
        if (typedArray.hasValue(38)) {
            this.d = mk5.G(getContext(), jo2Var, 38);
        }
        if (typedArray.hasValue(39)) {
            this.e = z34.I(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            i(jo2Var.q(37));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        checkableImageButton.setImportantForAccessibility(2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setCheckable(false);
        checkableImageButton.setFocusable(false);
        if (!typedArray.hasValue(54)) {
            if (typedArray.hasValue(32)) {
                this.k = mk5.G(getContext(), jo2Var, 32);
            }
            if (typedArray.hasValue(33)) {
                this.l = z34.I(typedArray.getInt(33, -1), null);
            }
        }
        final int i2 = 1;
        if (typedArray.hasValue(30)) {
            g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27)) {
                f(typedArray.getText(27));
            }
            checkableImageButton2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(54)) {
            if (typedArray.hasValue(55)) {
                this.k = mk5.G(getContext(), jo2Var, 55);
            }
            if (typedArray.hasValue(56)) {
                this.l = z34.I(typedArray.getInt(56, -1), null);
            }
            g(typedArray.getBoolean(54, false) ? 1 : 0);
            f(typedArray.getText(52));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            xw.l("endIconSize cannot be less than 0");
            throw null;
        }
        if (dimensionPixelSize != this.m) {
            this.m = dimensionPixelSize;
            checkableImageButton2.setMinimumWidth(dimensionPixelSize);
            checkableImageButton2.setMinimumHeight(dimensionPixelSize);
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType scaleTypeR = ll0.r(typedArray.getInt(31, -1));
            this.n = scaleTypeR;
            checkableImageButton2.setScaleType(scaleTypeR);
            checkableImageButton.setScaleType(scaleTypeR);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_suffix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        appCompatTextView.setAccessibilityLiveRegion(1);
        appCompatTextView.setTextAppearance(typedArray.getResourceId(73, 0));
        if (typedArray.hasValue(74)) {
            appCompatTextView.setTextColor(jo2Var.o(74));
        }
        CharSequence text = typedArray.getText(72);
        this.p = TextUtils.isEmpty(text) ? null : text;
        appCompatTextView.setText(text);
        n();
        frameLayout.addView(checkableImageButton2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButton);
        checkableImageButton.setOnFocusableChangedListener(new k20(this) { // from class: nw0
            public final /* synthetic */ rw0 b;

            {
                this.b = this;
            }

            @Override // defpackage.k20
            public final void a() {
                int i3 = i;
                rw0 rw0Var = this.b;
                switch (i3) {
                    case 0:
                        CheckableImageButton checkableImageButton3 = rw0Var.c;
                        ll0.R(checkableImageButton3, rw0Var.f, checkableImageButton3.getContentDescription());
                        break;
                    default:
                        CheckableImageButton checkableImageButton4 = rw0Var.g;
                        ll0.R(checkableImageButton4, rw0Var.o, checkableImageButton4.getContentDescription());
                        break;
                }
            }
        });
        checkableImageButton2.setOnFocusableChangedListener(new k20(this) { // from class: nw0
            public final /* synthetic */ rw0 b;

            {
                this.b = this;
            }

            @Override // defpackage.k20
            public final void a() {
                int i3 = i2;
                rw0 rw0Var = this.b;
                switch (i3) {
                    case 0:
                        CheckableImageButton checkableImageButton3 = rw0Var.c;
                        ll0.R(checkableImageButton3, rw0Var.f, checkableImageButton3.getContentDescription());
                        break;
                    default:
                        CheckableImageButton checkableImageButton4 = rw0Var.g;
                        ll0.R(checkableImageButton4, rw0Var.o, checkableImageButton4.getContentDescription());
                        break;
                }
            }
        });
        textInputLayout.f0.add(pw0Var);
        if (textInputLayout.e != null) {
            pw0Var.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new ne(2, this));
    }

    public final sw0 a() {
        sw0 fh0Var;
        int i = this.i;
        qw0 qw0Var = this.h;
        SparseArray sparseArray = qw0Var.a;
        sw0 sw0Var = (sw0) sparseArray.get(i);
        if (sw0Var != null) {
            return sw0Var;
        }
        rw0 rw0Var = qw0Var.b;
        if (i != -1) {
            int i2 = 1;
            if (i == 0) {
                fh0Var = new fh0(rw0Var, i2);
            } else if (i == 1) {
                fh0Var = new wq2(rw0Var, qw0Var.d);
            } else if (i == 2) {
                fh0Var = new b40(rw0Var);
            } else {
                if (i != 3) {
                    xw.l(pk4.k(i, "Invalid end icon mode: "));
                    return null;
                }
                fh0Var = new ds0(rw0Var);
            }
        } else {
            fh0Var = new fh0(rw0Var, 0);
        }
        sparseArray.append(i, fh0Var);
        return fh0Var;
    }

    public final int b() {
        int marginStart;
        if (c() || d()) {
            CheckableImageButton checkableImageButton = this.g;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        return this.q.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean c() {
        return this.b.getVisibility() == 0 && this.g.getVisibility() == 0;
    }

    public final boolean d() {
        return this.c.getVisibility() == 0;
    }

    public final void e(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean z3;
        sw0 sw0VarA = a();
        boolean zJ = sw0VarA.j();
        CheckableImageButton checkableImageButton = this.g;
        boolean z4 = true;
        if (!zJ || (z3 = checkableImageButton.d) == sw0VarA.k()) {
            z2 = false;
        } else {
            checkableImageButton.setChecked(!z3);
            z2 = true;
        }
        if (!(sw0VarA instanceof ds0) || (zIsActivated = checkableImageButton.isActivated()) == ((ds0) sw0VarA).l) {
            z4 = z2;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z || z4) {
            ll0.J(this.a, checkableImageButton, this.k);
        }
    }

    public final void f(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
            ll0.R(checkableImageButton, this.o, charSequence);
        }
    }

    public final void g(int i) {
        if (this.i == i) {
            return;
        }
        sw0 sw0VarA = a();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.u;
        AccessibilityManager accessibilityManager = this.t;
        if (touchExplorationStateChangeListener != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        }
        this.u = null;
        sw0VarA.r();
        this.i = i;
        Iterator it = this.j.iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
        h(i != 0);
        sw0 sw0VarA2 = a();
        int iD = this.h.c;
        if (iD == 0) {
            iD = sw0VarA2.d();
        }
        Drawable drawableY = iD != 0 ? rx.y(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.g;
        checkableImageButton.setImageDrawable(drawableY);
        TextInputLayout textInputLayout = this.a;
        if (drawableY != null) {
            ll0.f(textInputLayout, checkableImageButton, this.k, this.l);
            ll0.J(textInputLayout, checkableImageButton, this.k);
        }
        checkableImageButton.setCheckable(sw0VarA2.j());
        if (!sw0VarA2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        sw0VarA2.q();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListenerH = sw0VarA2.h();
        this.u = touchExplorationStateChangeListenerH;
        if (touchExplorationStateChangeListenerH != null && accessibilityManager != null && isAttachedToWindow()) {
            accessibilityManager.addTouchExplorationStateChangeListener(this.u);
        }
        View.OnClickListener onClickListenerF = sw0VarA2.f();
        View.OnLongClickListener onLongClickListener = this.o;
        checkableImageButton.setOnClickListener(onClickListenerF);
        ll0.M(checkableImageButton, onLongClickListener);
        int iC = sw0VarA2.c();
        f(iC != 0 ? getResources().getText(iC) : null);
        EditText editText = this.s;
        if (editText != null) {
            sw0VarA2.l(editText);
            j(sw0VarA2);
        }
        ll0.f(textInputLayout, checkableImageButton, this.k, this.l);
        e(true);
    }

    public final void h(boolean z) {
        if (c() != z) {
            this.g.setVisibility(z ? 0 : 8);
            k();
            m();
            this.a.s();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        ll0.f(this.a, checkableImageButton, this.d, this.e);
    }

    public final void j(sw0 sw0Var) {
        if (this.s == null) {
            return;
        }
        if (sw0Var.e() != null) {
            this.s.setOnFocusChangeListener(sw0Var.e());
        }
        if (sw0Var.g() != null) {
            this.g.setOnFocusChangeListener(sw0Var.g());
        }
    }

    public final void k() {
        this.b.setVisibility((this.g.getVisibility() != 0 || d()) ? 8 : 0);
        setVisibility((c() || d() || ((this.p == null || this.r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.k.q && textInputLayout.o()) ? 0 : 8);
        k();
        m();
        if (this.i != 0) {
            return;
        }
        textInputLayout.s();
    }

    public final void m() {
        TextInputLayout textInputLayout = this.a;
        if (textInputLayout.e == null) {
            return;
        }
        this.q.setPaddingRelative(getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), textInputLayout.e.getPaddingTop(), (c() || d()) ? 0 : textInputLayout.e.getPaddingEnd(), textInputLayout.e.getPaddingBottom());
    }

    public final void n() {
        AppCompatTextView appCompatTextView = this.q;
        int visibility = appCompatTextView.getVisibility();
        int i = (this.p == null || this.r) ? 8 : 0;
        if (visibility != i) {
            a().o(i == 0);
        }
        k();
        appCompatTextView.setVisibility(i);
        this.a.s();
    }
}
