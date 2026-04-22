package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class wi extends EditText implements ri2 {
    public final v6 a;
    public final vj b;
    public final ly2 c;
    public final xy3 d;
    public final ly2 e;
    public vi f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi(Context context, AttributeSet attributeSet, int i) {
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
        ly2 ly2Var = new ly2(15, false);
        ly2Var.b = this;
        this.c = ly2Var;
        this.d = new xy3();
        ly2 ly2Var2 = new ly2(this);
        this.e = ly2Var2;
        ly2Var2.l(attributeSet, i);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerG = ly2Var2.g(keyListener);
        if (keyListenerG == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerG);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    private vi getSuperCaller() {
        if (this.f == null) {
            this.f = new vi(this);
        }
        return this.f;
    }

    @Override // defpackage.ri2
    public final ud0 a(ud0 ud0Var) {
        this.d.getClass();
        return xy3.a(this, ud0Var);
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

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        ly2 ly2Var;
        if (Build.VERSION.SDK_INT >= 28 || (ly2Var = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) ly2Var.c;
        return textClassifier == null ? pj.a((TextView) ly2Var.b) : textClassifier;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0119 A[PHI: r3
      0x0119: PHI (r3v9 java.lang.String[]) = (r3v4 java.lang.String[]), (r3v10 java.lang.String[]) binds: [B:76:0x012c, B:68:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0133  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r18) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean zA = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && s94.h(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                zA = cj.a(dragEvent, this, activity);
            }
        }
        if (zA) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        rd0 b93Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || s94.h(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                b93Var = new b93(primaryClip, 1);
            } else {
                sd0 sd0Var = new sd0(i);
                sd0Var.b = primaryClip;
                sd0Var.c = 1;
                b93Var = sd0Var;
            }
            b93Var.g(i != 16908322 ? 1 : 0);
            s94.j(this, b93Var.build());
        }
        return true;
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
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        vj vjVar = this.b;
        if (vjVar != null) {
            vjVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        vj vjVar = this.b;
        if (vjVar != null) {
            vjVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(sg0.h0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.w(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.g(keyListener));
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
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        vj vjVar = this.b;
        if (vjVar != null) {
            vjVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        ly2 ly2Var;
        if (Build.VERSION.SDK_INT >= 28 || (ly2Var = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            ly2Var.c = textClassifier;
        }
    }
}
