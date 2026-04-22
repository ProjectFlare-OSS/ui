package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class da5 extends gd5 {
    private static final da5 zzb;
    private int zzd;
    private ab5 zze;
    private ab5 zzf;
    private int zzg;

    static {
        da5 da5Var = new da5();
        zzb = da5Var;
        gd5.f(da5.class, da5Var);
    }

    @Override // defpackage.gd5
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ah5(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", bb5.b});
        }
        if (i2 == 3) {
            return new da5();
        }
        if (i2 == 4) {
            return new ca5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
