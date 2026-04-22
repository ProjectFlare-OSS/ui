package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hk5 extends gd5 {
    private static final hk5 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private int zzj;
    private String zzf = "";
    private String zzh = "";

    static {
        hk5 hk5Var = new hk5();
        zzb = hk5Var;
        gd5.f(hk5.class, hk5Var);
    }

    public static /* synthetic */ void o(hk5 hk5Var, int i) {
        hk5Var.zzd |= 1;
        hk5Var.zze = i;
    }

    public static ck5 p() {
        return (ck5) zzb.k();
    }

    public static /* synthetic */ void q(hk5 hk5Var, String str) {
        hk5Var.zzd |= 8;
        hk5Var.zzh = str;
    }

    public static /* synthetic */ void r(hk5 hk5Var, String str) {
        str.getClass();
        hk5Var.zzd |= 2;
        hk5Var.zzf = str;
    }

    public static /* synthetic */ void s(hk5 hk5Var) {
        hk5Var.zzd |= 32;
        hk5Var.zzj = 0;
    }

    public static /* synthetic */ void t(hk5 hk5Var, int i) {
        hk5Var.zzd |= 16;
        hk5Var.zzi = i;
    }

    public static void u(hk5 hk5Var, int i) {
        hk5Var.zzg = pk4.c(i);
        hk5Var.zzd |= 4;
    }

    @Override // defpackage.gd5
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ah5(zzb, "\u0004\u0006\u0000\u0001\u0001\b\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004\bင\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", bb5.d, "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new hk5();
        }
        if (i2 == 4) {
            return new ck5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
