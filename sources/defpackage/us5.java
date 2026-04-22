package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class us5 extends lv5 {
    private static final us5 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private pv5 zzg = mv5.e;

    static {
        us5 us5Var = new us5();
        zzb = us5Var;
        lv5.k(us5.class, us5Var);
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            xm5 xm5Var = xm5.i;
            return new cx5(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001င\u0000\u0002ࠬ\u0003᠌\u0001", new Object[]{"zzd", "zze", "zzg", xm5Var, "zzf", xm5Var});
        }
        if (i2 == 3) {
            return new us5();
        }
        if (i2 == 4) {
            return new ps5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
