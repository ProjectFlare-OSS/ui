package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gi5 extends mp5 {
    private static final gi5 zzh;
    private int zzb;
    private zp5 zzd = nr5.e;
    private String zze = "";
    private String zzf = "";
    private int zzg;

    static {
        gi5 gi5Var = new gi5();
        zzh = gi5Var;
        mp5.l(gi5.class, gi5Var);
    }

    public static bi5 v() {
        return (bi5) zzh.g();
    }

    public static bi5 w(gi5 gi5Var) {
        gp5 gp5VarG = zzh.g();
        gp5VarG.g(gi5Var);
        return (bi5) gp5VarG;
    }

    public final void A() {
        this.zzd = nr5.e;
    }

    public final /* synthetic */ void B(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void C(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final void D() {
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
            return new or5(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", li5.class, "zze", "zzf", "zzg", tc5.j});
        }
        if (i2 == 3) {
            return new gi5();
        }
        if (i2 == 4) {
            return new bi5(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        throw null;
    }

    public final List o() {
        return this.zzd;
    }

    public final int p() {
        return this.zzd.size();
    }

    public final li5 q(int i) {
        return (li5) this.zzd.get(i);
    }

    public final boolean r() {
        return (this.zzb & 1) != 0;
    }

    public final String s() {
        return this.zze;
    }

    public final boolean t() {
        return (this.zzb & 2) != 0;
    }

    public final String u() {
        return this.zzf;
    }

    public final /* synthetic */ void x(int i, li5 li5Var) {
        D();
        this.zzd.set(i, li5Var);
    }

    public final /* synthetic */ void y(li5 li5Var) {
        D();
        this.zzd.add(li5Var);
    }

    public final /* synthetic */ void z(ArrayList arrayList) {
        D();
        fn5.c(arrayList, this.zzd);
    }
}
