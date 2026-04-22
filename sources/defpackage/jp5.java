package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jp5 extends lv5 {
    private static final jp5 zzb;
    private int zzd;
    private boolean zze;

    static {
        jp5 jp5Var = new jp5();
        zzb = jp5Var;
        lv5.k(jp5.class, jp5Var);
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new jp5();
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
