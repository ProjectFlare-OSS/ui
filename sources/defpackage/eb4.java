package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eb4 implements z23 {
    @Override // defpackage.z23
    public final void b(View view) {
    }

    @Override // defpackage.z23
    public final void d(View view) {
        y23 y23Var = (y23) view.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) y23Var).width == -1 && ((ViewGroup.MarginLayoutParams) y23Var).height == -1) {
            return;
        }
        xw.p("Pages must fill the whole ViewPager2 (use match_parent)");
    }
}
