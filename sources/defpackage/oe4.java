package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class oe4 extends ne4 {
    public static final ue4 r = ue4.g(WindowInsets.CONSUMED, null);

    public oe4(ue4 ue4Var, WindowInsets windowInsets) {
        super(ue4Var, windowInsets);
    }

    @Override // defpackage.ke4, defpackage.re4
    public final void d(View view) {
    }

    @Override // defpackage.ke4, defpackage.re4
    public fl1 f(int i) {
        return fl1.d(this.c.getInsets(se4.a(i)));
    }

    @Override // defpackage.ke4, defpackage.re4
    public fl1 g(int i) {
        return fl1.d(this.c.getInsetsIgnoringVisibility(se4.a(i)));
    }

    @Override // defpackage.ke4, defpackage.re4
    public boolean p(int i) {
        return this.c.isVisible(se4.a(i));
    }
}
