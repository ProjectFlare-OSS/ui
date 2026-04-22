package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import androidx.appcompat.widget.AppCompatSpinner;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mj extends hy1 implements oj {
    public CharSequence C;
    public jj D;
    public final Rect E;
    public int F;
    public final /* synthetic */ AppCompatSpinner G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        this.G = appCompatSpinner;
        this.E = new Rect();
        this.o = appCompatSpinner;
        this.y = true;
        this.z.setFocusable(true);
        this.p = new kj(0, this);
    }

    @Override // defpackage.oj
    public final CharSequence e() {
        return this.C;
    }

    @Override // defpackage.oj
    public final void h(CharSequence charSequence) {
        this.C = charSequence;
    }

    @Override // defpackage.oj
    public final void m(int i) {
        this.F = i;
    }

    @Override // defpackage.oj
    public final void n(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        aj ajVar = this.z;
        boolean zIsShowing = ajVar.isShowing();
        s();
        ajVar.setInputMethodMode(2);
        f();
        tr0 tr0Var = this.c;
        tr0Var.setChoiceMode(1);
        tr0Var.setTextDirection(i);
        tr0Var.setTextAlignment(i2);
        AppCompatSpinner appCompatSpinner = this.G;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        tr0 tr0Var2 = this.c;
        if (ajVar.isShowing() && tr0Var2 != null) {
            tr0Var2.setListSelectionHidden(false);
            tr0Var2.setSelection(selectedItemPosition);
            if (tr0Var2.getChoiceMode() != 0) {
                tr0Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = appCompatSpinner.getViewTreeObserver()) == null) {
            return;
        }
        gj gjVar = new gj(1, this);
        viewTreeObserver.addOnGlobalLayoutListener(gjVar);
        ajVar.setOnDismissListener(new lj(this, gjVar));
    }

    @Override // defpackage.hy1, defpackage.oj
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.D = (jj) listAdapter;
    }

    public final void s() {
        int i;
        aj ajVar = this.z;
        Drawable background = ajVar.getBackground();
        AppCompatSpinner appCompatSpinner = this.G;
        Rect rect = appCompatSpinner.h;
        if (background != null) {
            background.getPadding(rect);
            boolean z = tb4.a;
            i = appCompatSpinner.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = appCompatSpinner.getPaddingLeft();
        int paddingRight = appCompatSpinner.getPaddingRight();
        int width = appCompatSpinner.getWidth();
        int i2 = appCompatSpinner.g;
        if (i2 == -2) {
            int iA = appCompatSpinner.a(this.D, ajVar.getBackground());
            int i3 = (appCompatSpinner.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i3) {
                iA = i3;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        boolean z2 = tb4.a;
        this.f = appCompatSpinner.getLayoutDirection() == 1 ? (((width - paddingRight) - this.e) - this.F) + i : paddingLeft + this.F + i;
    }
}
