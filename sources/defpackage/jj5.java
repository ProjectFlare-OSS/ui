package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jj5 extends mp5 {
    private static final jj5 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        jj5 jj5Var = new jj5();
        zzg = jj5Var;
        mp5.l(jj5.class, jj5Var);
    }

    public static dj5 p() {
        return (dj5) zzg.g();
    }

    public static jj5 q() {
        return zzg;
    }

    @Override // defpackage.mp5
    public final Object n(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new or5(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", tc5.n, "zze", tc5.l, "zzf", tc5.m});
        }
        if (i2 == 3) {
            return new jj5();
        }
        if (i2 == 4) {
            return new dj5(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        throw null;
    }

    public final int o() {
        int iA = pk4.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final void r(int i) {
        this.zze = pk4.d(i);
        this.zzb |= 2;
    }

    public final int s() {
        int i;
        int i2 = this.zzd;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i = i2 != 4 ? 0 : 5;
                    }
                } else {
                    i = 3;
                }
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0017 A[PHI: r2
      0x0017: PHI (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:7:0x0009, B:11:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int t() {
        /*
            r3 = this;
            int r3 = r3.zzf
            r0 = 1
            if (r3 == 0) goto L19
            r1 = 2
            if (r3 == r0) goto L1a
            r2 = 3
            if (r3 == r1) goto L17
            r1 = 4
            if (r3 == r2) goto L1a
            r2 = 5
            if (r3 == r1) goto L17
            if (r3 == r2) goto L15
            r1 = 0
            goto L1a
        L15:
            r1 = 6
            goto L1a
        L17:
            r1 = r2
            goto L1a
        L19:
            r1 = r0
        L1a:
            if (r1 != 0) goto L1d
            return r0
        L1d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj5.t():int");
    }

    public final /* synthetic */ void u(int i) {
        this.zzd = i - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void v(int i) {
        this.zzf = i - 1;
        this.zzb |= 4;
    }
}
