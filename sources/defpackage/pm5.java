package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pm5 extends gd5 {
    private static final pm5 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private fl5 zzg;
    private ll5 zzh;

    static {
        pm5 pm5Var = new pm5();
        zzb = pm5Var;
        gd5.f(pm5.class, pm5Var);
    }

    public static /* synthetic */ void o(pm5 pm5Var, dn5 dn5Var) {
        pm5Var.zzf = dn5Var;
        pm5Var.zze = 4;
    }

    public static om5 p() {
        return (om5) zzb.k();
    }

    public static /* synthetic */ void q(pm5 pm5Var, qj5 qj5Var) {
        pm5Var.zzf = qj5Var;
        pm5Var.zze = 2;
    }

    public static /* synthetic */ void r(pm5 pm5Var, bk5 bk5Var) {
        pm5Var.zzf = bk5Var;
        pm5Var.zze = 3;
    }

    public static /* synthetic */ void s(pm5 pm5Var, nk5 nk5Var) {
        nk5Var.getClass();
        pm5Var.zzf = nk5Var;
        pm5Var.zze = 7;
    }

    public static /* synthetic */ void t(pm5 pm5Var, fl5 fl5Var) {
        fl5Var.getClass();
        pm5Var.zzg = fl5Var;
        pm5Var.zzd |= 1;
    }

    public static /* synthetic */ void u(pm5 pm5Var, wm5 wm5Var) {
        pm5Var.zzf = wm5Var;
        pm5Var.zze = 8;
    }

    @Override // defpackage.gd5
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ah5(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", qj5.class, bk5.class, dn5.class, yk5.class, "zzh", nk5.class, wm5.class});
        }
        if (i2 == 3) {
            return new pm5();
        }
        if (i2 == 4) {
            return new om5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
