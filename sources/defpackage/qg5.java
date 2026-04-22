package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qg5 extends mp5 {
    private static final qg5 zzh;
    private int zzb;
    private int zzd;
    private xi5 zze;
    private xi5 zzf;
    private boolean zzg;

    static {
        qg5 qg5Var = new qg5();
        zzh = qg5Var;
        mp5.l(qg5.class, qg5Var);
    }

    public static ng5 v() {
        return (ng5) zzh.g();
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new qg5();
        }
        if (i2 == 4) {
            return new ng5(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final int p() {
        return this.zzd;
    }

    public final xi5 q() {
        xi5 xi5Var = this.zze;
        return xi5Var == null ? xi5.x() : xi5Var;
    }

    public final boolean r() {
        return (this.zzb & 4) != 0;
    }

    public final xi5 s() {
        xi5 xi5Var = this.zzf;
        return xi5Var == null ? xi5.x() : xi5Var;
    }

    public final boolean t() {
        return (this.zzb & 8) != 0;
    }

    public final boolean u() {
        return this.zzg;
    }

    public final /* synthetic */ void w(int i) {
        this.zzb |= 1;
        this.zzd = i;
    }

    public final /* synthetic */ void x(xi5 xi5Var) {
        this.zze = xi5Var;
        this.zzb |= 2;
    }

    public final /* synthetic */ void y(xi5 xi5Var) {
        this.zzf = xi5Var;
        this.zzb |= 4;
    }

    public final /* synthetic */ void z(boolean z) {
        this.zzb |= 8;
        this.zzg = z;
    }
}
