package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r20 implements oi2 {
    public final /* synthetic */ int a;
    public long b;
    public Object c;

    public r20(px pxVar) {
        this.a = 1;
        pxVar.getClass();
        this.c = pxVar;
        this.b = 262144L;
    }

    public void a(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        r20 r20Var = (r20) this.c;
        if (r20Var != null) {
            r20Var.a(i - 64);
        }
    }

    public int b(int i) {
        r20 r20Var = (r20) this.c;
        if (r20Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(((1 << i) - 1) & j);
        }
        if (i < 64) {
            return Long.bitCount(((1 << i) - 1) & this.b);
        }
        return Long.bitCount(this.b) + r20Var.b(i - 64);
    }

    @Override // defpackage.oi2
    public /* synthetic */ void c(Exception exc) {
        x24 x24Var = (x24) this.c;
        ((AtomicLong) x24Var.d).set(this.b);
    }

    public void d() {
        if (((r20) this.c) == null) {
            this.c = new r20();
        }
    }

    public boolean e(int i) {
        if (i < 64) {
            return ((1 << i) & this.b) != 0;
        }
        d();
        return ((r20) this.c).e(i - 64);
    }

    public void f(int i, boolean z) {
        if (i >= 64) {
            d();
            ((r20) this.c).f(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            j(i);
        } else {
            a(i);
        }
        if (z2 || ((r20) this.c) != null) {
            d();
            ((r20) this.c).f(0, z2);
        }
    }

    public ge1 g() {
        te2 te2Var = new te2(25);
        while (true) {
            String strS = ((px) this.c).s(this.b);
            this.b -= (long) strS.length();
            if (strS.length() == 0) {
                return te2Var.q();
            }
            int iR = bs3.R(strS, ':', 1, 4);
            if (iR != -1) {
                te2Var.o(strS.substring(0, iR), strS.substring(iR + 1));
            } else if (strS.charAt(0) == ':') {
                te2Var.o("", strS.substring(1));
            } else {
                te2Var.o("", strS);
            }
        }
    }

    public boolean h(int i) {
        if (i >= 64) {
            d();
            return ((r20) this.c).h(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        r20 r20Var = (r20) this.c;
        if (r20Var != null) {
            if (r20Var.e(0)) {
                j(63);
            }
            ((r20) this.c).h(0);
        }
        return z;
    }

    public void i() {
        this.b = 0L;
        r20 r20Var = (r20) this.c;
        if (r20Var != null) {
            r20Var.i();
        }
    }

    public void j(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            d();
            ((r20) this.c).j(i - 64);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                if (((r20) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((r20) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    public r20(ke1 ke1Var) {
        this.a = 3;
        n95.j(ke1Var);
        this.c = ke1Var;
    }

    public /* synthetic */ r20(x24 x24Var, long j) {
        this.a = 2;
        this.c = x24Var;
        this.b = j;
    }

    public r20() {
        this.a = 0;
        this.b = 0L;
    }
}
