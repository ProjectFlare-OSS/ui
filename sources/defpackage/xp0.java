package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xp0 extends nt1 implements o81 {
    public final /* synthetic */ boolean i;
    public final /* synthetic */ oc3 j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp0(boolean z, oc3 oc3Var, String str) {
        super(0);
        this.i = z;
        this.j = oc3Var;
        this.k = str;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        if (this.i) {
            oc3 oc3Var = this.j;
            String str = this.k;
            pc3 pc3Var = oc3Var.a;
            synchronized (pc3Var.c) {
            }
        }
        return y44.a;
    }
}
