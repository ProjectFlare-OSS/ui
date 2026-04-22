package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yh extends CheckedTextView {
    public final zh a;
    public final v6 b;
    public final vj c;
    public xi d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        m04.a(context);
        dz3.a(this, getContext());
        vj vjVar = new vj(this);
        this.c = vjVar;
        vjVar.f(attributeSet, R.attr.checkedTextViewStyle);
        vjVar.b();
        v6 v6Var = new v6(this);
        this.b = v6Var;
        v6Var.y(attributeSet, R.attr.checkedTextViewStyle);
        this.a = new zh(this);
        Context context2 = getContext();
        int[] iArr = w03.l;
        jo2 jo2VarV = jo2.v(R.attr.checkedTextViewStyle, 0, context2, attributeSet, iArr);
        TypedArray typedArray = (TypedArray) jo2VarV.b;
        s94.m(this, getContext(), iArr, attributeSet, (TypedArray) jo2VarV.b, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(rx.y(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(rx.y(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(rx.y(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(jo2VarV.o(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(gr0.c(typedArray.getInt(3, -1), null));
            }
            jo2VarV.A();
            getEmojiTextViewHelper().b(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            jo2VarV.A();
            throw th;
        }
    }

    private xi getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new xi(this);
        }
        return this.d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        vj vjVar = this.c;
        if (vjVar != null) {
            vjVar.b();
        }
        v6 v6Var = this.b;
        if (v6Var != null) {
            v6Var.a();
        }
        zh zhVar = this.a;
        if (zhVar != null) {
            zhVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return sg0.g0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        v6 v6Var = this.b;
        if (v6Var != null) {
            return v6Var.u();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        v6 v6Var = this.b;
        if (v6Var != null) {
            return v6Var.v();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        zh zhVar = this.a;
        if (zhVar != null) {
            return (ColorStateList) zhVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        zh zhVar = this.a;
        if (zhVar != null) {
            return (PorterDuff.Mode) zhVar.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        ow.B(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        v6 v6Var = this.b;
        if (v6Var != null) {
            v6Var.A();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        v6 v6Var = this.b;
        if (v6Var != null) {
            v6Var.B(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        zh zhVar = this.a;
        if (zhVar != null) {
            if (zhVar.e) {
                zhVar.e = false;
            } else {
                zhVar.e = true;
                zhVar.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        vj vjVar = this.c;
        if (vjVar != null) {
            vjVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        vj vjVar = this.c;
        if (vjVar != null) {
            vjVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(sg0.h0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        v6 v6Var = this.b;
        if (v6Var != null) {
            v6Var.G(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        v6 v6Var = this.b;
        if (v6Var != null) {
            v6Var.H(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        zh zhVar = this.a;
        if (zhVar != null) {
            zhVar.a = colorStateList;
            zhVar.c = true;
            zhVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        zh zhVar = this.a;
        if (zhVar != null) {
            zhVar.b = mode;
            zhVar.d = true;
            zhVar.b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        vj vjVar = this.c;
        vjVar.k(colorStateList);
        vjVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        vj vjVar = this.c;
        vjVar.l(mode);
        vjVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        vj vjVar = this.c;
        if (vjVar != null) {
            vjVar.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(rx.y(getContext(), i));
    }
}
