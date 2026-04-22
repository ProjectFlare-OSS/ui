package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ss3 extends nt1 implements o81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ ts3 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ss3(ts3 ts3Var, int i) {
        super(0);
        this.i = i;
        this.j = ts3Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        int i = this.i;
        ts3 ts3Var = this.j;
        switch (i) {
            case 0:
                return ts3Var.V().getViewModelStore();
            default:
                return ts3Var.V().i();
        }
    }
}
