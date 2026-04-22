package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dz0 extends c33 {
    public final /* synthetic */ ez0 a;

    public dz0(ez0 ez0Var) {
        this.a = ez0Var;
    }

    @Override // defpackage.c33
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        ez0 ez0Var = this.a;
        int i3 = ez0Var.a;
        int iComputeVerticalScrollRange = ez0Var.s.computeVerticalScrollRange();
        int i4 = ez0Var.r;
        ez0Var.t = iComputeVerticalScrollRange - i4 > 0 && i4 >= i3;
        int iComputeHorizontalScrollRange = ez0Var.s.computeHorizontalScrollRange();
        int i5 = ez0Var.q;
        boolean z = iComputeHorizontalScrollRange - i5 > 0 && i5 >= i3;
        ez0Var.u = z;
        boolean z2 = ez0Var.t;
        if (!z2 && !z) {
            if (ez0Var.v != 0) {
                ez0Var.l(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i4;
            ez0Var.l = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
            ez0Var.k = Math.min(i4, (i4 * i4) / iComputeVerticalScrollRange);
        }
        if (ez0Var.u) {
            float f2 = iComputeHorizontalScrollOffset;
            float f3 = i5;
            ez0Var.o = (int) ((((f3 / 2.0f) + f2) * f3) / iComputeHorizontalScrollRange);
            ez0Var.n = Math.min(i5, (i5 * i5) / iComputeHorizontalScrollRange);
        }
        int i6 = ez0Var.v;
        if (i6 == 0 || i6 == 1) {
            ez0Var.l(1);
        }
    }
}
