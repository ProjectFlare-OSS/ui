package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r02 extends nt1 implements o81 {
    public final /* synthetic */ t02 i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ ts2 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r02(t02 t02Var, long j, long j2, ts2 ts2Var) {
        super(0);
        this.i = t02Var;
        this.j = j;
        this.k = j2;
        this.l = ts2Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        t02 t02Var = this.i;
        t02Var.h0().b = false;
        t02Var.h0().c = this.j;
        t02Var.h0().d = this.k;
        q81 q81VarC = this.l.b.c();
        if (q81VarC != null) {
            q81VarC.invoke(t02Var.h0());
        }
        return y44.a;
    }
}
