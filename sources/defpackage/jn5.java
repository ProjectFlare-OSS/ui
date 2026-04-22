package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jn5 extends gd5 {
    private static final jn5 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;

    static {
        jn5 jn5Var = new jn5();
        zzb = jn5Var;
        gd5.f(jn5.class, jn5Var);
    }

    public static gn5 o() {
        return (gn5) zzb.k();
    }

    public static /* synthetic */ void p(jn5 jn5Var, boolean z) {
        jn5Var.zzd |= 8;
        jn5Var.zzh = z;
    }

    public static /* synthetic */ void q(jn5 jn5Var, int i) {
        jn5Var.zzd |= 16;
        jn5Var.zzi = i;
    }

    public static /* synthetic */ void r(jn5 jn5Var, long j) {
        jn5Var.zzd |= 4;
        jn5Var.zzg = j;
    }

    public static /* synthetic */ void s(jn5 jn5Var) {
        jn5Var.zzd |= 32;
        jn5Var.zzj = 0;
    }

    public static /* synthetic */ void t(jn5 jn5Var) {
        jn5Var.zzd |= 2;
        jn5Var.zzf = true;
    }

    @Override // defpackage.gd5
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ah5(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004\u0006င\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new jn5();
        }
        if (i2 == 4) {
            return new gn5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
