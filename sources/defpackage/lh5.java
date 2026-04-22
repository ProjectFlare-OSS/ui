package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lh5 extends mp5 {
    private static final lh5 zzf;
    private int zzb;
    private int zzd;
    private long zze;

    static {
        lh5 lh5Var = new lh5();
        zzf = lh5Var;
        mp5.l(lh5.class, lh5Var);
    }

    public static ih5 s() {
        return (ih5) zzf.g();
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new lh5();
        }
        if (i2 == 4) {
            return new ih5(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final int p() {
        return this.zzd;
    }

    public final boolean q() {
        return (this.zzb & 2) != 0;
    }

    public final long r() {
        return this.zze;
    }

    public final /* synthetic */ void t(int i) {
        this.zzb |= 1;
        this.zzd = i;
    }

    public final /* synthetic */ void u(long j) {
        this.zzb |= 2;
        this.zze = j;
    }
}
