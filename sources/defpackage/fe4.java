package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class fe4 extends je4 {
    public final WindowInsets.Builder c;

    public fe4(ue4 ue4Var) {
        super(ue4Var);
        WindowInsets windowInsetsF = ue4Var.f();
        this.c = windowInsetsF != null ? ub4.e(windowInsetsF) : ie1.m();
    }

    @Override // defpackage.je4
    public ue4 b() {
        a();
        ue4 ue4VarG = ue4.g(this.c.build(), null);
        ue4VarG.a.q(this.b);
        return ue4VarG;
    }

    @Override // defpackage.je4
    public void d(fl1 fl1Var) {
        this.c.setMandatorySystemGestureInsets(fl1Var.e());
    }

    @Override // defpackage.je4
    public void e(fl1 fl1Var) {
        this.c.setStableInsets(fl1Var.e());
    }

    @Override // defpackage.je4
    public void f(fl1 fl1Var) {
        this.c.setSystemGestureInsets(fl1Var.e());
    }

    @Override // defpackage.je4
    public void g(fl1 fl1Var) {
        this.c.setSystemWindowInsets(fl1Var.e());
    }

    @Override // defpackage.je4
    public void h(fl1 fl1Var) {
        this.c.setTappableElementInsets(fl1Var.e());
    }

    public fe4() {
        this.c = ie1.m();
    }
}
