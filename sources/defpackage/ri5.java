package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ri5 extends lv5 {
    private static final ri5 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private long zzg;
    private int zzh;

    static {
        ri5 ri5Var = new ri5();
        zzb = ri5Var;
        lv5.k(ri5.class, ri5Var);
    }

    public static mi5 l() {
        return (mi5) zzb.g();
    }

    public static /* synthetic */ void m(ri5 ri5Var, hg5 hg5Var) {
        ri5Var.zzf = hg5Var;
        ri5Var.zze = 38;
    }

    public static /* synthetic */ void n(ri5 ri5Var, long j) {
        ri5Var.zzd |= 1;
        ri5Var.zzg = j;
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0019\u0001\u0001\b&\u0019\u0000\u0000\u0000\b<\u0000\tဂ\u0000\u000b<\u0000\f<\u0000\r<\u0000\u000f<\u0000\u0011<\u0000\u0012<\u0000\u0013<\u0000\u0014<\u0000\u0015<\u0000\u0016<\u0000\u0019<\u0000\u001a<\u0000\u001b<\u0000\u001dင\u0001\u001e<\u0000\u001f<\u0000 <\u0000!<\u0000\"<\u0000#<\u0000$<\u0000%<\u0000&<\u0000", new Object[]{"zzf", "zze", "zzd", un5.class, "zzg", cp5.class, rj5.class, fc5.class, km5.class, cd5.class, ki5.class, rc5.class, ie5.class, jk5.class, zk5.class, gr5.class, mo5.class, ms5.class, "zzh", js5.class, lp5.class, df5.class, qq5.class, iq5.class, fd5.class, us5.class, mr5.class, hg5.class});
        }
        if (i2 == 3) {
            return new ri5();
        }
        if (i2 == 4) {
            return new mi5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
