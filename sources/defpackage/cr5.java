package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cr5 extends lv5 {
    private static final cr5 zzb;
    private pv5 zzd = mv5.e;

    static {
        cr5 cr5Var = new cr5();
        zzb = cr5Var;
        lv5.k(cr5.class, cr5Var);
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001ࠬ", new Object[]{"zzd", xm5.f});
        }
        if (i2 == 3) {
            return new cr5();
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
