package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ll5 extends gd5 {
    private static final ll5 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        ll5 ll5Var = new ll5();
        zzb = ll5Var;
        gd5.f(ll5.class, ll5Var);
    }

    @Override // defpackage.gd5
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ah5(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new ll5();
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
