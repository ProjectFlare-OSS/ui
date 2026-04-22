package defpackage;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ab4 extends me0 {
    public bb4 a;
    public int b = 0;

    public ab4() {
    }

    @Override // defpackage.me0
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        x(coordinatorLayout, view, i);
        if (this.a == null) {
            this.a = new bb4(view);
        }
        bb4 bb4Var = this.a;
        View view2 = bb4Var.a;
        bb4Var.b = view2.getTop();
        bb4Var.c = view2.getLeft();
        this.a.a();
        int i2 = this.b;
        if (i2 == 0) {
            return true;
        }
        this.a.b(i2);
        this.b = 0;
        return true;
    }

    public final int w() {
        bb4 bb4Var = this.a;
        if (bb4Var != null) {
            return bb4Var.d;
        }
        return 0;
    }

    public void x(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.r(view, i);
    }

    public ab4(int i) {
    }
}
