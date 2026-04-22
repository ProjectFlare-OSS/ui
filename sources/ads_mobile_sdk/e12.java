package ads_mobile_sdk;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.cj4;
import defpackage.n80;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e12 extends cj4 {
    public final /* synthetic */ i12 a;
    public final /* synthetic */ a61 b;

    public e12(i12 i12Var, a61 a61Var) {
        this.a = i12Var;
        this.b = a61Var;
    }

    @Override // defpackage.cj4
    public final void a(n80 n80Var, LinearLayout linearLayout) {
        n80Var.getClass();
        linearLayout.getClass();
        FrameLayout frameLayout = new FrameLayout(n80Var);
        frameLayout.setTag("layout");
        frameLayout.setBackgroundColor(-1);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        String str = this.a.l;
        layoutParams.gravity = defpackage.um1.d(str, "TOP") ? 49 : defpackage.um1.d(str, "BOTTOM") ? 81 : 17;
        int i = this.a.o;
        if (i > 0) {
            layoutParams.width = (int) TypedValue.applyDimension(1, i, n80Var.getResources().getDisplayMetrics());
        }
        View view = this.b.k;
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        frameLayout.addView(view, layoutParams);
        linearLayout.setBackgroundColor(-1);
        linearLayout.addView(frameLayout);
    }

    @Override // defpackage.nz4
    public final void onDestroy() {
        this.b.destroy();
    }
}
