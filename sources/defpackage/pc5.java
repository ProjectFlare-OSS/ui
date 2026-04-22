package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pc5 extends mp5 {
    private static final pc5 zzh;
    private int zzb;
    private ed5 zzd;
    private vc5 zze;
    private boolean zzf;
    private String zzg = "";

    static {
        pc5 pc5Var = new pc5();
        zzh = pc5Var;
        mp5.l(pc5.class, pc5Var);
    }

    public static pc5 w() {
        return zzh;
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new pc5();
        }
        if (i2 == 4) {
            return new oc5(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final ed5 p() {
        ed5 ed5Var = this.zzd;
        return ed5Var == null ? ed5.v() : ed5Var;
    }

    public final boolean q() {
        return (this.zzb & 2) != 0;
    }

    public final vc5 r() {
        vc5 vc5Var = this.zze;
        return vc5Var == null ? vc5.x() : vc5Var;
    }

    public final boolean s() {
        return (this.zzb & 4) != 0;
    }

    public final boolean t() {
        return this.zzf;
    }

    public final boolean u() {
        return (this.zzb & 8) != 0;
    }

    public final String v() {
        return this.zzg;
    }

    public final /* synthetic */ void x(String str) {
        this.zzb |= 8;
        this.zzg = str;
    }
}
