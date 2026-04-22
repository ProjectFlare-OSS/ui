package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i00 extends g82 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public boolean A;
    public final Context b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final Handler g;
    public View o;
    public View p;
    public int q;
    public boolean r;
    public boolean s;
    public int t;
    public int u;
    public boolean w;
    public n82 x;
    public ViewTreeObserver y;
    public PopupWindow.OnDismissListener z;
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final gj j = new gj(3, this);
    public final ne k = new ne(1, this);
    public final b93 l = new b93(12, this);
    public int m = 0;
    public int n = 0;
    public boolean v = false;

    public i00(Context context, View view, int i, int i2, boolean z) {
        this.b = context;
        this.o = view;
        this.d = i;
        this.e = i2;
        this.f = z;
        this.q = view.getLayoutDirection() == 1 ? 0 : 1;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.g = new Handler();
    }

    @Override // defpackage.gl3
    public final boolean a() {
        ArrayList arrayList = this.i;
        return arrayList.size() > 0 && ((h00) arrayList.get(0)).a.z.isShowing();
    }

    @Override // defpackage.o82
    public final boolean b(zt3 zt3Var) {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h00 h00Var = (h00) obj;
            if (zt3Var == h00Var.b) {
                h00Var.a.c.requestFocus();
                return true;
            }
        }
        if (!zt3Var.hasVisibleItems()) {
            return false;
        }
        l(zt3Var);
        n82 n82Var = this.x;
        if (n82Var != null) {
            n82Var.l(zt3Var);
        }
        return true;
    }

    @Override // defpackage.o82
    public final boolean c() {
        return false;
    }

    @Override // defpackage.o82
    public final void d(y72 y72Var, boolean z) {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (y72Var == ((h00) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((h00) arrayList.get(i2)).b.c(false);
        }
        h00 h00Var = (h00) arrayList.remove(i);
        y72 y72Var2 = h00Var.b;
        m82 m82Var = h00Var.a;
        aj ajVar = m82Var.z;
        y72Var2.r(this);
        if (this.A) {
            j82.b(ajVar, null);
            ajVar.setAnimationStyle(0);
        }
        m82Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.q = ((h00) arrayList.get(size2 - 1)).c;
        } else {
            this.q = this.o.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((h00) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        n82 n82Var = this.x;
        if (n82Var != null) {
            n82Var.d(y72Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.y.removeGlobalOnLayoutListener(this.j);
            }
            this.y = null;
        }
        this.p.removeOnAttachStateChangeListener(this.k);
        this.z.onDismiss();
    }

    @Override // defpackage.gl3
    public final void dismiss() {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        if (size > 0) {
            h00[] h00VarArr = (h00[]) arrayList.toArray(new h00[size]);
            for (int i = size - 1; i >= 0; i--) {
                h00 h00Var = h00VarArr[i];
                if (h00Var.a.z.isShowing()) {
                    h00Var.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.gl3
    public final void f() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u((y72) obj);
        }
        arrayList.clear();
        View view = this.o;
        this.p = view;
        if (view != null) {
            boolean z = this.y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.y = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.j);
            }
            this.p.addOnAttachStateChangeListener(this.k);
        }
    }

    @Override // defpackage.o82
    public final void g(n82 n82Var) {
        this.x = n82Var;
    }

    @Override // defpackage.o82
    public final void i() {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((h00) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((v72) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.gl3
    public final tr0 j() {
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((h00) arrayList.get(arrayList.size() - 1)).a.c;
    }

    @Override // defpackage.g82
    public final void l(y72 y72Var) {
        y72Var.b(this, this.b);
        if (a()) {
            u(y72Var);
        } else {
            this.h.add(y72Var);
        }
    }

    @Override // defpackage.g82
    public final void n(View view) {
        if (this.o != view) {
            this.o = view;
            this.n = Gravity.getAbsoluteGravity(this.m, view.getLayoutDirection());
        }
    }

    @Override // defpackage.g82
    public final void o(boolean z) {
        this.v = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        h00 h00Var;
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                h00Var = null;
                break;
            }
            h00Var = (h00) arrayList.get(i);
            if (!h00Var.a.z.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (h00Var != null) {
            h00Var.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.g82
    public final void p(int i) {
        if (this.m != i) {
            this.m = i;
            this.n = Gravity.getAbsoluteGravity(i, this.o.getLayoutDirection());
        }
    }

    @Override // defpackage.g82
    public final void q(int i) {
        this.r = true;
        this.t = i;
    }

    @Override // defpackage.g82
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.z = onDismissListener;
    }

    @Override // defpackage.g82
    public final void s(boolean z) {
        this.w = z;
    }

    @Override // defpackage.g82
    public final void t(int i) {
        this.s = true;
        this.u = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(defpackage.y72 r20) {
        /*
            Method dump skipped, instruction units count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i00.u(y72):void");
    }
}
