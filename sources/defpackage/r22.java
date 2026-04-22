package defpackage;

import com.tombayley.volumepanel.app.ui.home.MainActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r22 implements dl3 {
    public final /* synthetic */ MainActivity a;

    public /* synthetic */ r22(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    public void a(String str) {
        MainActivity mainActivity = this.a;
        uf1 uf1Var = mainActivity.C;
        if (uf1Var != null) {
            uf1Var.b.a(mainActivity, str);
        } else {
            um1.w("viewModel");
            throw null;
        }
    }
}
