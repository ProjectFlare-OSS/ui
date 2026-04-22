package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class st5 {
    public final ut5 a;
    public int b = 1;
    public long c = a();

    public st5(ut5 ut5Var) {
        this.a = ut5Var;
    }

    public final long a() {
        ut5 ut5Var = this.a;
        n95.j(ut5Var);
        long jLongValue = ((Long) nd5.v.a(null)).longValue();
        long jLongValue2 = ((Long) nd5.w.a(null)).longValue();
        for (int i = 1; i < this.b; i++) {
            jLongValue += jLongValue;
            if (jLongValue >= jLongValue2) {
                break;
            }
        }
        ut5Var.f().getClass();
        return Math.min(jLongValue, jLongValue2) + System.currentTimeMillis();
    }
}
