package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y40 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public Object e;

    public y40(s40 s40Var) {
        this.a = 0;
        this.d = 0;
        lm1.a(s40Var, "input");
        this.e = s40Var;
        s40Var.b = this;
    }

    public static void r0(int i) throws cn1 {
        if ((i & 3) != 0) {
            throw cn1.d();
        }
    }

    public static void s0(int i) throws dn1 {
        if ((i & 3) != 0) {
            throw new dn1("Failed to parse the message.");
        }
    }

    public static void t0(int i) throws en1 {
        if ((i & 3) != 0) {
            throw new en1("Failed to parse the message.");
        }
    }

    public static void u0(int i) throws cn1 {
        if ((i & 7) != 0) {
            throw cn1.d();
        }
    }

    public static void v0(int i) throws dn1 {
        if ((i & 7) != 0) {
            throw new dn1("Failed to parse the message.");
        }
    }

    public static void w0(int i) throws en1 {
        if ((i & 7) != 0) {
            throw new en1("Failed to parse the message.");
        }
    }

    public Object A(tf4 tf4Var, Class cls, ky0 ky0Var) throws bn1, dn1, zm1 {
        v40 v40Var = (v40) this.e;
        int i = 0;
        switch (tf4Var.ordinal()) {
            case 0:
                p0(1);
                return Double.valueOf(v40Var.m());
            case 1:
                p0(5);
                return Float.valueOf(v40Var.q());
            case 2:
                p0(0);
                return Long.valueOf(v40Var.L());
            case 3:
                p0(0);
                return Long.valueOf(v40Var.L());
            case 4:
                p0(0);
                return Integer.valueOf(v40Var.K());
            case 5:
                p0(1);
                return Long.valueOf(v40Var.J());
            case 6:
                p0(5);
                return Integer.valueOf(v40Var.I());
            case 7:
                p0(0);
                return Boolean.valueOf(v40Var.k());
            case 8:
                p0(2);
                byte[] bArrF = v40Var.d;
                int iK = v40Var.K();
                int i2 = v40Var.g;
                int i3 = v40Var.e;
                if (iK <= i3 - i2 && iK > 0) {
                    v40Var.g = i2 + iK;
                    i = i2;
                } else {
                    if (iK == 0) {
                        return "";
                    }
                    if (iK <= i3) {
                        v40Var.O(iK);
                        v40Var.g = iK;
                    } else {
                        bArrF = v40Var.F(iK);
                    }
                }
                return g74.a.r(bArrF, i, iK);
            case 9:
            default:
                xw.l("unsupported field type.");
                return null;
            case 10:
                p0(2);
                md3 md3VarA = py2.c.a(cls);
                ka1 ka1VarD = md3VarA.d();
                j(ka1VarD, md3VarA, ky0Var);
                md3VarA.b(ka1VarD);
                return ka1VarD;
            case 11:
                return p();
            case 12:
                p0(0);
                return Integer.valueOf(v40Var.K());
            case 13:
                p0(0);
                return Integer.valueOf(v40Var.K());
            case 14:
                p0(5);
                return Integer.valueOf(v40Var.I());
            case 15:
                p0(1);
                return Long.valueOf(v40Var.J());
            case 16:
                p0(0);
                return Integer.valueOf(v40Var.w());
            case 17:
                p0(0);
                return Long.valueOf(v40Var.x());
        }
    }

    public Object B(uf4 uf4Var, Class cls, ly0 ly0Var) throws an1, en1, zm1 {
        x40 x40Var = (x40) this.e;
        switch (uf4Var.ordinal()) {
            case 0:
                p0(1);
                return Double.valueOf(x40Var.m());
            case 1:
                p0(5);
                return Float.valueOf(x40Var.q());
            case 2:
                p0(0);
                return Long.valueOf(x40Var.s());
            case 3:
                p0(0);
                return Long.valueOf(x40Var.C());
            case 4:
                p0(0);
                return Integer.valueOf(x40Var.r());
            case 5:
                p0(1);
                return Long.valueOf(x40Var.p());
            case 6:
                p0(5);
                return Integer.valueOf(x40Var.o());
            case 7:
                p0(0);
                return Boolean.valueOf(x40Var.k());
            case 8:
                p0(2);
                return x40Var.z();
            case 9:
            default:
                xw.l("unsupported field type.");
                return null;
            case 10:
                p0(2);
                nd3 nd3VarA = qy2.c.a(cls);
                la1 la1VarD = nd3VarA.d();
                k(la1VarD, nd3VarA, ly0Var);
                nd3VarA.b(la1VarD);
                return la1VarD;
            case 11:
                return q();
            case 12:
                p0(0);
                return Integer.valueOf(x40Var.B());
            case 13:
                p0(0);
                return Integer.valueOf(x40Var.n());
            case 14:
                p0(5);
                return Integer.valueOf(x40Var.u());
            case 15:
                p0(1);
                return Long.valueOf(x40Var.v());
            case 16:
                p0(0);
                return Integer.valueOf(x40Var.w());
            case 17:
                p0(0);
                return Long.valueOf(x40Var.x());
        }
    }

    public void C(jm1 jm1Var) throws cn1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof ol1;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int i3 = s40Var.i();
                r0(i3);
                int iC = s40Var.c() + i3;
                do {
                    jm1Var.add(Integer.valueOf(s40Var.g()));
                } while (s40Var.c() < iC);
                return;
            }
            if (i2 != 5) {
                throw cn1.b();
            }
            do {
                jm1Var.add(Integer.valueOf(s40Var.g()));
                if (s40Var.d()) {
                    return;
                } else {
                    iL = s40Var.l();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        ol1 ol1Var = (ol1) jm1Var;
        int i4 = i & 7;
        if (i4 == 2) {
            int i5 = s40Var.i();
            r0(i5);
            int iC2 = s40Var.c() + i5;
            do {
                ol1Var.b(s40Var.g());
            } while (s40Var.c() < iC2);
            return;
        }
        if (i4 != 5) {
            throw cn1.b();
        }
        do {
            ol1Var.b(s40Var.g());
            if (s40Var.d()) {
                return;
            } else {
                iL2 = s40Var.l();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public void D(km1 km1Var) throws en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 2) {
            int iB = x40Var.B();
            t0(iB);
            int iB2 = x40Var.b() + iB;
            do {
                km1Var.add(Integer.valueOf(x40Var.o()));
            } while (x40Var.b() < iB2);
            return;
        }
        if (i != 5) {
            throw en1.b();
        }
        do {
            km1Var.add(Integer.valueOf(x40Var.o()));
            if (x40Var.c()) {
                return;
            } else {
                iA = x40Var.A();
            }
        } while (iA == this.b);
        this.d = iA;
    }

    public void E(List list) throws dn1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof pl1) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 2) {
            int iK = v40Var.K();
            s0(iK);
            int iB = v40Var.b() + iK;
            do {
                list.add(Integer.valueOf(v40Var.I()));
            } while (v40Var.b() < iB);
            return;
        }
        if (i != 5) {
            throw dn1.b();
        }
        do {
            list.add(Integer.valueOf(v40Var.I()));
            if (v40Var.c()) {
                return;
            } else {
                iA = v40Var.A();
            }
        } while (iA == this.b);
        this.d = iA;
    }

    public void F(jm1 jm1Var) throws cn1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof i02;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    jm1Var.add(Long.valueOf(s40Var.h()));
                    if (s40Var.d()) {
                        return;
                    } else {
                        iL = s40Var.l();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw cn1.b();
            }
            int i3 = s40Var.i();
            u0(i3);
            int iC = s40Var.c() + i3;
            do {
                jm1Var.add(Long.valueOf(s40Var.h()));
            } while (s40Var.c() < iC);
            return;
        }
        i02 i02Var = (i02) jm1Var;
        int i4 = i & 7;
        if (i4 == 1) {
            do {
                i02Var.b(s40Var.h());
                if (s40Var.d()) {
                    return;
                } else {
                    iL2 = s40Var.l();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i4 != 2) {
            throw cn1.b();
        }
        int i5 = s40Var.i();
        u0(i5);
        int iC2 = s40Var.c() + i5;
        do {
            i02Var.b(s40Var.h());
        } while (s40Var.c() < iC2);
    }

    public void G(km1 km1Var) throws en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 1) {
            do {
                km1Var.add(Long.valueOf(x40Var.p()));
                if (x40Var.c()) {
                    return;
                } else {
                    iA = x40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw en1.b();
        }
        int iB = x40Var.B();
        w0(iB);
        int iB2 = x40Var.b() + iB;
        do {
            km1Var.add(Long.valueOf(x40Var.p()));
        } while (x40Var.b() < iB2);
    }

    public void H(List list) throws dn1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof j02) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 1) {
            do {
                list.add(Long.valueOf(v40Var.J()));
                if (v40Var.c()) {
                    return;
                } else {
                    iA = v40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw dn1.b();
        }
        int iK = v40Var.K();
        v0(iK);
        int iB = v40Var.b() + iK;
        do {
            list.add(Long.valueOf(v40Var.J()));
        } while (v40Var.b() < iB);
    }

    public void I(jm1 jm1Var) throws cn1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof t21;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int i3 = s40Var.i();
                r0(i3);
                int iC = s40Var.c() + i3;
                do {
                    jm1Var.add(Float.valueOf(Float.intBitsToFloat(s40Var.g())));
                } while (s40Var.c() < iC);
                return;
            }
            if (i2 != 5) {
                throw cn1.b();
            }
            do {
                jm1Var.add(Float.valueOf(Float.intBitsToFloat(s40Var.g())));
                if (s40Var.d()) {
                    return;
                } else {
                    iL = s40Var.l();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        t21 t21Var = (t21) jm1Var;
        int i4 = i & 7;
        if (i4 == 2) {
            int i5 = s40Var.i();
            r0(i5);
            int iC2 = s40Var.c() + i5;
            do {
                t21Var.b(Float.intBitsToFloat(s40Var.g()));
            } while (s40Var.c() < iC2);
            return;
        }
        if (i4 != 5) {
            throw cn1.b();
        }
        do {
            t21Var.b(Float.intBitsToFloat(s40Var.g()));
            if (s40Var.d()) {
                return;
            } else {
                iL2 = s40Var.l();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public void J(km1 km1Var) throws en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 2) {
            int iB = x40Var.B();
            t0(iB);
            int iB2 = x40Var.b() + iB;
            do {
                km1Var.add(Float.valueOf(x40Var.q()));
            } while (x40Var.b() < iB2);
            return;
        }
        if (i != 5) {
            throw en1.b();
        }
        do {
            km1Var.add(Float.valueOf(x40Var.q()));
            if (x40Var.c()) {
                return;
            } else {
                iA = x40Var.A();
            }
        } while (iA == this.b);
        this.d = iA;
    }

    public void K(List list) throws dn1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof u21) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 2) {
            int iK = v40Var.K();
            s0(iK);
            int iB = v40Var.b() + iK;
            do {
                list.add(Float.valueOf(v40Var.q()));
            } while (v40Var.b() < iB);
            return;
        }
        if (i != 5) {
            throw dn1.b();
        }
        do {
            list.add(Float.valueOf(v40Var.q()));
            if (v40Var.c()) {
                return;
            } else {
                iA = v40Var.A();
            }
        } while (iA == this.b);
        this.d = iA;
    }

    public void L(jm1 jm1Var) throws dn1, cn1, en1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof ol1;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    jm1Var.add(Integer.valueOf(s40Var.i()));
                    if (s40Var.d()) {
                        return;
                    } else {
                        iL = s40Var.l();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw cn1.b();
            }
            int iC = s40Var.c() + s40Var.i();
            do {
                jm1Var.add(Integer.valueOf(s40Var.i()));
            } while (s40Var.c() < iC);
            o0(iC);
            return;
        }
        ol1 ol1Var = (ol1) jm1Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ol1Var.b(s40Var.i());
                if (s40Var.d()) {
                    return;
                } else {
                    iL2 = s40Var.l();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw cn1.b();
        }
        int iC2 = s40Var.c() + s40Var.i();
        do {
            ol1Var.b(s40Var.i());
        } while (s40Var.c() < iC2);
        o0(iC2);
    }

    public void M(km1 km1Var) throws dn1, cn1, en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                km1Var.add(Integer.valueOf(x40Var.r()));
                if (x40Var.c()) {
                    return;
                } else {
                    iA = x40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw en1.b();
        }
        int iB = x40Var.b() + x40Var.B();
        do {
            km1Var.add(Integer.valueOf(x40Var.r()));
        } while (x40Var.b() < iB);
        o0(iB);
    }

    public void N(List list) throws dn1, cn1, en1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof pl1) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 0) {
            do {
                list.add(Integer.valueOf(v40Var.K()));
                if (v40Var.c()) {
                    return;
                } else {
                    iA = v40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw dn1.b();
        }
        int iB = v40Var.b() + v40Var.K();
        do {
            list.add(Integer.valueOf(v40Var.K()));
        } while (v40Var.b() < iB);
        o0(iB);
    }

    public void O(jm1 jm1Var) throws dn1, cn1, en1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof i02;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    jm1Var.add(Long.valueOf(s40Var.j()));
                    if (s40Var.d()) {
                        return;
                    } else {
                        iL = s40Var.l();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw cn1.b();
            }
            int iC = s40Var.c() + s40Var.i();
            do {
                jm1Var.add(Long.valueOf(s40Var.j()));
            } while (s40Var.c() < iC);
            o0(iC);
            return;
        }
        i02 i02Var = (i02) jm1Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                i02Var.b(s40Var.j());
                if (s40Var.d()) {
                    return;
                } else {
                    iL2 = s40Var.l();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw cn1.b();
        }
        int iC2 = s40Var.c() + s40Var.i();
        do {
            i02Var.b(s40Var.j());
        } while (s40Var.c() < iC2);
        o0(iC2);
    }

    public void P(km1 km1Var) throws dn1, cn1, en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                km1Var.add(Long.valueOf(x40Var.s()));
                if (x40Var.c()) {
                    return;
                } else {
                    iA = x40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw en1.b();
        }
        int iB = x40Var.b() + x40Var.B();
        do {
            km1Var.add(Long.valueOf(x40Var.s()));
        } while (x40Var.b() < iB);
        o0(iB);
    }

    public void Q(List list) throws dn1, cn1, en1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof j02) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 0) {
            do {
                list.add(Long.valueOf(v40Var.L()));
                if (v40Var.c()) {
                    return;
                } else {
                    iA = v40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw dn1.b();
        }
        int iB = v40Var.b() + v40Var.K();
        do {
            list.add(Long.valueOf(v40Var.L()));
        } while (v40Var.b() < iB);
        o0(iB);
    }

    public void R(jm1 jm1Var) throws cn1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof ol1;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int i3 = s40Var.i();
                r0(i3);
                int iC = s40Var.c() + i3;
                do {
                    jm1Var.add(Integer.valueOf(s40Var.g()));
                } while (s40Var.c() < iC);
                return;
            }
            if (i2 != 5) {
                throw cn1.b();
            }
            do {
                jm1Var.add(Integer.valueOf(s40Var.g()));
                if (s40Var.d()) {
                    return;
                } else {
                    iL = s40Var.l();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        ol1 ol1Var = (ol1) jm1Var;
        int i4 = i & 7;
        if (i4 == 2) {
            int i5 = s40Var.i();
            r0(i5);
            int iC2 = s40Var.c() + i5;
            do {
                ol1Var.b(s40Var.g());
            } while (s40Var.c() < iC2);
            return;
        }
        if (i4 != 5) {
            throw cn1.b();
        }
        do {
            ol1Var.b(s40Var.g());
            if (s40Var.d()) {
                return;
            } else {
                iL2 = s40Var.l();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public void S(km1 km1Var) throws en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 2) {
            int iB = x40Var.B();
            t0(iB);
            int iB2 = x40Var.b() + iB;
            do {
                km1Var.add(Integer.valueOf(x40Var.u()));
            } while (x40Var.b() < iB2);
            return;
        }
        if (i != 5) {
            throw en1.b();
        }
        do {
            km1Var.add(Integer.valueOf(x40Var.u()));
            if (x40Var.c()) {
                return;
            } else {
                iA = x40Var.A();
            }
        } while (iA == this.b);
        this.d = iA;
    }

    public void T(List list) throws dn1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof pl1) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 2) {
            int iK = v40Var.K();
            s0(iK);
            int iB = v40Var.b() + iK;
            do {
                list.add(Integer.valueOf(v40Var.I()));
            } while (v40Var.b() < iB);
            return;
        }
        if (i != 5) {
            throw dn1.b();
        }
        do {
            list.add(Integer.valueOf(v40Var.I()));
            if (v40Var.c()) {
                return;
            } else {
                iA = v40Var.A();
            }
        } while (iA == this.b);
        this.d = iA;
    }

    public void U(jm1 jm1Var) throws cn1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof i02;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    jm1Var.add(Long.valueOf(s40Var.h()));
                    if (s40Var.d()) {
                        return;
                    } else {
                        iL = s40Var.l();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw cn1.b();
            }
            int i3 = s40Var.i();
            u0(i3);
            int iC = s40Var.c() + i3;
            do {
                jm1Var.add(Long.valueOf(s40Var.h()));
            } while (s40Var.c() < iC);
            return;
        }
        i02 i02Var = (i02) jm1Var;
        int i4 = i & 7;
        if (i4 == 1) {
            do {
                i02Var.b(s40Var.h());
                if (s40Var.d()) {
                    return;
                } else {
                    iL2 = s40Var.l();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i4 != 2) {
            throw cn1.b();
        }
        int i5 = s40Var.i();
        u0(i5);
        int iC2 = s40Var.c() + i5;
        do {
            i02Var.b(s40Var.h());
        } while (s40Var.c() < iC2);
    }

    public void V(km1 km1Var) throws en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 1) {
            do {
                km1Var.add(Long.valueOf(x40Var.v()));
                if (x40Var.c()) {
                    return;
                } else {
                    iA = x40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw en1.b();
        }
        int iB = x40Var.B();
        w0(iB);
        int iB2 = x40Var.b() + iB;
        do {
            km1Var.add(Long.valueOf(x40Var.v()));
        } while (x40Var.b() < iB2);
    }

    public void W(List list) throws dn1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof j02) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 1) {
            do {
                list.add(Long.valueOf(v40Var.J()));
                if (v40Var.c()) {
                    return;
                } else {
                    iA = v40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw dn1.b();
        }
        int iK = v40Var.K();
        v0(iK);
        int iB = v40Var.b() + iK;
        do {
            list.add(Long.valueOf(v40Var.J()));
        } while (v40Var.b() < iB);
    }

    public void X(jm1 jm1Var) throws dn1, cn1, en1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof ol1;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    jm1Var.add(Integer.valueOf(s40.a(s40Var.i())));
                    if (s40Var.d()) {
                        return;
                    } else {
                        iL = s40Var.l();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw cn1.b();
            }
            int iC = s40Var.c() + s40Var.i();
            do {
                jm1Var.add(Integer.valueOf(s40.a(s40Var.i())));
            } while (s40Var.c() < iC);
            o0(iC);
            return;
        }
        ol1 ol1Var = (ol1) jm1Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ol1Var.b(s40.a(s40Var.i()));
                if (s40Var.d()) {
                    return;
                } else {
                    iL2 = s40Var.l();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw cn1.b();
        }
        int iC2 = s40Var.c() + s40Var.i();
        do {
            ol1Var.b(s40.a(s40Var.i()));
        } while (s40Var.c() < iC2);
        o0(iC2);
    }

    public void Y(km1 km1Var) throws dn1, cn1, en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                km1Var.add(Integer.valueOf(x40Var.w()));
                if (x40Var.c()) {
                    return;
                } else {
                    iA = x40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw en1.b();
        }
        int iB = x40Var.b() + x40Var.B();
        do {
            km1Var.add(Integer.valueOf(x40Var.w()));
        } while (x40Var.b() < iB);
        o0(iB);
    }

    public void Z(List list) throws dn1, cn1, en1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof pl1) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 0) {
            do {
                list.add(Integer.valueOf(v40Var.w()));
                if (v40Var.c()) {
                    return;
                } else {
                    iA = v40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw dn1.b();
        }
        int iB = v40Var.b() + v40Var.K();
        do {
            list.add(Integer.valueOf(v40Var.w()));
        } while (v40Var.b() < iB);
        o0(iB);
    }

    public void a(int i, int i2) {
        if (i < 0) {
            xw.l("Layout positions must be non-negative");
            return;
        }
        if (i2 < 0) {
            xw.l("Pixel distance must be non-negative");
            return;
        }
        int i3 = this.d;
        int i4 = i3 * 2;
        int[] iArr = (int[]) this.e;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.e = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i4 >= iArr.length) {
            int[] iArr3 = new int[i3 * 4];
            this.e = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = (int[]) this.e;
        iArr4[i4] = i;
        iArr4[i4 + 1] = i2;
        this.d++;
    }

    public void a0(jm1 jm1Var) throws dn1, cn1, en1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof i02;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    jm1Var.add(Long.valueOf(s40.b(s40Var.j())));
                    if (s40Var.d()) {
                        return;
                    } else {
                        iL = s40Var.l();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw cn1.b();
            }
            int iC = s40Var.c() + s40Var.i();
            do {
                jm1Var.add(Long.valueOf(s40.b(s40Var.j())));
            } while (s40Var.c() < iC);
            o0(iC);
            return;
        }
        i02 i02Var = (i02) jm1Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                i02Var.b(s40.b(s40Var.j()));
                if (s40Var.d()) {
                    return;
                } else {
                    iL2 = s40Var.l();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw cn1.b();
        }
        int iC2 = s40Var.c() + s40Var.i();
        do {
            i02Var.b(s40.b(s40Var.j()));
        } while (s40Var.c() < iC2);
        o0(iC2);
    }

    public void b(RecyclerView recyclerView, boolean z) {
        this.d = 0;
        int[] iArr = (int[]) this.e;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        a aVar = recyclerView.n;
        if (recyclerView.m == null || aVar == null || !aVar.i) {
            return;
        }
        if (z) {
            if (!recyclerView.e.x()) {
                aVar.t(recyclerView.m.a(), this);
            }
        } else if (!recyclerView.Q()) {
            aVar.s(this.b, this.c, recyclerView.i0, this);
        }
        int i = this.d;
        if (i > aVar.j) {
            aVar.j = i;
            aVar.k = z;
            recyclerView.c.n();
        }
    }

    public void b0(km1 km1Var) throws dn1, cn1, en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                km1Var.add(Long.valueOf(x40Var.x()));
                if (x40Var.c()) {
                    return;
                } else {
                    iA = x40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw en1.b();
        }
        int iB = x40Var.b() + x40Var.B();
        do {
            km1Var.add(Long.valueOf(x40Var.x()));
        } while (x40Var.b() < iB);
        o0(iB);
    }

    public int c() {
        switch (this.a) {
            case 0:
                int i = this.d;
                if (i != 0) {
                    this.b = i;
                    this.d = 0;
                } else {
                    this.b = ((s40) this.e).l();
                }
                int i2 = this.b;
                if (i2 == 0 || i2 == this.c) {
                    return Integer.MAX_VALUE;
                }
                return i2 >>> 3;
            case 1:
                int i3 = this.d;
                if (i3 != 0) {
                    this.b = i3;
                    this.d = 0;
                } else {
                    this.b = ((v40) this.e).A();
                }
                int i4 = this.b;
                if (i4 == 0 || i4 == this.c) {
                    return Integer.MAX_VALUE;
                }
                return i4 >>> 3;
            default:
                int i5 = this.d;
                if (i5 != 0) {
                    this.b = i5;
                    this.d = 0;
                } else {
                    this.b = ((x40) this.e).A();
                }
                int i6 = this.b;
                if (i6 == 0 || i6 == this.c) {
                    return Integer.MAX_VALUE;
                }
                return i6 >>> 3;
        }
    }

    public void c0(List list) throws dn1, cn1, en1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof j02) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 0) {
            do {
                list.add(Long.valueOf(v40Var.x()));
                if (v40Var.c()) {
                    return;
                } else {
                    iA = v40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw dn1.b();
        }
        int iB = v40Var.b() + v40Var.K();
        do {
            list.add(Long.valueOf(v40Var.x()));
        } while (v40Var.b() < iB);
        o0(iB);
    }

    public int d(int i) {
        return ((bl2) this.e).q[this.c + i];
    }

    public String d0() throws bn1, an1, cn1 {
        p0(2);
        s40 s40Var = (s40) this.e;
        int i = s40Var.i();
        if (i > 0) {
            int i2 = s40Var.d;
            int i3 = s40Var.f;
            if (i <= i2 - i3) {
                String str = new String(s40Var.c, i3, i, lm1.a);
                s40Var.f += i;
                return str;
            }
        }
        if (i == 0) {
            return "";
        }
        if (i < 0) {
            throw cn1.c();
        }
        throw cn1.e();
    }

    public Object e(int i) {
        return ((bl2) this.e).s[this.d + i];
    }

    public void e0(jm1 jm1Var, boolean z) throws zm1 {
        int iL;
        s40 s40Var = (s40) this.e;
        if ((this.b & 7) != 2) {
            throw cn1.b();
        }
        do {
            jm1Var.add(z ? h0() : d0());
            if (s40Var.d()) {
                return;
            } else {
                iL = s40Var.l();
            }
        } while (iL == this.b);
        this.d = iL;
    }

    public void f(Object obj, ld3 ld3Var, jy0 jy0Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            ld3Var.g(obj, this, jy0Var);
            if (this.b == this.c) {
            } else {
                throw cn1.d();
            }
        } finally {
            this.c = i;
        }
    }

    public void f0(km1 km1Var, boolean z) throws bn1, an1, zm1 {
        String strY;
        int iA;
        x40 x40Var = (x40) this.e;
        if ((this.b & 7) != 2) {
            throw en1.b();
        }
        do {
            if (z) {
                p0(2);
                strY = x40Var.z();
            } else {
                p0(2);
                strY = x40Var.y();
            }
            km1Var.add(strY);
            if (x40Var.c()) {
                return;
            } else {
                iA = x40Var.A();
            }
        } while (iA == this.b);
        this.d = iA;
    }

    public void g(Object obj, md3 md3Var, ky0 ky0Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            md3Var.g(obj, this, ky0Var);
            if (this.b == this.c) {
            } else {
                throw new dn1("Failed to parse the message.");
            }
        } finally {
            this.c = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g0(java.util.List r9, boolean r10) throws defpackage.bn1, defpackage.an1, defpackage.zm1 {
        /*
            r8 = this;
            java.lang.Object r0 = r8.e
            v40 r0 = (defpackage.v40) r0
            int r1 = r8.b
            r1 = r1 & 7
            r2 = 2
            if (r1 != r2) goto Lb9
            boolean r1 = r9 instanceof defpackage.qu1
            if (r1 == 0) goto L2e
            if (r10 != 0) goto L2e
            r1 = r9
            qu1 r1 = (defpackage.qu1) r1
        L14:
            iy r9 = r8.p()
            r1.m(r9)
            boolean r9 = r0.c()
            if (r9 == 0) goto L23
            goto Lad
        L23:
            int r9 = r0.A()
            int r10 = r8.b
            if (r9 == r10) goto L14
            r8.d = r9
            return
        L2e:
            java.lang.String r1 = ""
            if (r10 == 0) goto L61
            r8.p0(r2)
            byte[] r3 = r0.d
            int r4 = r0.K()
            int r5 = r0.g
            int r6 = r0.e
            int r7 = r6 - r5
            if (r4 > r7) goto L4a
            if (r4 <= 0) goto L4a
            int r1 = r5 + r4
            r0.g = r1
            goto L5a
        L4a:
            if (r4 != 0) goto L4d
            goto La4
        L4d:
            r5 = 0
            if (r4 > r6) goto L56
            r0.O(r4)
            r0.g = r4
            goto L5a
        L56:
            byte[] r3 = r0.F(r4)
        L5a:
            sg0 r1 = defpackage.g74.a
            java.lang.String r1 = r1.r(r3, r5, r4)
            goto La4
        L61:
            r8.p0(r2)
            byte[] r3 = r0.d
            int r4 = r0.K()
            if (r4 <= 0) goto L80
            int r5 = r0.e
            int r6 = r0.g
            int r5 = r5 - r6
            if (r4 > r5) goto L80
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r5 = defpackage.mm1.a
            r1.<init>(r3, r6, r4, r5)
            int r3 = r0.g
            int r3 = r3 + r4
            r0.g = r3
            goto La4
        L80:
            if (r4 != 0) goto L83
            goto La4
        L83:
            int r1 = r0.e
            if (r4 > r1) goto L99
            r0.O(r4)
            java.lang.String r1 = new java.lang.String
            int r5 = r0.g
            java.nio.charset.Charset r6 = defpackage.mm1.a
            r1.<init>(r3, r5, r4, r6)
            int r3 = r0.g
            int r3 = r3 + r4
            r0.g = r3
            goto La4
        L99:
            java.lang.String r1 = new java.lang.String
            byte[] r3 = r0.F(r4)
            java.nio.charset.Charset r4 = defpackage.mm1.a
            r1.<init>(r3, r4)
        La4:
            r9.add(r1)
            boolean r1 = r0.c()
            if (r1 == 0) goto Lae
        Lad:
            return
        Lae:
            int r1 = r0.A()
            int r3 = r8.b
            if (r1 == r3) goto L2e
            r8.d = r1
            return
        Lb9:
            an1 r8 = defpackage.dn1.b()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y40.g0(java.util.List, boolean):void");
    }

    public void h(Object obj, nd3 nd3Var, ly0 ly0Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            nd3Var.e(obj, this, ly0Var);
            if (this.b == this.c) {
            } else {
                throw new en1("Failed to parse the message.");
            }
        } finally {
            this.c = i;
        }
    }

    public String h0() throws bn1, an1, cn1 {
        p0(2);
        s40 s40Var = (s40) this.e;
        int i = s40Var.i();
        if (i > 0) {
            int i2 = s40Var.d;
            int i3 = s40Var.f;
            if (i <= i2 - i3) {
                String strK = f74.a.k(s40Var.c, i3, i);
                s40Var.f += i;
                return strK;
            }
        }
        if (i == 0) {
            return "";
        }
        if (i <= 0) {
            throw cn1.c();
        }
        throw cn1.e();
    }

    public void i(Object obj, ld3 ld3Var, jy0 jy0Var) throws cn1 {
        s40 s40Var = (s40) this.e;
        int i = s40Var.i();
        if (s40Var.a + 0 >= 100) {
            throw new cn1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iE = s40Var.e(i);
        s40Var.a++;
        ld3Var.g(obj, this, jy0Var);
        if (s40Var.h != 0) {
            throw new cn1("Protocol message end-group tag did not match expected tag.");
        }
        s40Var.a--;
        s40Var.i = iE;
        s40Var.m();
    }

    public void i0(jm1 jm1Var) throws dn1, cn1, en1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof ol1;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    jm1Var.add(Integer.valueOf(s40Var.i()));
                    if (s40Var.d()) {
                        return;
                    } else {
                        iL = s40Var.l();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw cn1.b();
            }
            int iC = s40Var.c() + s40Var.i();
            do {
                jm1Var.add(Integer.valueOf(s40Var.i()));
            } while (s40Var.c() < iC);
            o0(iC);
            return;
        }
        ol1 ol1Var = (ol1) jm1Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ol1Var.b(s40Var.i());
                if (s40Var.d()) {
                    return;
                } else {
                    iL2 = s40Var.l();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw cn1.b();
        }
        int iC2 = s40Var.c() + s40Var.i();
        do {
            ol1Var.b(s40Var.i());
        } while (s40Var.c() < iC2);
        o0(iC2);
    }

    public void j(Object obj, md3 md3Var, ky0 ky0Var) throws dn1 {
        v40 v40Var = (v40) this.e;
        int iK = v40Var.K();
        if (v40Var.a >= 100) {
            throw new dn1("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int i = v40Var.i(iK);
        v40Var.a++;
        md3Var.g(obj, this, ky0Var);
        v40Var.a(0);
        v40Var.a--;
        v40Var.h(i);
    }

    public void j0(km1 km1Var) throws dn1, cn1, en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                km1Var.add(Integer.valueOf(x40Var.B()));
                if (x40Var.c()) {
                    return;
                } else {
                    iA = x40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw en1.b();
        }
        int iB = x40Var.b() + x40Var.B();
        do {
            km1Var.add(Integer.valueOf(x40Var.B()));
        } while (x40Var.b() < iB);
        o0(iB);
    }

    public void k(Object obj, nd3 nd3Var, ly0 ly0Var) throws en1 {
        x40 x40Var = (x40) this.e;
        int iB = x40Var.B();
        if (x40Var.a >= 100) {
            throw new en1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i = x40Var.i(iB);
        x40Var.a++;
        nd3Var.e(obj, this, ly0Var);
        x40Var.a(0);
        x40Var.a--;
        x40Var.h(i);
    }

    public void k0(List list) throws dn1, cn1, en1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof pl1) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 0) {
            do {
                list.add(Integer.valueOf(v40Var.K()));
                if (v40Var.c()) {
                    return;
                } else {
                    iA = v40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw dn1.b();
        }
        int iB = v40Var.b() + v40Var.K();
        do {
            list.add(Integer.valueOf(v40Var.K()));
        } while (v40Var.b() < iB);
        o0(iB);
    }

    public void l(jm1 jm1Var) throws dn1, cn1, en1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof vu;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    jm1Var.add(Boolean.valueOf(s40Var.f()));
                    if (s40Var.d()) {
                        return;
                    } else {
                        iL = s40Var.l();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw cn1.b();
            }
            int iC = s40Var.c() + s40Var.i();
            do {
                jm1Var.add(Boolean.valueOf(s40Var.f()));
            } while (s40Var.c() < iC);
            o0(iC);
            return;
        }
        vu vuVar = (vu) jm1Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                vuVar.b(s40Var.f());
                if (s40Var.d()) {
                    return;
                } else {
                    iL2 = s40Var.l();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw cn1.b();
        }
        int iC2 = s40Var.c() + s40Var.i();
        do {
            vuVar.b(s40Var.f());
        } while (s40Var.c() < iC2);
        o0(iC2);
    }

    public void l0(jm1 jm1Var) throws dn1, cn1, en1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof i02;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    jm1Var.add(Long.valueOf(s40Var.j()));
                    if (s40Var.d()) {
                        return;
                    } else {
                        iL = s40Var.l();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw cn1.b();
            }
            int iC = s40Var.c() + s40Var.i();
            do {
                jm1Var.add(Long.valueOf(s40Var.j()));
            } while (s40Var.c() < iC);
            o0(iC);
            return;
        }
        i02 i02Var = (i02) jm1Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                i02Var.b(s40Var.j());
                if (s40Var.d()) {
                    return;
                } else {
                    iL2 = s40Var.l();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw cn1.b();
        }
        int iC2 = s40Var.c() + s40Var.i();
        do {
            i02Var.b(s40Var.j());
        } while (s40Var.c() < iC2);
        o0(iC2);
    }

    public void m(km1 km1Var) throws dn1, cn1, en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                km1Var.add(Boolean.valueOf(x40Var.k()));
                if (x40Var.c()) {
                    return;
                } else {
                    iA = x40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw en1.b();
        }
        int iB = x40Var.b() + x40Var.B();
        do {
            km1Var.add(Boolean.valueOf(x40Var.k()));
        } while (x40Var.b() < iB);
        o0(iB);
    }

    public void m0(km1 km1Var) throws dn1, cn1, en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                km1Var.add(Long.valueOf(x40Var.C()));
                if (x40Var.c()) {
                    return;
                } else {
                    iA = x40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw en1.b();
        }
        int iB = x40Var.b() + x40Var.B();
        do {
            km1Var.add(Long.valueOf(x40Var.C()));
        } while (x40Var.b() < iB);
        o0(iB);
    }

    public void n(List list) throws dn1, cn1, en1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof wu) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 0) {
            do {
                list.add(Boolean.valueOf(v40Var.k()));
                if (v40Var.c()) {
                    return;
                } else {
                    iA = v40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw dn1.b();
        }
        int iB = v40Var.b() + v40Var.K();
        do {
            list.add(Boolean.valueOf(v40Var.k()));
        } while (v40Var.b() < iB);
        o0(iB);
    }

    public void n0(List list) throws dn1, cn1, en1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof j02) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 0) {
            do {
                list.add(Long.valueOf(v40Var.L()));
                if (v40Var.c()) {
                    return;
                } else {
                    iA = v40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw dn1.b();
        }
        int iB = v40Var.b() + v40Var.K();
        do {
            list.add(Long.valueOf(v40Var.L()));
        } while (v40Var.b() < iB);
        o0(iB);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.hy o() throws defpackage.bn1, defpackage.an1, defpackage.cn1 {
        /*
            r4 = this;
            r0 = 2
            r4.p0(r0)
            java.lang.Object r4 = r4.e
            s40 r4 = (defpackage.s40) r4
            byte[] r0 = r4.c
            int r1 = r4.i()
            if (r1 <= 0) goto L21
            int r2 = r4.d
            int r3 = r4.f
            int r2 = r2 - r3
            if (r1 > r2) goto L21
            hy r0 = defpackage.ky.d(r0, r3, r1)
            int r2 = r4.f
            int r2 = r2 + r1
            r4.f = r2
            return r0
        L21:
            if (r1 != 0) goto L26
            hy r4 = defpackage.ky.b
            return r4
        L26:
            if (r1 <= 0) goto L37
            int r2 = r4.d
            int r3 = r4.f
            int r2 = r2 - r3
            if (r1 > r2) goto L37
            int r1 = r1 + r3
            r4.f = r1
            byte[] r4 = java.util.Arrays.copyOfRange(r0, r3, r1)
            goto L3d
        L37:
            if (r1 > 0) goto L4a
            if (r1 != 0) goto L45
            byte[] r4 = defpackage.lm1.b
        L3d:
            hy r0 = defpackage.ky.b
            hy r0 = new hy
            r0.<init>(r4)
            return r0
        L45:
            cn1 r4 = defpackage.cn1.c()
            throw r4
        L4a:
            cn1 r4 = defpackage.cn1.e()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y40.o():hy");
    }

    public void o0(int i) throws dn1, cn1, en1 {
        switch (this.a) {
            case 0:
                if (((s40) this.e).c() != i) {
                    throw cn1.e();
                }
                return;
            case 1:
                if (((v40) this.e).b() != i) {
                    throw dn1.e();
                }
                return;
            default:
                if (((x40) this.e).b() != i) {
                    throw en1.e();
                }
                return;
        }
    }

    public iy p() throws bn1, an1, zm1 {
        p0(2);
        v40 v40Var = (v40) this.e;
        byte[] bArr = v40Var.d;
        int iK = v40Var.K();
        int i = v40Var.e;
        int i2 = v40Var.g;
        if (iK <= i - i2 && iK > 0) {
            iy iyVarD = iy.d(bArr, i2, iK);
            v40Var.g += iK;
            return iyVarD;
        }
        if (iK == 0) {
            return iy.c;
        }
        byte[] bArrG = v40Var.G(iK);
        if (bArrG != null) {
            return iy.d(bArrG, 0, bArrG.length);
        }
        int i3 = v40Var.g;
        int i4 = v40Var.e;
        int length = i4 - i3;
        v40Var.i += i4;
        v40Var.g = 0;
        v40Var.e = 0;
        ArrayList arrayListH = v40Var.H(iK - length);
        byte[] bArr2 = new byte[iK];
        System.arraycopy(bArr, i3, bArr2, 0, length);
        int size = arrayListH.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayListH.get(i5);
            i5++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        iy iyVar = iy.c;
        return new iy(bArr2);
    }

    public void p0(int i) throws bn1, an1, zm1 {
        switch (this.a) {
            case 0:
                if ((this.b & 7) != i) {
                    throw cn1.b();
                }
                return;
            case 1:
                if ((this.b & 7) != i) {
                    throw dn1.b();
                }
                return;
            default:
                if ((this.b & 7) != i) {
                    throw en1.b();
                }
                return;
        }
    }

    public jy q() throws bn1, an1, zm1 {
        p0(2);
        return ((x40) this.e).l();
    }

    public boolean q0() {
        int i;
        int i2;
        switch (this.a) {
            case 1:
                v40 v40Var = (v40) this.e;
                if (v40Var.c() || (i = this.b) == this.c) {
                    return false;
                }
                return v40Var.D(i);
            default:
                x40 x40Var = (x40) this.e;
                if (x40Var.c() || (i2 = this.b) == this.c) {
                    return false;
                }
                return x40Var.D(i2);
        }
    }

    public void r(jm1 jm1Var) throws zm1 {
        int iL;
        s40 s40Var = (s40) this.e;
        if ((this.b & 7) != 2) {
            throw cn1.b();
        }
        do {
            jm1Var.add(o());
            if (s40Var.d()) {
                return;
            } else {
                iL = s40Var.l();
            }
        } while (iL == this.b);
        this.d = iL;
    }

    public void s(km1 km1Var) throws bn1 {
        int iA;
        x40 x40Var = (x40) this.e;
        if ((this.b & 7) != 2) {
            throw en1.b();
        }
        do {
            km1Var.add(q());
            if (x40Var.c()) {
                return;
            } else {
                iA = x40Var.A();
            }
        } while (iA == this.b);
        this.d = iA;
    }

    public void t(List list) throws an1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if ((this.b & 7) != 2) {
            throw dn1.b();
        }
        do {
            list.add(p());
            if (v40Var.c()) {
                return;
            } else {
                iA = v40Var.A();
            }
        } while (iA == this.b);
        this.d = iA;
    }

    public void u(jm1 jm1Var) throws cn1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof hq0;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    jm1Var.add(Double.valueOf(Double.longBitsToDouble(s40Var.h())));
                    if (s40Var.d()) {
                        return;
                    } else {
                        iL = s40Var.l();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw cn1.b();
            }
            int i3 = s40Var.i();
            u0(i3);
            int iC = s40Var.c() + i3;
            do {
                jm1Var.add(Double.valueOf(Double.longBitsToDouble(s40Var.h())));
            } while (s40Var.c() < iC);
            return;
        }
        hq0 hq0Var = (hq0) jm1Var;
        int i4 = i & 7;
        if (i4 == 1) {
            do {
                hq0Var.b(Double.longBitsToDouble(s40Var.h()));
                if (s40Var.d()) {
                    return;
                } else {
                    iL2 = s40Var.l();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i4 != 2) {
            throw cn1.b();
        }
        int i5 = s40Var.i();
        u0(i5);
        int iC2 = s40Var.c() + i5;
        do {
            hq0Var.b(Double.longBitsToDouble(s40Var.h()));
        } while (s40Var.c() < iC2);
    }

    public void v(km1 km1Var) throws en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 1) {
            do {
                km1Var.add(Double.valueOf(x40Var.m()));
                if (x40Var.c()) {
                    return;
                } else {
                    iA = x40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw en1.b();
        }
        int iB = x40Var.B();
        w0(iB);
        int iB2 = x40Var.b() + iB;
        do {
            km1Var.add(Double.valueOf(x40Var.m()));
        } while (x40Var.b() < iB2);
    }

    public void w(List list) throws dn1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof iq0) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 1) {
            do {
                list.add(Double.valueOf(v40Var.m()));
                if (v40Var.c()) {
                    return;
                } else {
                    iA = v40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw dn1.b();
        }
        int iK = v40Var.K();
        v0(iK);
        int iB = v40Var.b() + iK;
        do {
            list.add(Double.valueOf(v40Var.m()));
        } while (v40Var.b() < iB);
    }

    public void x(jm1 jm1Var) throws dn1, cn1, en1 {
        int iL;
        int iL2;
        s40 s40Var = (s40) this.e;
        boolean z = jm1Var instanceof ol1;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    jm1Var.add(Integer.valueOf(s40Var.i()));
                    if (s40Var.d()) {
                        return;
                    } else {
                        iL = s40Var.l();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw cn1.b();
            }
            int iC = s40Var.c() + s40Var.i();
            do {
                jm1Var.add(Integer.valueOf(s40Var.i()));
            } while (s40Var.c() < iC);
            o0(iC);
            return;
        }
        ol1 ol1Var = (ol1) jm1Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ol1Var.b(s40Var.i());
                if (s40Var.d()) {
                    return;
                } else {
                    iL2 = s40Var.l();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw cn1.b();
        }
        int iC2 = s40Var.c() + s40Var.i();
        do {
            ol1Var.b(s40Var.i());
        } while (s40Var.c() < iC2);
        o0(iC2);
    }

    public void y(km1 km1Var) throws dn1, cn1, en1 {
        int iA;
        x40 x40Var = (x40) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                km1Var.add(Integer.valueOf(x40Var.n()));
                if (x40Var.c()) {
                    return;
                } else {
                    iA = x40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw en1.b();
        }
        int iB = x40Var.b() + x40Var.B();
        do {
            km1Var.add(Integer.valueOf(x40Var.n()));
        } while (x40Var.b() < iB);
        o0(iB);
    }

    public void z(List list) throws dn1, cn1, en1 {
        int iA;
        v40 v40Var = (v40) this.e;
        if (list instanceof pl1) {
            ki4.p();
            return;
        }
        int i = this.b & 7;
        if (i == 0) {
            do {
                list.add(Integer.valueOf(v40Var.K()));
                if (v40Var.c()) {
                    return;
                } else {
                    iA = v40Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        if (i != 2) {
            throw dn1.b();
        }
        int iB = v40Var.b() + v40Var.K();
        do {
            list.add(Integer.valueOf(v40Var.K()));
        } while (v40Var.b() < iB);
        o0(iB);
    }

    public /* synthetic */ y40() {
        this.a = 3;
    }

    public y40(x40 x40Var) {
        this.a = 2;
        this.d = 0;
        Charset charset = nm1.a;
        this.e = x40Var;
        x40Var.b = this;
    }

    public y40(v40 v40Var) {
        this.a = 1;
        this.d = 0;
        Charset charset = mm1.a;
        this.e = v40Var;
        v40Var.b = this;
    }

    public y40(bl2 bl2Var) {
        this.a = 4;
        this.e = bl2Var;
    }
}
