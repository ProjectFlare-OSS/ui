package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mq3 extends c5 implements w72 {
    public Context c;
    public ActionBarContextView d;
    public ly2 e;
    public WeakReference f;
    public boolean g;
    public y72 h;

    @Override // defpackage.c5
    public final void a() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.e.o(this);
    }

    @Override // defpackage.w72
    public final boolean b(y72 y72Var, MenuItem menuItem) {
        return ((o14) this.e.b).F(this, menuItem);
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
        return this.h;
    }

    @Override // defpackage.c5
    public final MenuInflater e() {
        return new su3(this.d.getContext());
    }

    @Override // defpackage.c5
    public final CharSequence f() {
        return this.d.getSubtitle();
    }

    @Override // defpackage.c5
    public final CharSequence g() {
        return this.d.getTitle();
    }

    @Override // defpackage.c5
    public final void h() {
        this.e.r(this, this.h);
    }

    @Override // defpackage.c5
    public final boolean i() {
        return this.d.s;
    }

    @Override // defpackage.c5
    public final void j(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.c5
    public final void k(int i) {
        l(this.c.getString(i));
    }

    @Override // defpackage.c5
    public final void l(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // defpackage.c5
    public final void m(int i) {
        o(this.c.getString(i));
    }

    @Override // defpackage.w72
    public final void n(y72 y72Var) {
        h();
        y4 y4Var = this.d.d;
        if (y4Var != null) {
            y4Var.l();
        }
    }

    @Override // defpackage.c5
    public final void o(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // defpackage.c5
    public final void p(boolean z) {
        this.b = z;
        this.d.setTitleOptional(z);
    }
}
