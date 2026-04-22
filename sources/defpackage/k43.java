package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k43 extends o62 implements h43 {
    public final String f;
    public final q62 g;
    public boolean h;
    public int j;
    public g43 k;
    public final /* synthetic */ m43 m;
    public int i = -1;
    public int l = -1;

    public k43(m43 m43Var, String str, q62 q62Var) {
        this.m = m43Var;
        this.f = str;
        this.g = q62Var;
    }

    @Override // defpackage.h43
    public final int a() {
        return this.l;
    }

    @Override // defpackage.h43
    public final void b(g43 g43Var) {
        j43 j43Var = new j43();
        this.k = g43Var;
        int i = g43Var.e;
        g43Var.e = i + 1;
        int i2 = g43Var.d;
        g43Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        bundle.putParcelable("routeControllerOptions", this.g.a);
        g43Var.b(11, i2, i, null, bundle);
        g43Var.h.put(i2, j43Var);
        this.l = i;
        if (this.h) {
            g43Var.a(i);
            int i3 = this.i;
            if (i3 >= 0) {
                g43Var.c(this.l, i3);
                this.i = -1;
            }
            int i4 = this.j;
            if (i4 != 0) {
                g43Var.d(this.l, i4);
                this.j = 0;
            }
        }
    }

    @Override // defpackage.h43
    public final void c() {
        g43 g43Var = this.k;
        if (g43Var != null) {
            int i = this.l;
            int i2 = g43Var.d;
            g43Var.d = i2 + 1;
            g43Var.b(4, i2, i, null, null);
            this.k = null;
            this.l = 0;
        }
    }

    @Override // defpackage.p62
    public final void d() {
        m43 m43Var = this.m;
        m43Var.k.remove(this);
        c();
        m43Var.l();
    }

    @Override // defpackage.p62
    public final void e() {
        this.h = true;
        g43 g43Var = this.k;
        if (g43Var != null) {
            g43Var.a(this.l);
        }
    }

    @Override // defpackage.p62
    public final void f(int i) {
        g43 g43Var = this.k;
        if (g43Var != null) {
            g43Var.c(this.l, i);
        } else {
            this.i = i;
            this.j = 0;
        }
    }

    @Override // defpackage.p62
    public final void g() {
        h(0);
    }

    @Override // defpackage.p62
    public final void h(int i) {
        this.h = false;
        g43 g43Var = this.k;
        if (g43Var != null) {
            int i2 = this.l;
            Bundle bundle = new Bundle();
            bundle.putInt("unselectReason", i);
            int i3 = g43Var.d;
            g43Var.d = i3 + 1;
            g43Var.b(6, i3, i2, null, bundle);
        }
    }

    @Override // defpackage.p62
    public final void i(int i) {
        g43 g43Var = this.k;
        if (g43Var != null) {
            g43Var.d(this.l, i);
        } else {
            this.j += i;
        }
    }
}
