package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zt3 extends y72 implements SubMenu {
    public final b82 A;
    public final y72 z;

    public zt3(Context context, y72 y72Var, b82 b82Var) {
        super(context);
        this.z = y72Var;
        this.A = b82Var;
    }

    @Override // defpackage.y72
    public final boolean d(b82 b82Var) {
        return this.z.d(b82Var);
    }

    @Override // defpackage.y72
    public final boolean e(y72 y72Var, MenuItem menuItem) {
        return super.e(y72Var, menuItem) || this.z.e(y72Var, menuItem);
    }

    @Override // defpackage.y72
    public final boolean f(b82 b82Var) {
        return this.z.f(b82Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // defpackage.y72
    public final String j() {
        b82 b82Var = this.A;
        int i = b82Var != null ? b82Var.a : 0;
        if (i == 0) {
            return null;
        }
        return pk4.k(i, "android:menu:actionviewstates:");
    }

    @Override // defpackage.y72
    public final y72 k() {
        return this.z.k();
    }

    @Override // defpackage.y72
    public final boolean m() {
        return this.z.m();
    }

    @Override // defpackage.y72
    public final boolean n() {
        return this.z.n();
    }

    @Override // defpackage.y72
    public final boolean o() {
        return this.z.o();
    }

    @Override // defpackage.y72, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // defpackage.y72, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
