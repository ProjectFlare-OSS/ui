package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qe4 extends pe4 {
    public static final ue4 s = ue4.g(WindowInsets.CONSUMED, null);

    public qe4(ue4 ue4Var, WindowInsets windowInsets) {
        super(ue4Var, windowInsets);
    }

    @Override // defpackage.oe4, defpackage.ke4, defpackage.re4
    public fl1 f(int i) {
        return fl1.d(this.c.getInsets(te4.a(i)));
    }

    @Override // defpackage.oe4, defpackage.ke4, defpackage.re4
    public fl1 g(int i) {
        return fl1.d(this.c.getInsetsIgnoringVisibility(te4.a(i)));
    }

    @Override // defpackage.oe4, defpackage.ke4, defpackage.re4
    public boolean p(int i) {
        return this.c.isVisible(te4.a(i));
    }
}
