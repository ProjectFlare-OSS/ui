package defpackage;

import com.tombayley.volumepanel.service.ui.fire.FireView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oo0 implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ FireView b;

    public /* synthetic */ oo0(FireView fireView, int i) {
        this.a = i;
        this.b = fireView;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.a;
        y44 y44Var = y44.a;
        FireView fireView = this.b;
        switch (i) {
            case 0:
                fireView.setParticlesEnabled(((Boolean) obj).booleanValue());
                break;
            default:
                Float f = (Float) obj;
                f.getClass();
                q81 q81Var = fireView.h;
                if (q81Var != null) {
                    q81Var.invoke(f);
                }
                break;
        }
        return y44Var;
    }
}
