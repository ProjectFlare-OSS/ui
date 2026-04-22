package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kd5 extends mp5 {
    private static final kd5 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        kd5 kd5Var = new kd5();
        zzf = kd5Var;
        mp5.l(kd5.class, kd5Var);
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            tc5 tc5Var = tc5.e;
            return new or5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", tc5Var, "zze", tc5Var});
        }
        if (i2 == 3) {
            return new kd5();
        }
        if (i2 == 4) {
            return new sc5(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }

    public final int o() {
        int iS = z34.S(this.zzd);
        if (iS == 0) {
            return 1;
        }
        return iS;
    }

    public final int p() {
        int iS = z34.S(this.zze);
        if (iS == 0) {
            return 1;
        }
        return iS;
    }
}
