package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nm5 extends lv5 {
    private static final nm5 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        nm5 nm5Var = new nm5();
        zzb = nm5Var;
        lv5.k(nm5.class, nm5Var);
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new nm5();
        }
        if (i2 == 4) {
            return new mh5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
