package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zh5 extends mp5 {
    private static final zh5 zzg;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private fg5 zzf;

    static {
        zh5 zh5Var = new zh5();
        zzg = zh5Var;
        mp5.l(zh5.class, zh5Var);
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zh5();
        }
        if (i2 == 4) {
            return new sc5(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        throw null;
    }
}
