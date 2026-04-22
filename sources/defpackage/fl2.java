package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fl2 implements az2, zm0 {
    public static final ms1 c = new ms1(21);
    public static final u80 d = new u80(5);
    public xm0 a;
    public volatile az2 b;

    public fl2(ms1 ms1Var, az2 az2Var) {
        this.a = ms1Var;
        this.b = az2Var;
    }

    public final void a(xm0 xm0Var) {
        az2 az2Var;
        az2 az2Var2;
        az2 az2Var3 = this.b;
        u80 u80Var = d;
        if (az2Var3 != u80Var) {
            xm0Var.e(az2Var3);
            return;
        }
        synchronized (this) {
            az2Var = this.b;
            if (az2Var != u80Var) {
                az2Var2 = az2Var;
            } else {
                this.a = new h7(14, this.a, xm0Var);
                az2Var2 = null;
            }
        }
        if (az2Var2 != null) {
            xm0Var.e(az2Var);
        }
    }

    @Override // defpackage.az2
    public final Object get() {
        return this.b.get();
    }
}
