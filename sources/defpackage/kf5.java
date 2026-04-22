package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kf5 extends mp5 {
    private static final kf5 zzi;
    private int zzb;
    private int zzg;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";

    static {
        kf5 kf5Var = new kf5();
        zzi = kf5Var;
        mp5.l(kf5.class, kf5Var);
    }

    public static kf5 q() {
        return zzi;
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new kf5();
        }
        if (i2 == 4) {
            return new sc5(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        throw null;
    }

    public final int o() {
        return this.zzg;
    }

    public final String p() {
        return this.zzh;
    }
}
