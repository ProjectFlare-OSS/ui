package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.tombayley.volumepanel.R;
import defpackage.dk;
import defpackage.dz3;
import defpackage.m04;
import defpackage.sg0;
import defpackage.tb4;
import defpackage.v6;
import defpackage.vj;
import defpackage.xi;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatButton extends Button {
    public final v6 a;
    public final vj b;
    public xi c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m04.a(context);
        dz3.a(this, getContext());
        v6 v6Var = new v6(this);
        this.a = v6Var;
        v6Var.y(attributeSet, i);
        vj vjVar = new vj(this);
        this.b = vjVar;
        vjVar.f(attributeSet, i);
        vjVar.b();
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    private xi getEmojiTextViewHelper() {
        if (this.c == null) {
            this.c = new xi(this);
        }
        return this.c;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        v6 v6Var = this.a;
        if (v6Var != null) {
            v6Var.a();
        }
        vj vjVar = this.b;
        if (vjVar != null) {
            vjVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (tb4.c) {
            return super.getAutoSizeMaxTextSize();
        }
        vj vjVar = this.b;
        if (vjVar != null) {
            return Math.round(vjVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (tb4.c) {
            return super.getAutoSizeMinTextSize();
        }
        vj vjVar = this.b;
        if (vjVar != null) {
            return Math.round(vjVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (tb4.c) {
            return super.getAutoSizeStepGranularity();
        }
        vj vjVar = this.b;
        if (vjVar != null) {
            return Math.round(vjVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (tb4.c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        vj vjVar = this.b;
        return vjVar != null ? vjVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (tb4.c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        vj vjVar = this.b;
        if (vjVar != null) {
            return vjVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return sg0.g0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        v6 v6Var = this.a;
        if (v6Var != null) {
            return v6Var.u();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        v6 v6Var = this.a;
        if (v6Var != null) {
            return v6Var.v();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        vj vjVar = this.b;
        if (vjVar == null || tb4.c) {
            return;
        }
        vjVar.i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        vj vjVar = this.b;
        if (vjVar != null) {
            dk dkVar = vjVar.i;
            if (tb4.c || !dkVar.f()) {
                return;
            }
            dkVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (tb4.c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        vj vjVar = this.b;
        if (vjVar != null) {
            vjVar.h(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (tb4.c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        vj vjVar = this.b;
        if (vjVar != null) {
            vjVar.i(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (tb4.c) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        vj vjVar = this.b;
        if (vjVar != null) {
            vjVar.j(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        v6 v6Var = this.a;
        if (v6Var != null) {
            v6Var.A();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        v6 v6Var = this.a;
        if (v6Var != null) {
            v6Var.B(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(sg0.h0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        vj vjVar = this.b;
        if (vjVar != null) {
            vjVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        v6 v6Var = this.a;
        if (v6Var != null) {
            v6Var.G(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        v6 v6Var = this.a;
        if (v6Var != null) {
            v6Var.H(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        vj vjVar = this.b;
        vjVar.k(colorStateList);
        vjVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        vj vjVar = this.b;
        vjVar.l(mode);
        vjVar.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        vj vjVar = this.b;
        if (vjVar != null) {
            vjVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        boolean z = tb4.c;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        vj vjVar = this.b;
        if (vjVar != null) {
            dk dkVar = vjVar.i;
            if (z || dkVar.f()) {
                return;
            }
            dkVar.g(i, f);
        }
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    public AppCompatButton(Context context) {
        this(context, null);
    }
}
