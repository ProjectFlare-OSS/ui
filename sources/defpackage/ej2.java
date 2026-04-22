package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ej2 implements iu {
    public final /* synthetic */ mj2 a;

    public ej2(mj2 mj2Var) {
        this.a = mj2Var;
    }

    @Override // defpackage.iu
    public final void a(qy qyVar) {
        this.a.g(false);
    }

    @Override // defpackage.iu
    public final void b(qy qyVar) {
        this.a.g(false);
    }

    @Override // defpackage.iu
    public final void c(qy qyVar, int i) {
    }

    @Override // defpackage.iu
    public final void d(qy qyVar, int i) {
    }

    @Override // defpackage.iu
    public final void e(int i) {
    }

    @Override // defpackage.iu
    public final void f(qy qyVar, int i) {
        Log.i("OpOutputChooserDialog", " onActiveDeviceChanged:" + qyVar);
        mj2 mj2Var = this.a;
        ju juVar = mj2Var.I;
        juVar.getClass();
        cj2 cj2Var = mj2Var.H;
        juVar.removeCallbacks(cj2Var);
        if (qyVar == mj2Var.n) {
            ju juVar2 = mj2Var.I;
            juVar2.getClass();
            juVar2.postDelayed(cj2Var, 3000L);
        } else {
            mj2Var.n = null;
        }
        mj2Var.g(false);
    }

    @Override // defpackage.iu
    public final void g(qy qyVar) {
    }
}
