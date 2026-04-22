package defpackage;

import com.tombayley.volumepanel.service.ui.fire.FireView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r01 implements e91 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ FireView b;

    public /* synthetic */ r01(FireView fireView) {
        this.b = fireView;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        y44 y44Var = y44.a;
        FireView fireView = this.b;
        q90 q90Var = (q90) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                int iIntValue = num.intValue();
                int i2 = FireView.j;
                if (!q90Var.G(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q90Var.J();
                } else {
                    fireView.a(q90Var, 0);
                }
                break;
            default:
                num.getClass();
                int i3 = FireView.j;
                fireView.a(q90Var, nl1.P(1));
                break;
        }
        return y44Var;
    }

    public /* synthetic */ r01(FireView fireView, int i) {
        this.b = fireView;
    }
}
