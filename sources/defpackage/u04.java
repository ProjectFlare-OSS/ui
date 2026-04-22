package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u04 implements o82 {
    public y72 a;
    public b82 b;
    public final /* synthetic */ Toolbar c;

    public u04(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // defpackage.o82
    public final boolean b(zt3 zt3Var) {
        return false;
    }

    @Override // defpackage.o82
    public final boolean c() {
        return false;
    }

    @Override // defpackage.o82
    public final void d(y72 y72Var, boolean z) {
    }

    @Override // defpackage.o82
    public final boolean e(b82 b82Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.i;
        if (callback instanceof e50) {
            ((e50) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.i);
        toolbar.removeView(toolbar.h);
        toolbar.i = null;
        ArrayList arrayList = toolbar.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        b82Var.C = false;
        b82Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // defpackage.o82
    public final boolean h(b82 b82Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.h);
            }
            toolbar.addView(toolbar.h);
        }
        View actionView = b82Var.getActionView();
        toolbar.i = actionView;
        this.b = b82Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.i);
            }
            v04 v04VarH = Toolbar.h();
            v04VarH.a = (toolbar.n & 112) | 8388611;
            v04VarH.b = 2;
            toolbar.i.setLayoutParams(v04VarH);
            toolbar.addView(toolbar.i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((v04) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.E.add(childAt);
            }
        }
        toolbar.requestLayout();
        b82Var.C = true;
        b82Var.n.p(false);
        KeyEvent.Callback callback = toolbar.i;
        if (callback instanceof e50) {
            ((e50) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // defpackage.o82
    public final void i() {
        if (this.b != null) {
            y72 y72Var = this.a;
            if (y72Var != null) {
                int size = y72Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            e(this.b);
        }
    }

    @Override // defpackage.o82
    public final void k(Context context, y72 y72Var) {
        b82 b82Var;
        y72 y72Var2 = this.a;
        if (y72Var2 != null && (b82Var = this.b) != null) {
            y72Var2.d(b82Var);
        }
        this.a = y72Var;
    }
}
