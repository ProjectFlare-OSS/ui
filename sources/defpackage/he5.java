package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class he5 extends mp5 {
    private static final he5 zzi;
    private int zzb;
    private zp5 zzd;
    private zp5 zze;
    private zp5 zzf;
    private boolean zzg;
    private zp5 zzh;

    static {
        he5 he5Var = new he5();
        zzi = he5Var;
        mp5.l(he5.class, he5Var);
    }

    public he5() {
        nr5 nr5Var = nr5.e;
        this.zzd = nr5Var;
        this.zze = nr5Var;
        this.zzf = nr5Var;
        this.zzh = nr5Var;
    }

    public static he5 u() {
        return zzi;
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zzd", hd5.class, "zze", kd5.class, "zzf", ae5.class, "zzg", "zzh", hd5.class});
        }
        if (i2 == 3) {
            return new he5();
        }
        if (i2 == 4) {
            return new sc5(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        throw null;
    }

    public final List o() {
        return this.zzd;
    }

    public final List p() {
        return this.zze;
    }

    public final List q() {
        return this.zzf;
    }

    public final boolean r() {
        return (this.zzb & 1) != 0;
    }

    public final boolean s() {
        return this.zzg;
    }

    public final zp5 t() {
        return this.zzh;
    }
}
