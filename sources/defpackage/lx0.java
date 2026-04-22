package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lx0 extends nx0 {
    public final rz c;
    public final /* synthetic */ px0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx0(px0 px0Var, long j, rz rzVar) {
        super(j);
        this.d = px0Var;
        this.c = rzVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws jp0 {
        this.c.C(this.d);
    }

    @Override // defpackage.nx0
    public final String toString() {
        return super.toString() + this.c;
    }
}
