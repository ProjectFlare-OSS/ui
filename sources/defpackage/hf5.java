package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hf5 extends lv5 {
    private static final hf5 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        hf5 hf5Var = new hf5();
        zzb = hf5Var;
        lv5.k(hf5.class, hf5Var);
    }

    public static ef5 l() {
        return (ef5) zzb.g();
    }

    public static /* synthetic */ void m(hf5 hf5Var, String str) {
        str.getClass();
        hf5Var.zzd |= 1;
        hf5Var.zze = str;
    }

    public static /* synthetic */ void n(hf5 hf5Var, String str) {
        str.getClass();
        hf5Var.zzd |= 2;
        hf5Var.zzf = str;
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new hf5();
        }
        if (i2 == 4) {
            return new ef5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
