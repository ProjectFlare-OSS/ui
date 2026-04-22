package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sj5 extends mp5 {
    private static final sj5 zzf;
    private int zzb;
    private String zzd = "";
    private zp5 zze = nr5.e;

    static {
        sj5 sj5Var = new sj5();
        zzf = sj5Var;
        mp5.l(sj5.class, sj5Var);
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzb", "zzd", "zze", fk5.class});
        }
        if (i2 == 3) {
            return new sj5();
        }
        if (i2 == 4) {
            return new sc5(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }

    public final String o() {
        return this.zzd;
    }

    public final List p() {
        return this.zze;
    }
}
