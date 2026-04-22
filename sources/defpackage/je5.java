package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class je5 extends mp5 {
    private static final je5 zzg;
    private int zzb;
    private String zzd = "";
    private zp5 zze = nr5.e;
    private boolean zzf;

    static {
        je5 je5Var = new je5();
        zzg = je5Var;
        mp5.l(je5.class, je5Var);
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zzd", "zze", bf5.class, "zzf"});
        }
        if (i2 == 3) {
            return new je5();
        }
        if (i2 == 4) {
            return new sc5(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        throw null;
    }

    public final String o() {
        return this.zzd;
    }
}
