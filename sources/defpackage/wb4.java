package defpackage;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wb4 extends vb4 {
    @Override // defpackage.q74
    public final float A(View view) {
        return view.getTransitionAlpha();
    }

    @Override // defpackage.q74
    public final void V(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // defpackage.vb4
    public final void s0(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // defpackage.vb4
    public final void t0(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // defpackage.vb4
    public final void u0(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // defpackage.vb4
    public final void v0(ViewGroup viewGroup, Matrix matrix) {
        viewGroup.transformMatrixToLocal(matrix);
    }
}
