package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hg5 extends lv5 {
    private static final hg5 zzb;
    private int zzd;
    private uf5 zze;
    private eg5 zzg;
    private of5 zzh;
    private hf5 zzi;
    private String zzf = "";
    private rv5 zzj = bx5.e;

    static {
        hg5 hg5Var = new hg5();
        zzb = hg5Var;
        lv5.k(hg5.class, hg5Var);
    }

    public static jf5 l() {
        return (jf5) zzb.g();
    }

    public static void m(hg5 hg5Var, String str) {
        str.getClass();
        rv5 rv5Var = hg5Var.zzj;
        if (!((mt5) rv5Var).a) {
            int size = rv5Var.size();
            hg5Var.zzj = rv5Var.i(size + size);
        }
        hg5Var.zzj.add(str);
    }

    public static /* synthetic */ void n(hg5 hg5Var, String str) {
        hg5Var.zzd |= 2;
        hg5Var.zzf = str;
    }

    public static /* synthetic */ void o(hg5 hg5Var, hf5 hf5Var) {
        hg5Var.zzi = hf5Var;
        hg5Var.zzd |= 16;
    }

    public static /* synthetic */ void p(hg5 hg5Var, of5 of5Var) {
        hg5Var.zzh = of5Var;
        hg5Var.zzd |= 8;
    }

    public static /* synthetic */ void q(hg5 hg5Var, uf5 uf5Var) {
        hg5Var.zze = uf5Var;
        hg5Var.zzd |= 1;
    }

    public static /* synthetic */ void r(hg5 hg5Var, eg5 eg5Var) {
        hg5Var.zzg = eg5Var;
        hg5Var.zzd |= 4;
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဉ\u0000\u0002ለ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006Ț", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new hg5();
        }
        if (i2 == 4) {
            return new jf5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
