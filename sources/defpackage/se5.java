package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class se5 extends mp5 {
    private static final se5 zzu;
    private int zzb;
    private long zzd;
    private String zze = "";
    private int zzf;
    private zp5 zzg;
    private zp5 zzh;
    private zp5 zzi;
    private String zzj;
    private boolean zzk;
    private zp5 zzl;
    private zp5 zzm;
    private String zzn;
    private String zzo;
    private he5 zzp;
    private ye5 zzq;
    private kf5 zzr;
    private bf5 zzs;
    private ve5 zzt;

    static {
        se5 se5Var = new se5();
        zzu = se5Var;
        mp5.l(se5.class, se5Var);
    }

    public se5() {
        nr5 nr5Var = nr5.e;
        this.zzg = nr5Var;
        this.zzh = nr5Var;
        this.zzi = nr5Var;
        this.zzj = "";
        this.zzl = nr5Var;
        this.zzm = nr5Var;
        this.zzn = "";
        this.zzo = "";
    }

    public static qe5 E() {
        return (qe5) zzu.g();
    }

    public static se5 F() {
        return zzu;
    }

    public final boolean A() {
        return (this.zzb & UserMetadata.MAX_ROLLOUT_ASSIGNMENTS) != 0;
    }

    public final he5 B() {
        he5 he5Var = this.zzp;
        return he5Var == null ? he5.u() : he5Var;
    }

    public final boolean C() {
        return (this.zzb & 512) != 0;
    }

    public final kf5 D() {
        kf5 kf5Var = this.zzr;
        return kf5Var == null ? kf5.q() : kf5Var;
    }

    public final void G(int i, ne5 ne5Var) {
        zp5 zp5Var = this.zzh;
        if (!((in5) zp5Var).a) {
            int size = zp5Var.size();
            this.zzh = zp5Var.C(size + size);
        }
        this.zzh.set(i, ne5Var);
    }

    public final void H() {
        this.zzi = nr5.e;
    }

    public final void I() {
        this.zzl = nr5.e;
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzu, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", ff5.class, "zzh", ne5.class, "zzi", ic5.class, "zzj", "zzk", "zzl", ak5.class, "zzm", je5.class, "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt"});
        }
        if (i2 == 3) {
            return new se5();
        }
        if (i2 == 4) {
            return new qe5(zzu);
        }
        if (i2 == 5) {
            return zzu;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final long p() {
        return this.zzd;
    }

    public final boolean q() {
        return (this.zzb & 2) != 0;
    }

    public final String r() {
        return this.zze;
    }

    public final zp5 s() {
        return this.zzg;
    }

    public final int t() {
        return this.zzh.size();
    }

    public final ne5 u(int i) {
        return (ne5) this.zzh.get(i);
    }

    public final zp5 v() {
        return this.zzi;
    }

    public final zp5 w() {
        return this.zzl;
    }

    public final int x() {
        return this.zzl.size();
    }

    public final List y() {
        return this.zzm;
    }

    public final String z() {
        return this.zzn;
    }
}
