package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class td4 extends c5 implements w72 {
    public final Context c;
    public final y72 d;
    public ly2 e;
    public WeakReference f;
    public final /* synthetic */ ud4 g;

    public td4(ud4 ud4Var, Context context, ly2 ly2Var) {
        this.g = ud4Var;
        this.c = context;
        this.e = ly2Var;
        y72 y72Var = new y72(context);
        y72Var.l = 1;
        this.d = y72Var;
        y72Var.e = this;
    }

    @Override // defpackage.c5
    public final void a() {
        ud4 ud4Var = this.g;
        if (ud4Var.i != this) {
            return;
        }
        if (ud4Var.p) {
            ud4Var.j = this;
            ud4Var.k = this.e;
        } else {
            this.e.o(this);
        }
        this.e = null;
        ud4Var.a(false);
        ActionBarContextView actionBarContextView = ud4Var.f;
        if (actionBarContextView.k == null) {
            actionBarContextView.e();
        }
        ud4Var.c.setHideOnContentScrollEnabled(ud4Var.u);
        ud4Var.i = null;
    }

    @Override // defpackage.w72
    public final boolean b(y72 y72Var, MenuItem menuItem) {
        ly2 ly2Var = this.e;
        if (ly2Var != null) {
            return ((o14) ly2Var.b).F(this, menuItem);
        }
        return false;
    }

    @Override // defpackage.c5
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.c5
    public final y72 d() {
        return this.d;
    }

    @Override // defpackage.c5
    public final MenuInflater e() {
        return new su3(this.c);
    }

    @Override // defpackage.c5
    public final CharSequence f() {
        return this.g.f.getSubtitle();
    }

    @Override // defpackage.c5
    public final CharSequence g() {
        return this.g.f.getTitle();
    }

    @Override // defpackage.c5
    public final void h() {
        if (this.g.i != this) {
            return;
        }
        y72 y72Var = this.d;
        y72Var.w();
        try {
            this.e.r(this, y72Var);
        } finally {
            y72Var.v();
        }
    }

    @Override // defpackage.c5
    public final boolean i() {
        return this.g.f.s;
    }

    @Override // defpackage.c5
    public final void j(View view) {
        this.g.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override // defpackage.c5
    public final void k(int i) {
        l(this.g.a.getResources().getString(i));
    }

    @Override // defpackage.c5
    public final void l(CharSequence charSequence) {
        this.g.f.setSubtitle(charSequence);
    }

    @Override // defpackage.c5
    public final void m(int i) {
        o(this.g.a.getResources().getString(i));
    }

    @Override // defpackage.w72
    public final void n(y72 y72Var) {
        if (this.e == null) {
            return;
        }
        h();
        y4 y4Var = this.g.f.d;
        if (y4Var != null) {
            y4Var.l();
        }
    }

    @Override // defpackage.c5
    public final void o(CharSequence charSequence) {
        this.g.f.setTitle(charSequence);
    }

    @Override // defpackage.c5
    public final void p(boolean z) {
        this.b = z;
        this.g.f.setTitleOptional(z);
    }
}
