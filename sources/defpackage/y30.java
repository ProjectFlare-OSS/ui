package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y30 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ sw0 b;

    public /* synthetic */ y30(sw0 sw0Var, int i) {
        this.a = i;
        this.b = sw0Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = this.a;
        sw0 sw0Var = this.b;
        switch (i) {
            case 0:
                b40 b40Var = (b40) sw0Var;
                b40Var.s(b40Var.t());
                break;
            default:
                ds0 ds0Var = (ds0) sw0Var;
                ds0Var.l = z;
                ds0Var.p();
                if (!z) {
                    ds0Var.s(false);
                    ds0Var.m = false;
                }
                break;
        }
    }
}
