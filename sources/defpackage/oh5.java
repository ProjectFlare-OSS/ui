package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oh5 extends mp5 {
    private static final oh5 zzj;
    private int zzb;
    private zp5 zzd = nr5.e;
    private String zze = "";
    private long zzf;
    private long zzg;
    private int zzh;
    private long zzi;

    static {
        oh5 oh5Var = new oh5();
        zzj = oh5Var;
        mp5.l(oh5.class, oh5Var);
    }

    public static nh5 y() {
        return (nh5) zzj.g();
    }

    public final /* synthetic */ void A(uh5 uh5Var) {
        uh5Var.getClass();
        I();
        this.zzd.add(uh5Var);
    }

    public final /* synthetic */ void B(Iterable iterable) {
        I();
        fn5.c(iterable, this.zzd);
    }

    public final void C() {
        this.zzd = nr5.e;
    }

    public final /* synthetic */ void D(int i) {
        I();
        this.zzd.remove(i);
    }

    public final /* synthetic */ void E(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void F(long j) {
        this.zzb |= 2;
        this.zzf = j;
    }

    public final /* synthetic */ void G(long j) {
        this.zzb |= 4;
        this.zzg = j;
    }

    public final /* synthetic */ void H(long j) {
        this.zzb |= 16;
        this.zzi = j;
    }

    public final void I() {
        zp5 zp5Var = this.zzd;
        if (((in5) zp5Var).a) {
            return;
        }
        int size = zp5Var.size();
        this.zzd = zp5Var.C(size + size);
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004", new Object[]{"zzb", "zzd", uh5.class, "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new oh5();
        }
        if (i2 == 4) {
            return new nh5(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        throw null;
    }

    public final List o() {
        return this.zzd;
    }

    public final int p() {
        return this.zzd.size();
    }

    public final uh5 q(int i) {
        return (uh5) this.zzd.get(i);
    }

    public final String r() {
        return this.zze;
    }

    public final boolean s() {
        return (this.zzb & 2) != 0;
    }

    public final long t() {
        return this.zzf;
    }

    public final boolean u() {
        return (this.zzb & 4) != 0;
    }

    public final long v() {
        return this.zzg;
    }

    public final boolean w() {
        return (this.zzb & 8) != 0;
    }

    public final int x() {
        return this.zzh;
    }

    public final /* synthetic */ void z(int i, uh5 uh5Var) {
        I();
        this.zzd.set(i, uh5Var);
    }
}
