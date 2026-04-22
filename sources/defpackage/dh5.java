package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dh5 extends mp5 {
    private static final dh5 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        dh5 dh5Var = new dh5();
        zzf = dh5Var;
        mp5.l(dh5.class, dh5Var);
    }

    public static ch5 o() {
        return (ch5) zzf.g();
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", tc5.h, "zze", tc5.i});
        }
        if (i2 == 3) {
            return new dh5();
        }
        if (i2 == 4) {
            return new ch5(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }

    public final int p() {
        int i;
        int i2 = this.zzd;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i = i2 != 4 ? 0 : 5;
                    }
                } else {
                    i = 3;
                }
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

    public final /* synthetic */ void r(int i) {
        this.zzd = i - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void s(int i) {
        this.zze = i - 1;
        this.zzb |= 2;
    }
}
