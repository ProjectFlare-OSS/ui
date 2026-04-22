package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lj0 extends nt1 implements o81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ mj0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj0(mj0 mj0Var, int i) {
        super(0);
        this.i = i;
        this.j = mj0Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        int i = this.i;
        mj0 mj0Var = this.j;
        switch (i) {
            case 0:
                return mj0Var.V().getViewModelStore();
            default:
                return mj0Var.V().i();
        }
    }
}
