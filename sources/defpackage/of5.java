package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class of5 extends lv5 {
    private static final of5 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private int zzh;

    static {
        of5 of5Var = new of5();
        zzb = of5Var;
        lv5.k(of5.class, of5Var);
    }

    public static mf5 l() {
        return (mf5) zzb.g();
    }

    public static /* synthetic */ void m(of5 of5Var, int i) {
        of5Var.zzd |= 8;
        of5Var.zzh = i;
    }

    public static /* synthetic */ void n(of5 of5Var) {
        String str = Build.MODEL;
        str.getClass();
        of5Var.zzd |= 4;
        of5Var.zzg = str;
    }

    public static /* synthetic */ void o(of5 of5Var) {
        String str = Build.VERSION.RELEASE;
        str.getClass();
        of5Var.zzd |= 2;
        of5Var.zzf = str;
    }

    public static /* synthetic */ void p(of5 of5Var) {
        of5Var.zze = 1;
        of5Var.zzd = 1 | of5Var.zzd;
    }

    @Override // defpackage.lv5
    public final Object f(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cx5(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new of5();
        }
        if (i2 == 4) {
            return new mf5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
