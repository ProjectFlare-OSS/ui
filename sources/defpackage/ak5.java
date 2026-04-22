package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ak5 extends mp5 {
    private static final ak5 zzf;
    private int zzb;
    private zp5 zzd = nr5.e;
    private pj5 zze;

    static {
        ak5 ak5Var = new ak5();
        zzf = ak5Var;
        mp5.l(ak5.class, ak5Var);
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zzd", fk5.class, "zze"});
        }
        if (i2 == 3) {
            return new ak5();
        }
        if (i2 == 4) {
            return new sc5(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }

    public final List o() {
        return this.zzd;
    }

    public final pj5 p() {
        pj5 pj5Var = this.zze;
        return pj5Var == null ? pj5.q() : pj5Var;
    }
}
