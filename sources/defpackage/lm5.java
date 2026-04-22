package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lm5 extends gd5 {
    private static final lm5 zzb;
    private int zzd;
    private pd5 zze = xg5.e;
    private String zzf = "";
    private boolean zzg;

    static {
        lm5 lm5Var = new lm5();
        zzb = lm5Var;
        gd5.f(lm5.class, lm5Var);
    }

    public static lm5 o() {
        return zzb;
    }

    public static /* synthetic */ void p(lm5 lm5Var, boolean z) {
        lm5Var.zzd |= 2;
        lm5Var.zzg = z;
    }

    @Override // defpackage.gd5
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ah5(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", im5.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new lm5();
        }
        if (i2 == 4) {
            return new wl5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
