package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ao5 extends lv5 {
    private static final ao5 zzb;
    private int zzd;
    private ow5 zzh = ow5.b;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        ao5 ao5Var = new ao5();
        zzb = ao5Var;
        lv5.k(ao5.class, ao5Var);
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0001\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u00042", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", zn5.a});
        }
        if (i2 == 3) {
            return new ao5();
        }
        if (i2 == 4) {
            return new vn5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
