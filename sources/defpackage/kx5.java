package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kx5 extends lv5 {
    private static final kx5 zzb;
    private long zzd;
    private int zze;

    static {
        kx5 kx5Var = new kx5();
        zzb = kx5Var;
        lv5.k(kx5.class, kx5Var);
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new kx5();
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
