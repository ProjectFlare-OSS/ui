package ads_mobile_sdk;

import defpackage.cz4;
import defpackage.du4;
import defpackage.ki4;
import defpackage.ro4;
import defpackage.sr4;
import defpackage.uo4;
import defpackage.xt4;
import defpackage.xw;
import defpackage.ym4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class es implements ym4 {
    public final ds a;
    public int b;
    public int c;
    public int d = 0;

    public es(ds dsVar) {
        ds dsVar2 = (ds) o41.a(dsVar, "input");
        this.a = dsVar2;
        dsVar2.c = this;
    }

    public final Object a(dd3 dd3Var, Class cls, oh0 oh0Var) throws sa1 {
        switch (dd3Var.ordinal()) {
            case 0:
                b(1);
                return Double.valueOf(this.a.e());
            case 1:
                b(5);
                return Float.valueOf(this.a.i());
            case 2:
                b(0);
                return Long.valueOf(this.a.k());
            case 3:
                b(0);
                return Long.valueOf(this.a.t());
            case 4:
                b(0);
                return Integer.valueOf(this.a.j());
            case 5:
                b(1);
                return Long.valueOf(this.a.h());
            case 6:
                b(5);
                return Integer.valueOf(this.a.g());
            case 7:
                b(0);
                return Boolean.valueOf(this.a.c());
            case 8:
                b(2);
                return this.a.q();
            case 9:
            default:
                xw.l("unsupported field type.");
                return null;
            case 10:
                b(2);
                xt4 xt4VarA = r92.c.a(cls);
                ro0 ro0VarA = xt4VarA.a();
                b(ro0VarA, xt4VarA, oh0Var);
                xt4VarA.c(ro0VarA);
                return ro0VarA;
            case 11:
                b(2);
                return this.a.d();
            case 12:
                b(0);
                return Integer.valueOf(this.a.s());
            case 13:
                b(0);
                return Integer.valueOf(this.a.f());
            case 14:
                b(5);
                return Integer.valueOf(this.a.l());
            case 15:
                b(1);
                return Long.valueOf(this.a.m());
            case 16:
                b(0);
                return Integer.valueOf(this.a.n());
            case 17:
                b(0);
                return Long.valueOf(this.a.o());
        }
    }

    public final void b(Object obj, xt4 xt4Var, oh0 oh0Var) throws sa1 {
        int iS = this.a.s();
        ds dsVar = this.a;
        if (dsVar.a + dsVar.b >= 100) {
            ki4.l("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return;
        }
        int iD = dsVar.d(iS);
        this.a.a++;
        xt4Var.a(obj, this, oh0Var);
        this.a.a(0);
        r4.a--;
        this.a.c(iD);
    }

    public final void c(sr4 sr4Var) throws sa1 {
        int iR;
        if (sr4Var instanceof ro4) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 1) {
            do {
                sr4Var.add(Double.valueOf(this.a.e()));
                if (this.a.b()) {
                    return;
                } else {
                    iR = this.a.r();
                }
            } while (iR == this.b);
            this.d = iR;
            return;
        }
        if (i != 2) {
            ki4.n();
            return;
        }
        int iS = this.a.s();
        d(iS);
        int iA = this.a.a() + iS;
        do {
            sr4Var.add(Double.valueOf(this.a.e()));
        } while (this.a.a() < iA);
    }

    public final void d(sr4 sr4Var) throws sa1 {
        int iR;
        int iR2;
        boolean z = sr4Var instanceof g41;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    sr4Var.add(Integer.valueOf(this.a.f()));
                    if (this.a.b()) {
                        return;
                    } else {
                        iR = this.a.r();
                    }
                } while (iR == this.b);
                this.d = iR;
                return;
            }
            if (i2 != 2) {
                ki4.n();
                return;
            }
            int iA = this.a.a() + this.a.s();
            do {
                sr4Var.add(Integer.valueOf(this.a.f()));
            } while (this.a.a() < iA);
            a(iA);
            return;
        }
        g41 g41Var = (g41) sr4Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                g41Var.b(this.a.f());
                if (this.a.b()) {
                    return;
                } else {
                    iR2 = this.a.r();
                }
            } while (iR2 == this.b);
            this.d = iR2;
            return;
        }
        if (i3 != 2) {
            ki4.n();
            return;
        }
        int iA2 = this.a.a() + this.a.s();
        do {
            g41Var.b(this.a.f());
        } while (this.a.a() < iA2);
        a(iA2);
    }

    public final void e(sr4 sr4Var) throws sa1 {
        int iR;
        int iR2;
        boolean z = sr4Var instanceof g41;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iS = this.a.s();
                c(iS);
                int iA = this.a.a() + iS;
                do {
                    sr4Var.add(Integer.valueOf(this.a.g()));
                } while (this.a.a() < iA);
                return;
            }
            if (i2 != 5) {
                ki4.n();
                return;
            }
            do {
                sr4Var.add(Integer.valueOf(this.a.g()));
                if (this.a.b()) {
                    return;
                } else {
                    iR = this.a.r();
                }
            } while (iR == this.b);
            this.d = iR;
            return;
        }
        g41 g41Var = (g41) sr4Var;
        int i3 = i & 7;
        if (i3 == 2) {
            int iS2 = this.a.s();
            c(iS2);
            int iA2 = this.a.a() + iS2;
            do {
                g41Var.b(this.a.g());
            } while (this.a.a() < iA2);
            return;
        }
        if (i3 != 5) {
            ki4.n();
            return;
        }
        do {
            g41Var.b(this.a.g());
            if (this.a.b()) {
                return;
            } else {
                iR2 = this.a.r();
            }
        } while (iR2 == this.b);
        this.d = iR2;
    }

    public final void f(sr4 sr4Var) throws sa1 {
        int iR;
        int iR2;
        boolean z = sr4Var instanceof le1;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    sr4Var.add(Long.valueOf(this.a.h()));
                    if (this.a.b()) {
                        return;
                    } else {
                        iR = this.a.r();
                    }
                } while (iR == this.b);
                this.d = iR;
                return;
            }
            if (i2 != 2) {
                ki4.n();
                return;
            }
            int iS = this.a.s();
            d(iS);
            int iA = this.a.a() + iS;
            do {
                sr4Var.add(Long.valueOf(this.a.h()));
            } while (this.a.a() < iA);
            return;
        }
        le1 le1Var = (le1) sr4Var;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                le1Var.a(this.a.h());
                if (this.a.b()) {
                    return;
                } else {
                    iR2 = this.a.r();
                }
            } while (iR2 == this.b);
            this.d = iR2;
            return;
        }
        if (i3 != 2) {
            ki4.n();
            return;
        }
        int iS2 = this.a.s();
        d(iS2);
        int iA2 = this.a.a() + iS2;
        do {
            le1Var.a(this.a.h());
        } while (this.a.a() < iA2);
    }

    public final void g(sr4 sr4Var) throws sa1 {
        int iR;
        if (sr4Var instanceof uo4) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 2) {
            int iS = this.a.s();
            c(iS);
            int iA = this.a.a() + iS;
            do {
                sr4Var.add(Float.valueOf(this.a.i()));
            } while (this.a.a() < iA);
            return;
        }
        if (i != 5) {
            ki4.n();
            return;
        }
        do {
            sr4Var.add(Float.valueOf(this.a.i()));
            if (this.a.b()) {
                return;
            } else {
                iR = this.a.r();
            }
        } while (iR == this.b);
        this.d = iR;
    }

    public final void h(sr4 sr4Var) throws sa1 {
        int iR;
        int iR2;
        boolean z = sr4Var instanceof g41;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    sr4Var.add(Integer.valueOf(this.a.j()));
                    if (this.a.b()) {
                        return;
                    } else {
                        iR = this.a.r();
                    }
                } while (iR == this.b);
                this.d = iR;
                return;
            }
            if (i2 != 2) {
                ki4.n();
                return;
            }
            int iA = this.a.a() + this.a.s();
            do {
                sr4Var.add(Integer.valueOf(this.a.j()));
            } while (this.a.a() < iA);
            a(iA);
            return;
        }
        g41 g41Var = (g41) sr4Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                g41Var.b(this.a.j());
                if (this.a.b()) {
                    return;
                } else {
                    iR2 = this.a.r();
                }
            } while (iR2 == this.b);
            this.d = iR2;
            return;
        }
        if (i3 != 2) {
            ki4.n();
            return;
        }
        int iA2 = this.a.a() + this.a.s();
        do {
            g41Var.b(this.a.j());
        } while (this.a.a() < iA2);
        a(iA2);
    }

    public final void i(sr4 sr4Var) throws sa1 {
        int iR;
        int iR2;
        boolean z = sr4Var instanceof le1;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    sr4Var.add(Long.valueOf(this.a.k()));
                    if (this.a.b()) {
                        return;
                    } else {
                        iR = this.a.r();
                    }
                } while (iR == this.b);
                this.d = iR;
                return;
            }
            if (i2 != 2) {
                ki4.n();
                return;
            }
            int iA = this.a.a() + this.a.s();
            do {
                sr4Var.add(Long.valueOf(this.a.k()));
            } while (this.a.a() < iA);
            a(iA);
            return;
        }
        le1 le1Var = (le1) sr4Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                le1Var.a(this.a.k());
                if (this.a.b()) {
                    return;
                } else {
                    iR2 = this.a.r();
                }
            } while (iR2 == this.b);
            this.d = iR2;
            return;
        }
        if (i3 != 2) {
            ki4.n();
            return;
        }
        int iA2 = this.a.a() + this.a.s();
        do {
            le1Var.a(this.a.k());
        } while (this.a.a() < iA2);
        a(iA2);
    }

    public final void j(sr4 sr4Var) throws sa1 {
        int iR;
        int iR2;
        boolean z = sr4Var instanceof g41;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iS = this.a.s();
                c(iS);
                int iA = this.a.a() + iS;
                do {
                    sr4Var.add(Integer.valueOf(this.a.l()));
                } while (this.a.a() < iA);
                return;
            }
            if (i2 != 5) {
                ki4.n();
                return;
            }
            do {
                sr4Var.add(Integer.valueOf(this.a.l()));
                if (this.a.b()) {
                    return;
                } else {
                    iR = this.a.r();
                }
            } while (iR == this.b);
            this.d = iR;
            return;
        }
        g41 g41Var = (g41) sr4Var;
        int i3 = i & 7;
        if (i3 == 2) {
            int iS2 = this.a.s();
            c(iS2);
            int iA2 = this.a.a() + iS2;
            do {
                g41Var.b(this.a.l());
            } while (this.a.a() < iA2);
            return;
        }
        if (i3 != 5) {
            ki4.n();
            return;
        }
        do {
            g41Var.b(this.a.l());
            if (this.a.b()) {
                return;
            } else {
                iR2 = this.a.r();
            }
        } while (iR2 == this.b);
        this.d = iR2;
    }

    public final void k(sr4 sr4Var) throws sa1 {
        int iR;
        int iR2;
        boolean z = sr4Var instanceof le1;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    sr4Var.add(Long.valueOf(this.a.m()));
                    if (this.a.b()) {
                        return;
                    } else {
                        iR = this.a.r();
                    }
                } while (iR == this.b);
                this.d = iR;
                return;
            }
            if (i2 != 2) {
                ki4.n();
                return;
            }
            int iS = this.a.s();
            d(iS);
            int iA = this.a.a() + iS;
            do {
                sr4Var.add(Long.valueOf(this.a.m()));
            } while (this.a.a() < iA);
            return;
        }
        le1 le1Var = (le1) sr4Var;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                le1Var.a(this.a.m());
                if (this.a.b()) {
                    return;
                } else {
                    iR2 = this.a.r();
                }
            } while (iR2 == this.b);
            this.d = iR2;
            return;
        }
        if (i3 != 2) {
            ki4.n();
            return;
        }
        int iS2 = this.a.s();
        d(iS2);
        int iA2 = this.a.a() + iS2;
        do {
            le1Var.a(this.a.m());
        } while (this.a.a() < iA2);
    }

    public final void l(sr4 sr4Var) throws sa1 {
        int iR;
        int iR2;
        boolean z = sr4Var instanceof g41;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    sr4Var.add(Integer.valueOf(this.a.n()));
                    if (this.a.b()) {
                        return;
                    } else {
                        iR = this.a.r();
                    }
                } while (iR == this.b);
                this.d = iR;
                return;
            }
            if (i2 != 2) {
                ki4.n();
                return;
            }
            int iA = this.a.a() + this.a.s();
            do {
                sr4Var.add(Integer.valueOf(this.a.n()));
            } while (this.a.a() < iA);
            a(iA);
            return;
        }
        g41 g41Var = (g41) sr4Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                g41Var.b(this.a.n());
                if (this.a.b()) {
                    return;
                } else {
                    iR2 = this.a.r();
                }
            } while (iR2 == this.b);
            this.d = iR2;
            return;
        }
        if (i3 != 2) {
            ki4.n();
            return;
        }
        int iA2 = this.a.a() + this.a.s();
        do {
            g41Var.b(this.a.n());
        } while (this.a.a() < iA2);
        a(iA2);
    }

    public final void m(sr4 sr4Var) throws sa1 {
        int iR;
        int iR2;
        boolean z = sr4Var instanceof le1;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    sr4Var.add(Long.valueOf(this.a.o()));
                    if (this.a.b()) {
                        return;
                    } else {
                        iR = this.a.r();
                    }
                } while (iR == this.b);
                this.d = iR;
                return;
            }
            if (i2 != 2) {
                ki4.n();
                return;
            }
            int iA = this.a.a() + this.a.s();
            do {
                sr4Var.add(Long.valueOf(this.a.o()));
            } while (this.a.a() < iA);
            a(iA);
            return;
        }
        le1 le1Var = (le1) sr4Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                le1Var.a(this.a.o());
                if (this.a.b()) {
                    return;
                } else {
                    iR2 = this.a.r();
                }
            } while (iR2 == this.b);
            this.d = iR2;
            return;
        }
        if (i3 != 2) {
            ki4.n();
            return;
        }
        int iA2 = this.a.a() + this.a.s();
        do {
            le1Var.a(this.a.o());
        } while (this.a.a() < iA2);
        a(iA2);
    }

    public final void n(sr4 sr4Var) throws sa1 {
        int iR;
        int iR2;
        boolean z = sr4Var instanceof g41;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    sr4Var.add(Integer.valueOf(this.a.s()));
                    if (this.a.b()) {
                        return;
                    } else {
                        iR = this.a.r();
                    }
                } while (iR == this.b);
                this.d = iR;
                return;
            }
            if (i2 != 2) {
                ki4.n();
                return;
            }
            int iA = this.a.a() + this.a.s();
            do {
                sr4Var.add(Integer.valueOf(this.a.s()));
            } while (this.a.a() < iA);
            a(iA);
            return;
        }
        g41 g41Var = (g41) sr4Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                g41Var.b(this.a.s());
                if (this.a.b()) {
                    return;
                } else {
                    iR2 = this.a.r();
                }
            } while (iR2 == this.b);
            this.d = iR2;
            return;
        }
        if (i3 != 2) {
            ki4.n();
            return;
        }
        int iA2 = this.a.a() + this.a.s();
        do {
            g41Var.b(this.a.s());
        } while (this.a.a() < iA2);
        a(iA2);
    }

    public final void o(sr4 sr4Var) throws sa1 {
        int iR;
        int iR2;
        boolean z = sr4Var instanceof le1;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    sr4Var.add(Long.valueOf(this.a.t()));
                    if (this.a.b()) {
                        return;
                    } else {
                        iR = this.a.r();
                    }
                } while (iR == this.b);
                this.d = iR;
                return;
            }
            if (i2 != 2) {
                ki4.n();
                return;
            }
            int iA = this.a.a() + this.a.s();
            do {
                sr4Var.add(Long.valueOf(this.a.t()));
            } while (this.a.a() < iA);
            a(iA);
            return;
        }
        le1 le1Var = (le1) sr4Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                le1Var.a(this.a.t());
                if (this.a.b()) {
                    return;
                } else {
                    iR2 = this.a.r();
                }
            } while (iR2 == this.b);
            this.d = iR2;
            return;
        }
        if (i3 != 2) {
            ki4.n();
            return;
        }
        int iA2 = this.a.a() + this.a.s();
        do {
            le1Var.a(this.a.t());
        } while (this.a.a() < iA2);
        a(iA2);
    }

    public final void b(sr4 sr4Var) throws du4 {
        int iR;
        if ((this.b & 7) == 2) {
            do {
                b(2);
                sr4Var.add(this.a.d());
                if (this.a.b()) {
                    return;
                } else {
                    iR = this.a.r();
                }
            } while (iR == this.b);
            this.d = iR;
            return;
        }
        ki4.n();
    }

    public final void b(int i) throws du4 {
        if ((this.b & 7) == i) {
            return;
        }
        ki4.n();
    }

    public final boolean b() {
        int i;
        if (this.a.b() || (i = this.b) == this.c) {
            return false;
        }
        return this.a.e(i);
    }

    public static void c(int i) throws sa1 {
        if ((i & 3) == 0) {
            return;
        }
        ki4.l("Failed to parse the message.");
    }

    public static void d(int i) throws sa1 {
        if ((i & 7) == 0) {
            return;
        }
        ki4.l("Failed to parse the message.");
    }

    public final void a(Object obj, xt4 xt4Var, oh0 oh0Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            xt4Var.a(obj, this, oh0Var);
            if (this.b == this.c) {
            } else {
                throw new sa1("Failed to parse the message.");
            }
        } finally {
            this.c = i;
        }
    }

    public final void a(sr4 sr4Var) throws sa1 {
        int iR;
        if (!(sr4Var instanceof cz4)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    sr4Var.add(Boolean.valueOf(this.a.c()));
                    if (this.a.b()) {
                        return;
                    } else {
                        iR = this.a.r();
                    }
                } while (iR == this.b);
                this.d = iR;
                return;
            }
            if (i == 2) {
                int iA = this.a.a() + this.a.s();
                do {
                    sr4Var.add(Boolean.valueOf(this.a.c()));
                } while (this.a.a() < iA);
                a(iA);
                return;
            }
            ki4.n();
            return;
        }
        ki4.p();
    }

    public final int a() {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = this.a.r();
        }
        int i2 = this.b;
        if (i2 == 0 || i2 == this.c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    public final void a(sr4 sr4Var, boolean z) throws du4 {
        String strP;
        int iR;
        if ((this.b & 7) == 2) {
            do {
                if (z) {
                    b(2);
                    strP = this.a.q();
                } else {
                    b(2);
                    strP = this.a.p();
                }
                sr4Var.add(strP);
                if (this.a.b()) {
                    return;
                } else {
                    iR = this.a.r();
                }
            } while (iR == this.b);
            this.d = iR;
            return;
        }
        ki4.n();
    }

    public final void a(int i) throws sa1 {
        if (this.a.a() == i) {
            return;
        }
        ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
