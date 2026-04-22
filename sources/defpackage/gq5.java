package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gq5 extends lv5 {
    private static final gq5 zzb;
    private int zzd;
    private int zze;

    static {
        gq5 gq5Var = new gq5();
        zzb = gq5Var;
        lv5.k(gq5.class, gq5Var);
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", uk5.f});
        }
        if (i2 == 3) {
            return new gq5();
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
