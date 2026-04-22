package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ff5 extends mp5 {
    private static final ff5 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        ff5 ff5Var = new ff5();
        zzf = ff5Var;
        mp5.l(ff5.class, ff5Var);
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new ff5();
        }
        if (i2 == 4) {
            return new sc5(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }

    public final String o() {
        return this.zzd;
    }

    public final String p() {
        return this.zze;
    }
}
