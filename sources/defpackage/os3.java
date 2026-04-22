package defpackage;

import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class os3 implements a83 {
    public final /* synthetic */ StyleCreatorActivity a;

    public os3(StyleCreatorActivity styleCreatorActivity) {
        this.a = styleCreatorActivity;
    }

    @Override // defpackage.d6
    public final void a() {
    }

    @Override // defpackage.d6
    public final void b() {
        StyleCreatorActivity styleCreatorActivity = this.a;
        styleCreatorActivity.runOnUiThread(new ns3(styleCreatorActivity, 5));
        co0 co0Var = styleCreatorActivity.N;
        co0Var.getClass();
        co0Var.h();
    }

    @Override // defpackage.d6
    public final void d(m81 m81Var) {
        m81Var.getClass();
        int i = m81Var.k;
        Exception exc = new Exception("onAdFailedToShowFullScreenContent code: " + nm4.r(i) + " " + m81Var.l);
        nm4.n("VolumeStyles", "", exc, exc);
        StyleCreatorActivity styleCreatorActivity = this.a;
        styleCreatorActivity.runOnUiThread(new ns3(styleCreatorActivity, 4));
    }
}
