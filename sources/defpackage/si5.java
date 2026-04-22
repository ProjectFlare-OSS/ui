package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class si5 extends mp5 {
    private static final si5 zzf;
    private int zzb;
    private int zzd = 1;
    private zp5 zze = nr5.e;

    static {
        si5 si5Var = new si5();
        zzf = si5Var;
        mp5.l(si5.class, si5Var);
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zzd", tc5.k, "zze", rh5.class});
        }
        if (i2 == 3) {
            return new si5();
        }
        if (i2 == 4) {
            return new sc5(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }
}
