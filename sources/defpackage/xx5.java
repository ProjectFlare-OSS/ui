package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xx5 extends lv5 {
    private static final xx5 zzb;
    private String zzd = "";
    private long zze;
    private int zzf;

    static {
        xx5 xx5Var = new xx5();
        zzb = xx5Var;
        lv5.k(xx5.class, xx5Var);
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0004", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new xx5();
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
