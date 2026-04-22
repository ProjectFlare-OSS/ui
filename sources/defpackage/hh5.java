package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hh5 extends mp5 {
    private static final hh5 zzd;
    private zp5 zzb = nr5.e;

    static {
        hh5 hh5Var = new hh5();
        zzd = hh5Var;
        mp5.l(hh5.class, hh5Var);
    }

    public static sg5 p() {
        return (sg5) zzd.g();
    }

    public static hh5 q() {
        return zzd;
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", dh5.class});
        }
        if (i2 == 3) {
            return new hh5();
        }
        if (i2 == 4) {
            return new sg5(zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        throw null;
    }

    public final List o() {
        return this.zzb;
    }

    public final void r(ArrayList arrayList) {
        zp5 zp5Var = this.zzb;
        if (!((in5) zp5Var).a) {
            int size = zp5Var.size();
            this.zzb = zp5Var.C(size + size);
        }
        fn5.c(arrayList, this.zzb);
    }
}
