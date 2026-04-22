package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pj5 extends mp5 {
    private static final pj5 zzd;
    private zp5 zzb = nr5.e;

    static {
        pj5 pj5Var = new pj5();
        zzd = pj5Var;
        mp5.l(pj5.class, pj5Var);
    }

    public static pj5 q() {
        return zzd;
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", sj5.class});
        }
        if (i2 == 3) {
            return new pj5();
        }
        if (i2 == 4) {
            return new sc5(zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        throw null;
    }

    public final List o() {
        return this.zzb;
    }

    public final int p() {
        return this.zzb.size();
    }
}
