package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fp5 extends uj5 {
    public final /* synthetic */ hx3 b;
    public final /* synthetic */ dc5 c;
    public final /* synthetic */ ux5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp5(ux5 ux5Var, hx3 hx3Var, hx3 hx3Var2, dc5 dc5Var) {
        super(hx3Var);
        this.b = hx3Var2;
        this.c = dc5Var;
        this.d = ux5Var;
    }

    @Override // defpackage.uj5
    public final void a() {
        synchronized (this.d.f) {
            try {
                ux5 ux5Var = this.d;
                hx3 hx3Var = this.b;
                ux5Var.e.add(hx3Var);
                hx3Var.a.k(new ol5(ux5Var, hx3Var, false));
                if (this.d.k.getAndIncrement() > 0) {
                    this.d.b.a("Already connected to the service.", new Object[0]);
                }
                ux5.b(this.d, this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
