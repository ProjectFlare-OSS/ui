package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pq3 extends g82 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context b;
    public final y72 c;
    public final v72 d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;
    public final m82 i;
    public PopupWindow.OnDismissListener l;
    public View m;
    public View n;
    public n82 o;
    public ViewTreeObserver p;
    public boolean q;
    public boolean r;
    public int s;
    public boolean u;
    public final gj j = new gj(5, this);
    public final ne k = new ne(7, this);
    public int t = 0;

    public pq3(int i, int i2, y72 y72Var, Context context, View view, boolean z) {
        this.b = context;
        this.c = y72Var;
        this.e = z;
        this.d = new v72(y72Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.g = i;
        this.h = i2;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.m = view;
        this.i = new m82(context, null, i, i2);
        y72Var.b(this, context);
    }

    @Override // defpackage.gl3
    public final boolean a() {
        return !this.q && this.i.z.isShowing();
    }

    @Override // defpackage.o82
    public final boolean b(zt3 zt3Var) {
        boolean z;
        if (zt3Var.hasVisibleItems()) {
            i82 i82Var = new i82(this.g, this.h, zt3Var, this.b, this.n, this.e);
            n82 n82Var = this.o;
            i82Var.i = n82Var;
            g82 g82Var = i82Var.j;
            if (g82Var != null) {
                g82Var.g(n82Var);
            }
            int size = zt3Var.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = zt3Var.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            i82Var.h = z;
            g82 g82Var2 = i82Var.j;
            if (g82Var2 != null) {
                g82Var2.o(z);
            }
            i82Var.k = this.l;
            this.l = null;
            this.c.c(false);
            m82 m82Var = this.i;
            int width = m82Var.f;
            int iO = m82Var.o();
            if ((Gravity.getAbsoluteGravity(this.t, this.m.getLayoutDirection()) & 7) == 5) {
                width += this.m.getWidth();
            }
            if (!i82Var.b()) {
                if (i82Var.f != null) {
                    i82Var.d(width, iO, true, true);
                }
            }
            n82 n82Var2 = this.o;
            if (n82Var2 != null) {
                n82Var2.l(zt3Var);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.o82
    public final boolean c() {
        return false;
    }

    @Override // defpackage.o82
    public final void d(y72 y72Var, boolean z) {
        if (y72Var != this.c) {
            return;
        }
        dismiss();
        n82 n82Var = this.o;
        if (n82Var != null) {
            n82Var.d(y72Var, z);
        }
    }

    @Override // defpackage.gl3
    public final void dismiss() {
        if (a()) {
            this.i.dismiss();
        }
    }

    @Override // defpackage.gl3
    public final void f() {
        View view;
        if (a()) {
            return;
        }
        if (this.q || (view = this.m) == null) {
            xw.p("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.n = view;
        m82 m82Var = this.i;
        aj ajVar = m82Var.z;
        aj ajVar2 = m82Var.z;
        ajVar.setOnDismissListener(this);
        m82Var.p = this;
        m82Var.y = true;
        ajVar2.setFocusable(true);
        View view2 = this.n;
        boolean z = this.p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.p = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.j);
        }
        view2.addOnAttachStateChangeListener(this.k);
        m82Var.o = view2;
        m82Var.l = this.t;
        boolean z2 = this.r;
        Context context = this.b;
        v72 v72Var = this.d;
        if (!z2) {
            this.s = g82.m(v72Var, context, this.f);
            this.r = true;
        }
        m82Var.r(this.s);
        ajVar2.setInputMethodMode(2);
        Rect rect = this.a;
        m82Var.x = rect != null ? new Rect(rect) : null;
        m82Var.f();
        tr0 tr0Var = m82Var.c;
        tr0Var.setOnKeyListener(this);
        if (this.u) {
            y72 y72Var = this.c;
            if (y72Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) tr0Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(y72Var.m);
                }
                frameLayout.setEnabled(false);
                tr0Var.addHeaderView(frameLayout, null, false);
            }
        }
        m82Var.p(v72Var);
        m82Var.f();
    }

    @Override // defpackage.o82
    public final void g(n82 n82Var) {
        this.o = n82Var;
    }

    @Override // defpackage.o82
    public final void i() {
        this.r = false;
        v72 v72Var = this.d;
        if (v72Var != null) {
            v72Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.gl3
    public final tr0 j() {
        return this.i.c;
    }

    @Override // defpackage.g82
    public final void l(y72 y72Var) {
    }

    @Override // defpackage.g82
    public final void n(View view) {
        this.m = view;
    }

    @Override // defpackage.g82
    public final void o(boolean z) {
        this.d.c = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.q = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.p = this.n.getViewTreeObserver();
            }
            this.p.removeGlobalOnLayoutListener(this.j);
            this.p = null;
        }
        this.n.removeOnAttachStateChangeListener(this.k);
        PopupWindow.OnDismissListener onDismissListener = this.l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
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
        this.t = i;
    }

    @Override // defpackage.g82
    public final void q(int i) {
        this.i.f = i;
    }

    @Override // defpackage.g82
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.l = onDismissListener;
    }

    @Override // defpackage.g82
    public final void s(boolean z) {
        this.u = z;
    }

    @Override // defpackage.g82
    public final void t(int i) {
        this.i.l(i);
    }
}
