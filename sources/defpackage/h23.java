package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h23 {
    public final ve a;
    public final pz3 b;
    public final ec2 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public w5 g;
    public long h;
    public final q i;
    public final kc2 j;

    public h23() {
        ve veVar = new ve(9, (byte) 0);
        veVar.c = new long[192];
        veVar.d = new long[192];
        this.a = veVar;
        this.b = new pz3();
        this.c = new ec2();
        this.h = -1L;
        this.i = new q(12, this);
        this.j = new kc2();
    }

    public static boolean c(yf2 yf2Var) {
        tl2 tl2Var = yf2Var.L;
        return (tl2Var == null || w22.q(((oc1) tl2Var).b())) ? false : true;
    }

    public static long g(du1 du1Var) {
        eo eoVar = du1Var.F;
        yf2 yf2Var = (yf2) eoVar.e;
        long jK = 0;
        for (yf2 yf2Var2 = (rk1) eoVar.d; yf2Var2 != null && yf2Var2 != yf2Var; yf2Var2 = yf2Var2.q) {
            if (c(yf2Var2)) {
                return 9223372034707292159L;
            }
            jK = z34.K(jK, yf2Var2.z);
        }
        return jK;
    }

    public static void i(du1 du1Var) {
        if (!du1Var.d || c((yf2) du1Var.F.e)) {
            return;
        }
        du1Var.d = false;
        if (du1Var.h) {
            du1Var.g = g(du1Var);
            du1Var.h = false;
        }
        if (z34.r(du1Var.g, 9223372034707292159L)) {
            return;
        }
        wc2 wc2VarU = du1Var.u();
        Object[] objArr = wc2VarU.a;
        int i = wc2VarU.c;
        for (int i2 = 0; i2 < i; i2++) {
            i((du1) objArr[i2]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instruction units count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h23.a():void");
    }

    public final long b(du1 du1Var) {
        long j;
        int i = du1Var.c & 33554431;
        ve veVar = this.a;
        long[] jArr = (long[]) veVar.c;
        int i2 = veVar.b;
        for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
            if ((((int) jArr[i3 + 2]) & 33554431) == i) {
                j = jArr[i3];
                break;
            }
        }
        j = Long.MAX_VALUE;
        if (j == Long.MAX_VALUE) {
            return 9223372034707292159L;
        }
        return (((long) ((int) j)) & 4294967295L) | (((long) ((int) (j >> 32))) << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(defpackage.du1 r24) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h23.d(du1):void");
    }

    public final void e(du1 du1Var) {
        if (du1Var.i) {
            this.d = true;
            int i = du1Var.c & 33554431;
            ve veVar = this.a;
            long[] jArr = (long[]) veVar.c;
            int i2 = veVar.b;
            int i3 = 0;
            while (true) {
                if (i3 >= jArr.length - 2 || i3 >= i2) {
                    break;
                }
                int i4 = i3 + 2;
                long j = jArr[i4];
                if ((((int) j) & 33554431) == i) {
                    jArr[i4] = (((j >> 63) & 1) << 60) | j;
                    break;
                }
                i3 += 3;
            }
        }
        j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0133, code lost:
    
        r33 = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(defpackage.du1 r37, boolean r38) {
        /*
            Method dump skipped, instruction units count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h23.f(du1, boolean):void");
    }

    public final void h(du1 du1Var) {
        if (du1Var.i) {
            int i = du1Var.c & 33554431;
            ve veVar = this.a;
            long[] jArr = (long[]) veVar.c;
            int i2 = veVar.b;
            int i3 = 0;
            while (true) {
                if (i3 >= jArr.length - 2 || i3 >= i2) {
                    break;
                }
                int i4 = i3 + 2;
                if ((((int) jArr[i4]) & 33554431) == i) {
                    jArr[i3] = -1;
                    jArr[i3 + 1] = -1;
                    jArr[i4] = g23.a;
                    break;
                }
                i3 += 3;
            }
            du1Var.i = false;
            this.d = true;
            this.f = true;
        }
    }

    public final void j() {
        w5 w5Var = this.g;
        boolean z = w5Var != null;
        long j = this.b.b;
        if (j >= 0 || !z) {
            if (this.h == j && z) {
                return;
            }
            if (w5Var != null) {
                Handler handler = x5.a;
                x5.a.removeCallbacks(w5Var);
            }
            Handler handler2 = x5.a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j, 16 + jCurrentTimeMillis);
            this.h = jMax;
            w5 w5Var2 = new w5(0, this.i);
            x5.a.postDelayed(w5Var2, jMax - jCurrentTimeMillis);
            this.g = w5Var2;
        }
    }
}
