package defpackage;

import android.content.Context;
import android.view.View;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v4 extends i82 {
    public final /* synthetic */ int m = 1;
    public final /* synthetic */ y4 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(y4 y4Var, Context context, zt3 zt3Var, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, zt3Var, context, view, false);
        this.n = y4Var;
        if ((zt3Var.A.x & 32) != 32) {
            View view2 = y4Var.i;
            this.f = view2 == null ? (View) y4Var.h : view2;
        }
        wa1 wa1Var = y4Var.w;
        this.i = wa1Var;
        g82 g82Var = this.j;
        if (g82Var != null) {
            g82Var.g(wa1Var);
        }
    }

    @Override // defpackage.i82
    public final void c() {
        int i = this.m;
        y4 y4Var = this.n;
        switch (i) {
            case 0:
                y4Var.t = null;
                super.c();
                break;
            default:
                y72 y72Var = y4Var.c;
                if (y72Var != null) {
                    y72Var.c(true);
                }
                y4Var.s = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(y4 y4Var, Context context, y72 y72Var, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, y72Var, context, view, true);
        this.n = y4Var;
        this.g = 8388613;
        wa1 wa1Var = y4Var.w;
        this.i = wa1Var;
        g82 g82Var = this.j;
        if (g82Var != null) {
            g82Var.g(wa1Var);
        }
    }
}
