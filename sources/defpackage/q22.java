package defpackage;

import com.tombayley.volumepanel.app.ui.home.MainActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q22 extends v71 {
    public final /* synthetic */ MainActivity m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q22(MainActivity mainActivity, n71 n71Var) {
        super(n71Var, mainActivity.a);
        this.m = mainActivity;
    }

    @Override // defpackage.p23
    public final int a() {
        return 5;
    }

    @Override // defpackage.v71
    public final w61 t(int i) throws Exception {
        w61 it3Var;
        MainActivity mainActivity = this.m;
        r22 r22Var = mainActivity.Q;
        if (i == 0) {
            it3Var = new it3();
        } else if (i == 1) {
            it3Var = new qt3();
        } else if (i == 2) {
            it3Var = new mj0();
        } else if (i == 3) {
            it3Var = new j7();
        } else {
            if (i != 4) {
                throw new Exception("This should never happen");
            }
            it3Var = new r();
        }
        if (it3Var instanceof p22) {
            ((p22) it3Var).i(mainActivity.R);
        }
        if (it3Var instanceof it3) {
            r22Var.getClass();
            ((it3) it3Var).X = r22Var;
        }
        if (it3Var instanceof qt3) {
            r22Var.getClass();
            ((qt3) it3Var).g0 = r22Var;
        }
        return it3Var;
    }
}
