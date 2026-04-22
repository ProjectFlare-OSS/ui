package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vf2 extends nt1 implements o81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ yf2 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vf2(yf2 yf2Var, int i) {
        super(0);
        this.i = i;
        this.j = yf2Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        int i = this.i;
        y44 y44Var = y44.a;
        yf2 yf2Var = this.j;
        switch (i) {
            case 0:
                xz xzVar = yf2Var.H;
                xzVar.getClass();
                yf2Var.t0(xzVar, yf2Var.G);
                break;
            default:
                yf2 yf2Var2 = yf2Var.q;
                if (yf2Var2 != null) {
                    yf2Var2.G0();
                }
                break;
        }
        return y44Var;
    }
}
