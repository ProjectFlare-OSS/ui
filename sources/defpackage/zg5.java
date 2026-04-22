package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zg5 extends lv5 {
    private static final zg5 zzb;
    private int zzd = 0;
    private Object zze;

    static {
        zg5 zg5Var = new zg5();
        zzb = zg5Var;
        lv5.k(zg5.class, zg5Var);
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zze", "zzd", wg5.class, rg5.class});
        }
        if (i2 == 3) {
            return new zg5();
        }
        if (i2 == 4) {
            return new eb5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
