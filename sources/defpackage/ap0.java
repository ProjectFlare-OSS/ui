package defpackage;

import com.tombayley.volumepanel.app.ui.views.ColorPickerView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ap0 implements p60 {
    public final /* synthetic */ o14 a;
    public final /* synthetic */ vz3 b;

    public ap0(o14 o14Var, vz3 vz3Var) {
        this.a = o14Var;
        this.b = vz3Var;
    }

    @Override // defpackage.p60
    public final void g(int i) {
    }

    @Override // defpackage.p60
    public final void h(int i, int i2) {
        ((ColorPickerView) this.a.e).setColor(i2);
        vz3 vz3Var = this.b;
        vz3Var.f.setColor(i2);
        vz3Var.b().invalidate();
    }
}
