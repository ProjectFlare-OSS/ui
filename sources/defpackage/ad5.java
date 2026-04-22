package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ad5 extends mp5 {
    private static final ad5 zzj;
    private int zzb;
    private int zzd;
    private String zze = "";
    private pc5 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        ad5 ad5Var = new ad5();
        zzj = ad5Var;
        mp5.l(ad5.class, ad5Var);
    }

    public static xc5 w() {
        return (xc5) zzj.g();
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ad5();
        }
        if (i2 == 4) {
            return new xc5(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final int p() {
        return this.zzd;
    }

    public final String q() {
        return this.zze;
    }

    public final pc5 r() {
        pc5 pc5Var = this.zzf;
        return pc5Var == null ? pc5.w() : pc5Var;
    }

    public final boolean s() {
        return this.zzg;
    }

    public final boolean t() {
        return this.zzh;
    }

    public final boolean u() {
        return (this.zzb & 32) != 0;
    }

    public final boolean v() {
        return this.zzi;
    }

    public final /* synthetic */ void x(String str) {
        this.zzb |= 2;
        this.zze = str;
    }
}
