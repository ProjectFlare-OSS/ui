package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xi5 extends mp5 {
    private static final xi5 zzg;
    private xp5 zzb;
    private xp5 zzd;
    private zp5 zze;
    private zp5 zzf;

    static {
        xi5 xi5Var = new xi5();
        zzg = xi5Var;
        mp5.l(xi5.class, xi5Var);
    }

    public xi5() {
        pq5 pq5Var = pq5.e;
        this.zzb = pq5Var;
        this.zzd = pq5Var;
        nr5 nr5Var = nr5.e;
        this.zze = nr5Var;
        this.zzf = nr5Var;
    }

    public static vi5 w() {
        return (vi5) zzg.g();
    }

    public static xi5 x() {
        return zzg;
    }

    public final void A(List list) {
        List list2 = this.zzd;
        if (!((in5) list2).a) {
            int size = list2.size();
            this.zzd = ((pq5) list2).C(size + size);
        }
        fn5.c(list, this.zzd);
    }

    public final void B() {
        this.zzd = pq5.e;
    }

    public final void C(ArrayList arrayList) {
        zp5 zp5Var = this.zze;
        if (!((in5) zp5Var).a) {
            int size = zp5Var.size();
            this.zze = zp5Var.C(size + size);
        }
        fn5.c(arrayList, this.zze);
    }

    public final void D() {
        this.zze = nr5.e;
    }

    public final void E(Iterable iterable) {
        zp5 zp5Var = this.zzf;
        if (!((in5) zp5Var).a) {
            int size = zp5Var.size();
            this.zzf = zp5Var.C(size + size);
        }
        fn5.c(iterable, this.zzf);
    }

    public final void F() {
        this.zzf = nr5.e;
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzg, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zzd", "zze", lh5.class, "zzf", bj5.class});
        }
        if (i2 == 3) {
            return new xi5();
        }
        if (i2 == 4) {
            return new vi5(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        throw null;
    }

    public final List o() {
        return this.zzb;
    }

    public final int p() {
        return this.zzb.size();
    }

    public final List q() {
        return this.zzd;
    }

    public final int r() {
        return this.zzd.size();
    }

    public final zp5 s() {
        return this.zze;
    }

    public final int t() {
        return this.zze.size();
    }

    public final List u() {
        return this.zzf;
    }

    public final int v() {
        return this.zzf.size();
    }

    public final void y(Iterable iterable) {
        List list = this.zzb;
        if (!((in5) list).a) {
            int size = list.size();
            this.zzb = ((pq5) list).C(size + size);
        }
        fn5.c(iterable, this.zzb);
    }

    public final void z() {
        this.zzb = pq5.e;
    }
}
