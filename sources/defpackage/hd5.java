package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hd5 extends mp5 {
    private static final hd5 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        hd5 hd5Var = new hd5();
        zzg = hd5Var;
        mp5.l(hd5.class, hd5Var);
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", tc5.e, "zze", tc5.d, "zzf", tc5.f});
        }
        if (i2 == 3) {
            return new hd5();
        }
        if (i2 == 4) {
            return new sc5(zzg);
        }
        if (i2 == 5) {
            return zzg;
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
        int i;
        int i2 = this.zze;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                i = i2 != 2 ? 0 : 3;
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public final int q() {
        int i;
        int i2 = this.zzf;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                i = i2 != 2 ? 0 : 3;
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }
}
