package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sc extends nt1 implements q81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ rs2 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sc(rs2 rs2Var, int i) {
        super(1);
        this.i = i;
        this.j = rs2Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.i;
        y44 y44Var = y44.a;
        rs2 rs2Var = this.j;
        switch (i) {
            case 0:
                qs2.f((qs2) obj, rs2Var, 0, 0);
                break;
            default:
                qs2.l((qs2) obj, rs2Var, 0, 0);
                break;
        }
        return y44Var;
    }
}
