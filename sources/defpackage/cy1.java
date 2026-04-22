package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cy1 implements o82, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public y72 c;
    public ExpandedMenuView d;
    public n82 e;
    public by1 f;

    public cy1(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // defpackage.o82
    public final boolean b(zt3 zt3Var) {
        boolean zHasVisibleItems = zt3Var.hasVisibleItems();
        Context context = zt3Var.a;
        if (!zHasVisibleItems) {
            return false;
        }
        z72 z72Var = new z72();
        z72Var.a = zt3Var;
        y75 y75Var = new y75(context, 1, (byte) 0);
        wa waVar = (wa) y75Var.c;
        cy1 cy1Var = new cy1(waVar.a);
        z72Var.c = cy1Var;
        cy1Var.e = z72Var;
        zt3Var.b(cy1Var, context);
        cy1 cy1Var2 = z72Var.c;
        if (cy1Var2.f == null) {
            cy1Var2.f = new by1(cy1Var2);
        }
        waVar.r = cy1Var2.f;
        waVar.s = z72Var;
        View view = zt3Var.o;
        if (view != null) {
            waVar.e = view;
        } else {
            waVar.c = zt3Var.n;
            waVar.d = zt3Var.m;
        }
        waVar.p = z72Var;
        ab abVarD = y75Var.d();
        z72Var.b = abVarD;
        abVarD.setOnDismissListener(z72Var);
        WindowManager.LayoutParams attributes = z72Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        z72Var.b.show();
        n82 n82Var = this.e;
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
        n82 n82Var = this.e;
        if (n82Var != null) {
            n82Var.d(y72Var, z);
        }
    }

    @Override // defpackage.o82
    public final boolean e(b82 b82Var) {
        return false;
    }

    @Override // defpackage.o82
    public final void g(n82 n82Var) {
        throw null;
    }

    @Override // defpackage.o82
    public final boolean h(b82 b82Var) {
        return false;
    }

    @Override // defpackage.o82
    public final void i() {
        by1 by1Var = this.f;
        if (by1Var != null) {
            by1Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.o82
    public final void k(Context context, y72 y72Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = y72Var;
        by1 by1Var = this.f;
        if (by1Var != null) {
            by1Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
