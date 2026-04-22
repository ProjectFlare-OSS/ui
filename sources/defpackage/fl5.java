package defpackage;

import android.os.Build;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fl5 extends gd5 {
    private static final fl5 zzb;
    private int zzd;
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzs;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        fl5 fl5Var = new fl5();
        zzb = fl5Var;
        gd5.f(fl5.class, fl5Var);
    }

    public static /* synthetic */ void A(fl5 fl5Var, int i) {
        fl5Var.zzd |= 256;
        fl5Var.zzm = i;
    }

    public static /* synthetic */ void B(fl5 fl5Var, int i) {
        fl5Var.zzd |= 8;
        fl5Var.zzh = i;
    }

    public static /* synthetic */ void C(fl5 fl5Var, long j) {
        fl5Var.zzd |= 16;
        fl5Var.zzi = j;
    }

    public static /* synthetic */ void D(fl5 fl5Var, long j) {
        fl5Var.zzd |= 32;
        fl5Var.zzj = j;
    }

    public static /* synthetic */ void o(fl5 fl5Var) {
        fl5Var.zzd |= 512;
        fl5Var.zzn = 846465066L;
    }

    public static /* synthetic */ void p(fl5 fl5Var, String str) {
        str.getClass();
        fl5Var.zzd |= 4;
        fl5Var.zzg = str;
    }

    public static /* synthetic */ void q(fl5 fl5Var) {
        String str = Build.BRAND;
        str.getClass();
        fl5Var.zzd |= UserMetadata.MAX_ATTRIBUTE_SIZE;
        fl5Var.zzo = str;
    }

    public static /* synthetic */ void r(fl5 fl5Var) {
        String str = Build.FINGERPRINT;
        str.getClass();
        fl5Var.zzd |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
        fl5Var.zzr = str;
    }

    public static /* synthetic */ void s(fl5 fl5Var) {
        String str = Build.MANUFACTURER;
        str.getClass();
        fl5Var.zzd |= 4096;
        fl5Var.zzq = str;
    }

    public static /* synthetic */ void t(fl5 fl5Var) {
        String str = Build.MODEL;
        str.getClass();
        fl5Var.zzd |= 2048;
        fl5Var.zzp = str;
    }

    public static /* synthetic */ void u(fl5 fl5Var, int i) {
        fl5Var.zzd |= 16384;
        fl5Var.zzs = i;
    }

    public static /* synthetic */ void v(fl5 fl5Var, boolean z) {
        fl5Var.zzd |= 64;
        fl5Var.zzk = z;
    }

    public static /* synthetic */ void w(fl5 fl5Var) {
        fl5Var.zzd |= 1;
        fl5Var.zze = "8.3.0";
    }

    public static /* synthetic */ void x(fl5 fl5Var, String str) {
        fl5Var.zzd |= 2;
        fl5Var.zzf = str;
    }

    public static al5 y() {
        return (al5) zzb.k();
    }

    public static /* synthetic */ void z(fl5 fl5Var, int i) {
        fl5Var.zzd |= UserMetadata.MAX_ROLLOUT_ASSIGNMENTS;
        fl5Var.zzl = i;
    }

    @Override // defpackage.gd5
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ah5(zzb, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new fl5();
        }
        if (i2 == 4) {
            return new al5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
