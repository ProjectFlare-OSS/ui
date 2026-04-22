package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mc5 extends mp5 {
    private static final mc5 zzl;
    private int zzb;
    private int zzd;
    private String zze = "";
    private zp5 zzf = nr5.e;
    private boolean zzg;
    private vc5 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        mc5 mc5Var = new mc5();
        zzl = mc5Var;
        mp5.l(mc5.class, mc5Var);
    }

    public static jc5 A() {
        return (jc5) zzl.g();
    }

    public final /* synthetic */ void B(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    public final void C(int i, pc5 pc5Var) {
        zp5 zp5Var = this.zzf;
        if (!((in5) zp5Var).a) {
            int size = zp5Var.size();
            this.zzf = zp5Var.C(size + size);
        }
        this.zzf.set(i, pc5Var);
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", pc5.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new mc5();
        }
        if (i2 == 4) {
            return new jc5(zzl);
        }
        if (i2 == 5) {
            return zzl;
        }
        throw null;
    }

    public final boolean o() {
        return (this.zzb & 1) != 0;
    }

    public final int p() {
        return this.zzd;
    }

    public final String q() {
        return this.zze;
    }

    public final List r() {
        return this.zzf;
    }

    public final int s() {
        return this.zzf.size();
    }

    public final pc5 t(int i) {
        return (pc5) this.zzf.get(i);
    }

    public final boolean u() {
        return (this.zzb & 8) != 0;
    }

    public final vc5 v() {
        vc5 vc5Var = this.zzh;
        return vc5Var == null ? vc5.x() : vc5Var;
    }

    public final boolean w() {
        return this.zzi;
    }

    public final boolean x() {
        return this.zzj;
    }

    public final boolean y() {
        return (this.zzb & 64) != 0;
    }

    public final boolean z() {
        return this.zzk;
    }
}
