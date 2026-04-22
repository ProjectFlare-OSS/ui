package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ud extends nt1 implements e91 {
    public final /* synthetic */ int i = 0;
    public final /* synthetic */ ed j;
    public final /* synthetic */ sf k;
    public final /* synthetic */ e91 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud(ed edVar, sf sfVar, e91 e91Var) {
        super(2);
        this.j = edVar;
        this.k = sfVar;
        this.l = e91Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.i;
        y44 y44Var = y44.a;
        e91 e91Var = this.l;
        sf sfVar = this.k;
        ed edVar = this.j;
        switch (i) {
            case 0:
                q90 q90Var = (q90) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!q90Var.G(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q90Var.J();
                } else {
                    ga0.a(edVar, sfVar, e91Var, q90Var, 0);
                }
                break;
            default:
                ((Number) obj2).intValue();
                ga0.a(edVar, sfVar, e91Var, (q90) obj, nl1.P(1));
                break;
        }
        return y44Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud(ed edVar, sf sfVar, e91 e91Var, int i) {
        super(2);
        this.j = edVar;
        this.k = sfVar;
        this.l = e91Var;
    }
}
