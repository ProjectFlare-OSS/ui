package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uf5 extends lv5 {
    private static final uf5 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private long zzg;

    static {
        uf5 uf5Var = new uf5();
        zzb = uf5Var;
        lv5.k(uf5.class, uf5Var);
    }

    public static rf5 l() {
        return (rf5) zzb.g();
    }

    public static /* synthetic */ void m(uf5 uf5Var, String str) {
        uf5Var.zzd |= 2;
        uf5Var.zzf = str;
    }

    public static /* synthetic */ void n(uf5 uf5Var, long j) {
        uf5Var.zzd |= 4;
        uf5Var.zzg = j;
    }

    public static /* synthetic */ void o(uf5 uf5Var, int i) {
        uf5Var.zze = i - 2;
        uf5Var.zzd |= 1;
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ለ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new uf5();
        }
        if (i2 == 4) {
            return new rf5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
