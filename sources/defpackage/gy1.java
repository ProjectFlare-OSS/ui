package defpackage;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gy1 implements AbsListView.OnScrollListener {
    public final /* synthetic */ hy1 a;

    public gy1(hy1 hy1Var) {
        this.a = hy1Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        hy1 hy1Var = this.a;
        fy1 fy1Var = hy1Var.r;
        aj ajVar = hy1Var.z;
        if (i != 1 || ajVar.getInputMethodMode() == 2 || ajVar.getContentView() == null) {
            return;
        }
        hy1Var.v.removeCallbacks(fy1Var);
        fy1Var.run();
    }
}
