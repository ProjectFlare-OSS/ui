package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ab5 extends gd5 {
    private static final ab5 zzb;
    private int zzd;
    private String zze = "";

    static {
        ab5 ab5Var = new ab5();
        zzb = ab5Var;
        gd5.f(ab5.class, ab5Var);
    }

    @Override // defpackage.gd5
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ah5(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new ab5();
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
