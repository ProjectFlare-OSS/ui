package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rc5 extends lv5 {
    private static final rc5 zzb;
    private int zzd;
    private nc5 zze;
    private eo5 zzf;
    private int zzg;

    static {
        rc5 rc5Var = new rc5();
        zzb = rc5Var;
        lv5.k(rc5.class, rc5Var);
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0003᠌\u0002\u0004ဉ\u0001", new Object[]{"zzd", "zze", "zzg", ju0.y, "zzf"});
        }
        if (i2 == 3) {
            return new rc5();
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
