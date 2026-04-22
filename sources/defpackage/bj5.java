package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bj5 extends mp5 {
    private static final bj5 zzf;
    private int zzb;
    private int zzd;
    private xp5 zze = pq5.e;

    static {
        bj5 bj5Var = new bj5();
        zzf = bj5Var;
        mp5.l(bj5.class, bj5Var);
    }

    public static zi5 t() {
        return (zi5) zzf.g();
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new bj5();
        }
        if (i2 == 4) {
            return new zi5(zzf);
        }
        if (i2 == 5) {
            return zzf;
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

    public final long s(int i) {
        return ((pq5) this.zze).b(i);
    }

    public final /* synthetic */ void u(int i) {
        this.zzb |= 1;
        this.zzd = i;
    }

    public final void v(List list) {
        List list2 = this.zze;
        if (!((in5) list2).a) {
            int size = list2.size();
            this.zze = ((pq5) list2).C(size + size);
        }
        fn5.c(list, this.zze);
    }
}
