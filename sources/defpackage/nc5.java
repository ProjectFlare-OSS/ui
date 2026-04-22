package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nc5 extends lv5 {
    private static final nc5 zzb;
    private int zzd;
    private lc5 zze;

    static {
        nc5 nc5Var = new nc5();
        zzb = nc5Var;
        lv5.k(nc5.class, nc5Var);
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new nc5();
        }
        if (i2 == 4) {
            return new eb5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
