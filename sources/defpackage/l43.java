package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l43 extends p62 implements h43 {
    public final String a;
    public final String b;
    public final q62 c;
    public boolean d;
    public int e = -1;
    public int f;
    public g43 g;
    public int h;
    public final /* synthetic */ m43 i;

    public l43(m43 m43Var, String str, String str2, q62 q62Var) {
        this.i = m43Var;
        this.a = str;
        this.b = str2;
        this.c = q62Var;
    }

    @Override // defpackage.h43
    public final int a() {
        return this.h;
    }

    @Override // defpackage.h43
    public final void b(g43 g43Var) {
        this.g = g43Var;
        int i = g43Var.e;
        g43Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        bundle.putParcelable("routeControllerOptions", this.c.a);
        int i2 = g43Var.d;
        g43Var.d = i2 + 1;
        g43Var.b(3, i2, i, null, bundle);
        this.h = i;
        if (this.d) {
            g43Var.a(i);
            int i3 = this.e;
            if (i3 >= 0) {
                g43Var.c(this.h, i3);
                this.e = -1;
            }
            int i4 = this.f;
            if (i4 != 0) {
                g43Var.d(this.h, i4);
                this.f = 0;
            }
        }
    }

    @Override // defpackage.h43
    public final void c() {
        g43 g43Var = this.g;
        if (g43Var != null) {
            int i = this.h;
            int i2 = g43Var.d;
            g43Var.d = i2 + 1;
            g43Var.b(4, i2, i, null, null);
            this.g = null;
            this.h = 0;
        }
    }

    @Override // defpackage.p62
    public final void d() {
        m43 m43Var = this.i;
        m43Var.k.remove(this);
        c();
        m43Var.l();
    }

    @Override // defpackage.p62
    public final void e() {
        this.d = true;
        g43 g43Var = this.g;
        if (g43Var != null) {
            g43Var.a(this.h);
        }
    }

    @Override // defpackage.p62
    public final void f(int i) {
        g43 g43Var = this.g;
        if (g43Var != null) {
            g43Var.c(this.h, i);
        } else {
            this.e = i;
            this.f = 0;
        }
    }

    @Override // defpackage.p62
    public final void g() {
        h(0);
    }

    @Override // defpackage.p62
    public final void h(int i) {
        this.d = false;
        g43 g43Var = this.g;
        if (g43Var != null) {
            int i2 = this.h;
            Bundle bundle = new Bundle();
            bundle.putInt("unselectReason", i);
            int i3 = g43Var.d;
            g43Var.d = i3 + 1;
            g43Var.b(6, i3, i2, null, bundle);
        }
    }

    @Override // defpackage.p62
    public final void i(int i) {
        g43 g43Var = this.g;
        if (g43Var != null) {
            g43Var.d(this.h, i);
        } else {
            this.f += i;
        }
    }
}
