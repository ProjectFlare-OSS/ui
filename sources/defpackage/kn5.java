package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kn5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ tk5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ do5 e;

    public /* synthetic */ kn5(do5 do5Var, tk5 tk5Var, long j, boolean z, int i) {
        this.a = i;
        this.b = tk5Var;
        this.c = j;
        this.d = z;
        this.e = do5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        long j = this.c;
        boolean z = this.d;
        tk5 tk5Var = this.b;
        do5 do5Var = this.e;
        switch (i) {
            case 0:
                do5Var.t(tk5Var);
                do5Var.F(tk5Var, j, z);
                break;
            default:
                do5Var.t(tk5Var);
                do5Var.F(tk5Var, j, z);
                break;
        }
    }
}
