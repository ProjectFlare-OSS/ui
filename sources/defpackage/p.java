package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends nt1 implements o81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ r j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(r rVar, int i) {
        super(0);
        this.i = i;
        this.j = rVar;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        int i = this.i;
        r rVar = this.j;
        switch (i) {
            case 0:
                return rVar.V().getViewModelStore();
            case 1:
                return rVar.V().i();
            default:
                return rVar;
        }
    }
}
