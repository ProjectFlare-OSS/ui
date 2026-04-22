package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t4 extends o61 {
    public final /* synthetic */ int j = 0;
    public final /* synthetic */ View k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.k = actionMenuItemView;
    }

    @Override // defpackage.o61
    public final gl3 b() {
        v4 v4Var;
        int i = this.j;
        View view = this.k;
        switch (i) {
            case 0:
                u4 u4Var = ((ActionMenuItemView) view).m;
                if (u4Var == null || (v4Var = ((w4) u4Var).a.t) == null) {
                    return null;
                }
                return v4Var.a();
            default:
                v4 v4Var2 = ((x4) view).d.s;
                if (v4Var2 == null) {
                    return null;
                }
                return v4Var2.a();
        }
    }

    @Override // defpackage.o61
    public final boolean c() {
        gl3 gl3VarB;
        int i = this.j;
        View view = this.k;
        switch (i) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                x72 x72Var = actionMenuItemView.k;
                if (x72Var == null || !x72Var.a(actionMenuItemView.h) || (gl3VarB = b()) == null || !gl3VarB.a()) {
                }
                break;
            default:
                ((x4) view).d.l();
                break;
        }
        return true;
    }

    @Override // defpackage.o61
    public boolean d() {
        switch (this.j) {
            case 1:
                y4 y4Var = ((x4) this.k).d;
                if (y4Var.u != null) {
                    return false;
                }
                y4Var.f();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(x4 x4Var, x4 x4Var2) {
        super(x4Var2);
        this.k = x4Var;
    }
}
