package defpackage;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h45 implements zx5 {
    public final ml1 a;
    public final yx5 b;
    public final yx5 c;

    public h45(ml1 ml1Var, yx5 yx5Var, yx5 yx5Var2) {
        this.a = ml1Var;
        this.b = yx5Var;
        this.c = yx5Var2;
    }

    @Override // defpackage.ay5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final k24 g() {
        Application application = (Application) this.a.a;
        j45 j45Var = (j45) this.b.g();
        qn5 qn5Var = (qn5) this.c.g();
        t85 t85Var = w85.b;
        rd.K(t85Var);
        return new k24(application, j45Var, qn5Var, t85Var, 7);
    }
}
