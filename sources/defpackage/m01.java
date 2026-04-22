package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m01 implements yv1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m01(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        int i = this.a;
        boolean zBooleanValue = false;
        Object obj = this.b;
        switch (i) {
            case 0:
                sc2 sc2Var = (sc2) obj;
                int i2 = p01.a[rv1Var.ordinal()];
                if (i2 == 1) {
                    zBooleanValue = true;
                } else if (i2 != 2) {
                    zBooleanValue = ((Boolean) sc2Var.getValue()).booleanValue();
                }
                sc2Var.setValue(Boolean.valueOf(zBooleanValue));
                break;
            case 1:
                pc3 pc3Var = (pc3) obj;
                if (rv1Var == rv1.ON_START) {
                    pc3Var.h = true;
                } else if (rv1Var == rv1.ON_STOP) {
                    pc3Var.h = false;
                }
                break;
            default:
                i0 i0Var = (i0) obj;
                if (rv1Var == rv1.ON_DESTROY) {
                    i0Var.c();
                }
                break;
        }
    }
}
