package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class em2 extends yw1 {
    public final /* synthetic */ ib4 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em2(ib4 ib4Var, Context context) {
        super(context);
        this.q = ib4Var;
    }

    @Override // defpackage.yw1
    public final float d(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // defpackage.yw1
    public final int e(int i) {
        return Math.min(100, super.e(i));
    }

    @Override // defpackage.yw1
    public final void h(View view, i33 i33Var) {
        ib4 ib4Var = this.q;
        int[] iArrA = ib4Var.a(ib4Var.a.getLayoutManager(), view);
        int i = iArrA[0];
        int i2 = iArrA[1];
        int iCeil = (int) Math.ceil(((double) e(Math.max(Math.abs(i), Math.abs(i2)))) / 0.3356d);
        if (iCeil > 0) {
            i33Var.a = i;
            i33Var.b = i2;
            i33Var.c = iCeil;
            i33Var.e = this.j;
            i33Var.f = true;
        }
    }
}
