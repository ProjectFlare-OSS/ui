package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wm5 extends gd5 {
    private static final wm5 zzb;
    private int zzd;
    private hk5 zze;
    private long zzf;

    static {
        wm5 wm5Var = new wm5();
        zzb = wm5Var;
        gd5.f(wm5.class, wm5Var);
    }

    public static um5 o() {
        return (um5) zzb.k();
    }

    public static /* synthetic */ void p(wm5 wm5Var, hk5 hk5Var) {
        wm5Var.zze = hk5Var;
        wm5Var.zzd |= 1;
    }

    public static /* synthetic */ void q(wm5 wm5Var, long j) {
        wm5Var.zzd |= 2;
        wm5Var.zzf = j;
    }

    @Override // defpackage.gd5
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ah5(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new wm5();
        }
        if (i2 == 4) {
            return new um5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
