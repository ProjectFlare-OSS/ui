package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wo5 implements Runnable {
    public final /* synthetic */ to5 a;
    public final /* synthetic */ to5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ hp5 e;

    public wo5(hp5 hp5Var, to5 to5Var, to5 to5Var2, long j, boolean z) {
        this.a = to5Var;
        this.b = to5Var2;
        this.c = j;
        this.d = z;
        this.e = hp5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.z(this.a, this.b, this.c, this.d, null);
    }
}
