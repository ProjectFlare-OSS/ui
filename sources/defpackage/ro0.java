package defpackage;

import android.util.Log;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ro0 implements ch2 {
    public final /* synthetic */ to0 a;

    public ro0(to0 to0Var) {
        this.a = to0Var;
    }

    @Override // defpackage.ch2
    public final void b(Object obj) {
        if (((bw1) obj) != null) {
            to0 to0Var = this.a;
            if (to0Var.c0) {
                View viewY = to0Var.Y();
                if (viewY.getParent() != null) {
                    xw.p("DialogFragment can not be attached to a container view");
                    return;
                }
                if (to0Var.g0 != null) {
                    if (m71.H(3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + to0Var.g0);
                    }
                    to0Var.g0.setContentView(viewY);
                }
            }
        }
    }
}
