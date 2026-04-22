package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ic5 extends mp5 {
    private static final ic5 zzi;
    private int zzb;
    private int zzd;
    private zp5 zze;
    private zp5 zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        ic5 ic5Var = new ic5();
        zzi = ic5Var;
        mp5.l(ic5.class, ic5Var);
    }

    public ic5() {
        nr5 nr5Var = nr5.e;
        this.zze = nr5Var;
        this.zzf = nr5Var;
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zzd", "zze", ad5.class, "zzf", mc5.class, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new ic5();
        }
        if (i2 == 4) {
            return new hc5(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final int p() {
        return this.zzd;
    }

    public final List q() {
        return this.zze;
    }

    public final int r() {
        return this.zze.size();
    }

    public final ad5 s(int i) {
        return (ad5) this.zze.get(i);
    }

    public final zp5 t() {
        return this.zzf;
    }

    public final int u() {
        return this.zzf.size();
    }

    public final mc5 v(int i) {
        return (mc5) this.zzf.get(i);
    }

    public final void w(int i, ad5 ad5Var) {
        zp5 zp5Var = this.zze;
        if (!((in5) zp5Var).a) {
            int size = zp5Var.size();
            this.zze = zp5Var.C(size + size);
        }
        this.zze.set(i, ad5Var);
    }

    public final void x(int i, mc5 mc5Var) {
        zp5 zp5Var = this.zzf;
        if (!((in5) zp5Var).a) {
            int size = zp5Var.size();
            this.zzf = zp5Var.C(size + size);
        }
        this.zzf.set(i, mc5Var);
    }
}
