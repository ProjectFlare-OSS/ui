package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h50 implements sh {
    public final /* synthetic */ CollapsingToolbarLayout a;

    public h50(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.a = collapsingToolbarLayout;
    }

    @Override // defpackage.sh
    public final void a(AppBarLayout appBarLayout, int i) {
        CollapsingToolbarLayout collapsingToolbarLayout = this.a;
        f50 f50Var = collapsingToolbarLayout.m;
        f50 f50Var2 = collapsingToolbarLayout.l;
        collapsingToolbarLayout.B = i;
        ue4 ue4Var = collapsingToolbarLayout.E;
        int iD = ue4Var != null ? ue4Var.d() : 0;
        int childCount = collapsingToolbarLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = collapsingToolbarLayout.getChildAt(i2);
            g50 g50Var = (g50) childAt.getLayoutParams();
            bb4 bb4VarB = CollapsingToolbarLayout.b(childAt);
            int i3 = g50Var.a;
            if (i3 == 1) {
                bb4VarB.b(a74.h(-i, 0, ((collapsingToolbarLayout.getHeight() - CollapsingToolbarLayout.b(childAt).b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((g50) childAt.getLayoutParams())).bottomMargin));
            } else if (i3 == 2) {
                bb4VarB.b(Math.round((-i) * g50Var.b));
            }
        }
        collapsingToolbarLayout.d();
        if (collapsingToolbarLayout.s != null && iD > 0) {
            collapsingToolbarLayout.postInvalidateOnAnimation();
        }
        int height = collapsingToolbarLayout.getHeight();
        int minimumHeight = (height - collapsingToolbarLayout.getMinimumHeight()) - iD;
        int scrimVisibleHeightTrigger = height - collapsingToolbarLayout.getScrimVisibleHeightTrigger();
        int i4 = collapsingToolbarLayout.B + minimumHeight;
        float f = minimumHeight;
        float fAbs = Math.abs(i) / f;
        float f2 = scrimVisibleHeightTrigger / f;
        float fMin = Math.min(1.0f, f2);
        f50Var2.d = fMin;
        f50Var2.e = nm4.d(1.0f, fMin, 0.5f, fMin);
        f50Var2.f = i4;
        f50Var2.A(fAbs);
        float fMin2 = Math.min(1.0f, f2);
        f50Var.d = fMin2;
        f50Var.e = nm4.d(1.0f, fMin2, 0.5f, fMin2);
        f50Var.f = i4;
        f50Var.A(fAbs);
    }
}
