package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bk5 extends gd5 {
    private static final bk5 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        bk5 bk5Var = new bk5();
        zzb = bk5Var;
        gd5.f(bk5.class, bk5Var);
    }

    public static /* synthetic */ void o(bk5 bk5Var, int i) {
        bk5Var.zzg = i - 1;
        bk5Var.zzd |= 1;
    }

    public static tj5 p() {
        return (tj5) zzb.k();
    }

    public static void r(bk5 bk5Var, rk5 rk5Var) {
        bk5Var.zzh = rk5Var.a;
        bk5Var.zzd |= 2;
    }

    public static /* synthetic */ void s(bk5 bk5Var, lm5 lm5Var) {
        bk5Var.zzf = lm5Var;
        bk5Var.zze = 4;
    }

    public static /* synthetic */ void t(bk5 bk5Var, jn5 jn5Var) {
        bk5Var.zzf = jn5Var;
        bk5Var.zze = 3;
    }

    @Override // defpackage.gd5
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ah5(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", bb5.c, sl5.class, jn5.class, lm5.class, "zzh", bb5.e});
        }
        if (i2 == 3) {
            return new bk5();
        }
        if (i2 == 4) {
            return new tj5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final lm5 q() {
        return this.zze == 4 ? (lm5) this.zzf : lm5.o();
    }
}
