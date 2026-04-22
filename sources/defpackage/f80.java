package defpackage;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f80 implements yv1 {
    public final /* synthetic */ ii2 a;
    public final /* synthetic */ n80 b;

    public /* synthetic */ f80(ii2 ii2Var, n80 n80Var) {
        this.a = ii2Var;
        this.b = n80Var;
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        if (rv1Var == rv1.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = this.b.getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            this.a.d(onBackInvokedDispatcher);
        }
    }
}
