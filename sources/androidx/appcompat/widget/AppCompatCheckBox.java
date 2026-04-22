package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import com.tombayley.volumepanel.R;
import defpackage.dz3;
import defpackage.m04;
import defpackage.o04;
import defpackage.rx;
import defpackage.v6;
import defpackage.vj;
import defpackage.xi;
import defpackage.zh;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatCheckBox extends CheckBox implements o04 {
    public final zh a;
    public final v6 b;
    public final vj c;
    public xi d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m04.a(context);
        dz3.a(this, getContext());
        zh zhVar = new zh(this);
        this.a = zhVar;
        zhVar.d(attributeSet, i);
        v6 v6Var = new v6(this);
        this.b = v6Var;
        v6Var.y(attributeSet, i);
        vj vjVar = new vj(this);
        this.c = vjVar;
        vjVar.f(attributeSet, i);
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    private xi getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new xi(this);
        }
        return this.d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        v6 v6Var = this.b;
        if (v6Var != null) {
            v6Var.a();
        }
        vj vjVar = this.c;
        if (vjVar != null) {
            vjVar.b();
        }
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

    @Override // defpackage.o04
    public ColorStateList getSupportButtonTintList() {
        zh zhVar = this.a;
        if (zhVar != null) {
            return (ColorStateList) zhVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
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

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        zh zhVar = this.a;
        if (zhVar != null) {
            if (zhVar.e) {
                zhVar.e = false;
            } else {
                zhVar.e = true;
                zhVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        vj vjVar = this.c;
        if (vjVar != null) {
            vjVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        vj vjVar = this.c;
        if (vjVar != null) {
            vjVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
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

    @Override // defpackage.o04
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        zh zhVar = this.a;
        if (zhVar != null) {
            zhVar.a = colorStateList;
            zhVar.c = true;
            zhVar.a();
        }
    }

    @Override // defpackage.o04
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        zh zhVar = this.a;
        if (zhVar != null) {
            zhVar.b = mode;
            zhVar.d = true;
            zhVar.a();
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

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(rx.y(getContext(), i));
    }

    public AppCompatCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    public AppCompatCheckBox(Context context) {
        this(context, null);
    }
}
