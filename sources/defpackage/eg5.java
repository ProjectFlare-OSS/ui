package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eg5 extends lv5 {
    private static final eg5 zzb;
    private int zzd;
    private String zze = "";

    static {
        eg5 eg5Var = new eg5();
        zzb = eg5Var;
        lv5.k(eg5.class, eg5Var);
    }

    public static yf5 l() {
        return (yf5) zzb.g();
    }

    public static /* synthetic */ void m(eg5 eg5Var) {
        eg5Var.zzd |= 1;
        eg5Var.zze = "4.0.0";
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ለ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new eg5();
        }
        if (i2 == 4) {
            return new yf5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
