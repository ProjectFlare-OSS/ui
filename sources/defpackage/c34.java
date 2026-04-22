package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c34 {
    public static final c34 e = new c34(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final m51 c;
    public Object[] d;

    public c34(int i, int i2, Object[] objArr, m51 m51Var) {
        this.a = i;
        this.b = i2;
        this.c = m51Var;
        this.d = objArr;
    }

    public static c34 j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, m51 m51Var) {
        if (i3 > 30) {
            return new c34(0, 0, new Object[]{obj, obj2, obj3, obj4}, m51Var);
        }
        int iT = n52.t(i, i3);
        int iT2 = n52.t(i2, i3);
        if (iT != iT2) {
            return new c34((1 << iT) | (1 << iT2), 0, iT < iT2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, m51Var);
        }
        return new c34(0, 1 << iT, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, m51Var)}, m51Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, m51 m51Var) {
        Object obj3 = this.d[i];
        c34 c34VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, m51Var);
        int iT = t(i2);
        int i5 = iT + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        bm.b0(0, i, 6, objArr, objArr2);
        bm.X(i, i + 2, i5, objArr, objArr2);
        objArr2[iT - 1] = c34VarJ;
        bm.X(iT, i5, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += s(i).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        wl1 wl1VarN = ll0.N(ll0.Q(0, this.d.length), 2);
        int i = wl1VarN.a;
        int i2 = wl1VarN.b;
        int i3 = wl1VarN.c;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!um1.d(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i, int i2, Object obj) {
        int iT = 1 << n52.t(i, i2);
        if (h(iT)) {
            return um1.d(obj, this.d[f(iT)]);
        }
        if (!i(iT)) {
            return false;
        }
        c34 c34VarS = s(t(iT));
        return i2 == 30 ? c34VarS.c(obj) : c34VarS.d(i, i2 + 5, obj);
    }

    public final boolean e(c34 c34Var) {
        if (this == c34Var) {
            return true;
        }
        if (this.b == c34Var.b && this.a == c34Var.a) {
            int length = this.d.length;
            for (int i = 0; i < length; i++) {
                if (this.d[i] == c34Var.d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i) {
        return Integer.bitCount(this.a & (i - 1)) * 2;
    }

    public final Object g(int i, int i2, Object obj) {
        int iT = 1 << n52.t(i, i2);
        if (h(iT)) {
            int iF = f(iT);
            if (um1.d(obj, this.d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iT)) {
            return null;
        }
        c34 c34VarS = s(t(iT));
        if (i2 != 30) {
            return c34VarS.g(i, i2 + 5, obj);
        }
        wl1 wl1VarN = ll0.N(ll0.Q(0, c34VarS.d.length), 2);
        int i3 = wl1VarN.a;
        int i4 = wl1VarN.b;
        int i5 = wl1VarN.c;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!um1.d(obj, c34VarS.d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return c34VarS.x(i3);
    }

    public final boolean h(int i) {
        return (this.a & i) != 0;
    }

    public final boolean i(int i) {
        return (this.b & i) != 0;
    }

    public final c34 k(int i, yr2 yr2Var) {
        yr2Var.f(yr2Var.e - 1);
        yr2Var.c = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != yr2Var.a) {
            return new c34(0, 0, n52.h(i, objArr), yr2Var.a);
        }
        this.d = n52.h(i, objArr);
        return this;
    }

    public final c34 l(int i, Object obj, Object obj2, int i2, yr2 yr2Var) {
        yr2 yr2Var2;
        c34 c34VarL;
        int iT = 1 << n52.t(i, i2);
        boolean zH = h(iT);
        m51 m51Var = this.c;
        if (zH) {
            int iF = f(iT);
            if (!um1.d(obj, this.d[iF])) {
                yr2Var.f(yr2Var.e + 1);
                m51 m51Var2 = yr2Var.a;
                if (m51Var != m51Var2) {
                    return new c34(this.a ^ iT, this.b | iT, a(iF, iT, i, obj, obj2, i2, m51Var2), m51Var2);
                }
                this.d = a(iF, iT, i, obj, obj2, i2, m51Var2);
                this.a ^= iT;
                this.b |= iT;
                return this;
            }
            yr2Var.c = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (m51Var == yr2Var.a) {
                this.d[iF + 1] = obj2;
                return this;
            }
            yr2Var.d++;
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new c34(this.a, this.b, objArrCopyOf, yr2Var.a);
        }
        if (!i(iT)) {
            yr2Var.f(yr2Var.e + 1);
            m51 m51Var3 = yr2Var.a;
            int iF2 = f(iT);
            Object[] objArr2 = this.d;
            if (m51Var != m51Var3) {
                return new c34(this.a | iT, this.b, n52.g(objArr2, iF2, obj, obj2), m51Var3);
            }
            this.d = n52.g(objArr2, iF2, obj, obj2);
            this.a |= iT;
            return this;
        }
        int iT2 = t(iT);
        c34 c34VarS = s(iT2);
        if (i2 == 30) {
            wl1 wl1VarN = ll0.N(ll0.Q(0, c34VarS.d.length), 2);
            int i3 = wl1VarN.a;
            int i4 = wl1VarN.b;
            int i5 = wl1VarN.c;
            if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                yr2Var.f(yr2Var.e + 1);
                c34VarL = new c34(0, 0, n52.g(c34VarS.d, 0, obj, obj2), yr2Var.a);
                yr2Var2 = yr2Var;
            } else {
                while (!um1.d(obj, c34VarS.d[i3])) {
                    if (i3 == i4) {
                        yr2Var.f(yr2Var.e + 1);
                        c34VarL = new c34(0, 0, n52.g(c34VarS.d, 0, obj, obj2), yr2Var.a);
                        break;
                    }
                    i3 += i5;
                }
                yr2Var.c = c34VarS.x(i3);
                if (c34VarS.c == yr2Var.a) {
                    c34VarS.d[i3 + 1] = obj2;
                    c34VarL = c34VarS;
                } else {
                    yr2Var.d++;
                    Object[] objArr3 = c34VarS.d;
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                    objArrCopyOf2[i3 + 1] = obj2;
                    c34VarL = new c34(0, 0, objArrCopyOf2, yr2Var.a);
                }
                yr2Var2 = yr2Var;
            }
        } else {
            yr2Var2 = yr2Var;
            c34VarL = c34VarS.l(i, obj, obj2, i2 + 5, yr2Var2);
        }
        return c34VarS == c34VarL ? this : r(iT2, c34VarL, yr2Var2.a);
    }

    public final c34 m(c34 c34Var, int i, tn0 tn0Var, yr2 yr2Var) {
        Object[] objArr;
        c34 c34VarJ;
        if (this == c34Var) {
            tn0Var.a += b();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            m51 m51Var = yr2Var.a;
            int i3 = c34Var.b;
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + c34Var.d.length);
            int length = this.d.length;
            wl1 wl1VarN = ll0.N(ll0.Q(0, c34Var.d.length), 2);
            int i4 = wl1VarN.a;
            int i5 = wl1VarN.b;
            int i6 = wl1VarN.c;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (c(c34Var.d[i4])) {
                        tn0Var.a++;
                    } else {
                        Object[] objArr3 = c34Var.d;
                        objArrCopyOf[length] = objArr3[i4];
                        objArrCopyOf[length + 1] = objArr3[i4 + 1];
                        length += 2;
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
            if (length != this.d.length) {
                return length == c34Var.d.length ? c34Var : length == objArrCopyOf.length ? new c34(0, 0, objArrCopyOf, m51Var) : new c34(0, 0, Arrays.copyOf(objArrCopyOf, length), m51Var);
            }
        } else {
            int i7 = this.b | c34Var.b;
            int i8 = this.a;
            int i9 = c34Var.a;
            int i10 = (i8 ^ i9) & (~i7);
            int i11 = i8 & i9;
            int i12 = i10;
            while (i11 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i11);
                if (um1.d(this.d[f(iLowestOneBit)], c34Var.d[c34Var.f(iLowestOneBit)])) {
                    i12 |= iLowestOneBit;
                } else {
                    i7 |= iLowestOneBit;
                }
                i11 ^= iLowestOneBit;
            }
            if ((i7 & i12) != 0) {
                su2.b("Check failed.");
            }
            c34 c34Var2 = (um1.d(this.c, yr2Var.a) && this.a == i12 && this.b == i7) ? this : new c34(i12, i7, new Object[Integer.bitCount(i7) + (Integer.bitCount(i12) * 2)], null);
            int i13 = i7;
            int i14 = 0;
            while (i13 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i13);
                Object[] objArr4 = c34Var2.d;
                int length2 = (objArr4.length - 1) - i14;
                if (i(iLowestOneBit2)) {
                    c34VarJ = s(t(iLowestOneBit2));
                    if (c34Var.i(iLowestOneBit2)) {
                        c34VarJ = c34VarJ.m(c34Var.s(c34Var.t(iLowestOneBit2)), i + 5, tn0Var, yr2Var);
                        objArr = objArr4;
                    } else if (c34Var.h(iLowestOneBit2)) {
                        int iF = c34Var.f(iLowestOneBit2);
                        Object obj = c34Var.d[iF];
                        Object objX = c34Var.x(iF);
                        int i15 = yr2Var.e;
                        objArr = objArr4;
                        c34VarJ = c34VarJ.l(obj != null ? obj.hashCode() : i2, obj, objX, i + 5, yr2Var);
                        if (yr2Var.e == i15) {
                            tn0Var.a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (c34Var.i(iLowestOneBit2)) {
                        c34 c34VarS = c34Var.s(c34Var.t(iLowestOneBit2));
                        if (h(iLowestOneBit2)) {
                            int iF2 = f(iLowestOneBit2);
                            Object obj2 = this.d[iF2];
                            int i16 = i + 5;
                            if (c34VarS.d(obj2 != null ? obj2.hashCode() : 0, i16, obj2)) {
                                tn0Var.a++;
                                c34VarJ = c34VarS;
                            } else {
                                c34VarJ = c34VarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i16, yr2Var);
                            }
                        } else {
                            c34VarJ = c34VarS;
                        }
                    } else {
                        int iF3 = f(iLowestOneBit2);
                        Object obj3 = this.d[iF3];
                        Object objX2 = x(iF3);
                        int iF4 = c34Var.f(iLowestOneBit2);
                        Object obj4 = c34Var.d[iF4];
                        c34VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, c34Var.x(iF4), i + 5, yr2Var.a);
                    }
                }
                objArr[length2] = c34VarJ;
                i14++;
                i13 ^= iLowestOneBit2;
                i2 = 0;
            }
            int i17 = 0;
            while (i12 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i12);
                int i18 = i17 * 2;
                if (c34Var.h(iLowestOneBit3)) {
                    int iF5 = c34Var.f(iLowestOneBit3);
                    Object[] objArr5 = c34Var2.d;
                    objArr5[i18] = c34Var.d[iF5];
                    objArr5[i18 + 1] = c34Var.x(iF5);
                    if (h(iLowestOneBit3)) {
                        tn0Var.a++;
                    }
                } else {
                    int iF6 = f(iLowestOneBit3);
                    Object[] objArr6 = c34Var2.d;
                    objArr6[i18] = this.d[iF6];
                    objArr6[i18 + 1] = x(iF6);
                }
                i17++;
                i12 ^= iLowestOneBit3;
            }
            if (!e(c34Var2)) {
                return c34Var.e(c34Var2) ? c34Var : c34Var2;
            }
        }
        return this;
    }

    public final c34 n(int i, Object obj, int i2, yr2 yr2Var) {
        c34 c34VarN;
        int iT = 1 << n52.t(i, i2);
        if (h(iT)) {
            int iF = f(iT);
            if (um1.d(obj, this.d[iF])) {
                return p(iF, iT, yr2Var);
            }
        } else if (i(iT)) {
            int iT2 = t(iT);
            c34 c34VarS = s(iT2);
            if (i2 == 30) {
                wl1 wl1VarN = ll0.N(ll0.Q(0, c34VarS.d.length), 2);
                int i3 = wl1VarN.a;
                int i4 = wl1VarN.b;
                int i5 = wl1VarN.c;
                if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                    c34VarN = c34VarS;
                    break;
                }
                while (!um1.d(obj, c34VarS.d[i3])) {
                    if (i3 == i4) {
                        c34VarN = c34VarS;
                        break;
                    }
                    i3 += i5;
                }
                c34VarN = c34VarS.k(i3, yr2Var);
            } else {
                c34VarN = c34VarS.n(i, obj, i2 + 5, yr2Var);
            }
            return q(c34VarS, c34VarN, iT2, iT, yr2Var.a);
        }
        return this;
    }

    public final c34 o(int i, Object obj, Object obj2, int i2, yr2 yr2Var) {
        yr2 yr2Var2;
        c34 c34VarO;
        int iT = 1 << n52.t(i, i2);
        if (h(iT)) {
            int iF = f(iT);
            return (um1.d(obj, this.d[iF]) && um1.d(obj2, x(iF))) ? p(iF, iT, yr2Var) : this;
        }
        if (!i(iT)) {
            return this;
        }
        int iT2 = t(iT);
        c34 c34VarS = s(iT2);
        if (i2 == 30) {
            wl1 wl1VarN = ll0.N(ll0.Q(0, c34VarS.d.length), 2);
            int i3 = wl1VarN.a;
            int i4 = wl1VarN.b;
            int i5 = wl1VarN.c;
            if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                c34VarO = c34VarS;
                yr2Var2 = yr2Var;
            } else {
                while (true) {
                    if (!um1.d(obj, c34VarS.d[i3]) || !um1.d(obj2, c34VarS.x(i3))) {
                        if (i3 == i4) {
                            break;
                        }
                        i3 += i5;
                    } else {
                        c34VarO = c34VarS.k(i3, yr2Var);
                        break;
                    }
                }
                c34VarO = c34VarS;
                yr2Var2 = yr2Var;
            }
        } else {
            yr2Var2 = yr2Var;
            c34VarO = c34VarS.o(i, obj, obj2, i2 + 5, yr2Var2);
        }
        return q(c34VarS, c34VarO, iT2, iT, yr2Var2.a);
    }

    public final c34 p(int i, int i2, yr2 yr2Var) {
        yr2Var.f(yr2Var.e - 1);
        yr2Var.c = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != yr2Var.a) {
            return new c34(i2 ^ this.a, this.b, n52.h(i, objArr), yr2Var.a);
        }
        this.d = n52.h(i, objArr);
        this.a ^= i2;
        return this;
    }

    public final c34 q(c34 c34Var, c34 c34Var2, int i, int i2, m51 m51Var) {
        m51 m51Var2 = this.c;
        if (c34Var2 != null) {
            return (m51Var2 == m51Var || c34Var != c34Var2) ? r(i, c34Var2, m51Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (m51Var2 != m51Var) {
            return new c34(this.a, this.b ^ i2, n52.i(i, objArr), m51Var);
        }
        this.d = n52.i(i, objArr);
        this.b ^= i2;
        return this;
    }

    public final c34 r(int i, c34 c34Var, m51 m51Var) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && c34Var.d.length == 2 && c34Var.b == 0) {
            c34Var.a = this.b;
            return c34Var;
        }
        if (this.c == m51Var) {
            objArr[i] = c34Var;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = c34Var;
        return new c34(this.a, this.b, objArrCopyOf, m51Var);
    }

    public final c34 s(int i) {
        Object obj = this.d[i];
        obj.getClass();
        return (c34) obj;
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c8, code lost:
    
        if (r15 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d3, code lost:
    
        if (r15 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d6, code lost:
    
        r15.c = w(r3, r2, (defpackage.c34) r15.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e0, code lost:
    
        return r15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.y75 u(java.lang.Object r15, int r16, int r17, java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c34.u(java.lang.Object, int, int, java.lang.Object):y75");
    }

    public final c34 v(int i, int i2, Object obj) {
        c34 c34VarV;
        int iT = 1 << n52.t(i, i2);
        if (h(iT)) {
            int iF = f(iT);
            if (!um1.d(obj, this.d[iF])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length != 2) {
                return new c34(this.a ^ iT, this.b, n52.h(iF, objArr), null);
            }
        } else {
            if (!i(iT)) {
                return this;
            }
            int iT2 = t(iT);
            c34 c34VarS = s(iT2);
            if (i2 == 30) {
                wl1 wl1VarN = ll0.N(ll0.Q(0, c34VarS.d.length), 2);
                int i3 = wl1VarN.a;
                int i4 = wl1VarN.b;
                int i5 = wl1VarN.c;
                if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                    c34VarV = c34VarS;
                    break;
                }
                while (!um1.d(obj, c34VarS.d[i3])) {
                    if (i3 == i4) {
                        c34VarV = c34VarS;
                        break;
                    }
                    i3 += i5;
                }
                Object[] objArr2 = c34VarS.d;
                c34VarV = objArr2.length == 2 ? null : new c34(0, 0, n52.h(i3, objArr2), null);
            } else {
                c34VarV = c34VarS.v(i, i2 + 5, obj);
            }
            if (c34VarV != null) {
                return c34VarS != c34VarV ? w(iT2, iT, c34VarV) : this;
            }
            Object[] objArr3 = this.d;
            if (objArr3.length != 1) {
                return new c34(this.a, this.b ^ iT, n52.i(iT2, objArr3), null);
            }
        }
        return null;
    }

    public final c34 w(int i, int i2, c34 c34Var) {
        Object[] objArr = c34Var.d;
        if (objArr.length != 2 || c34Var.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = c34Var;
            return new c34(this.a, this.b, objArrCopyOf, null);
        }
        if (this.d.length == 1) {
            c34Var.a = this.b;
            return c34Var;
        }
        int iF = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        bm.X(i + 2, i + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        bm.X(iF + 2, iF, i, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new c34(this.a ^ i2, this.b ^ i2, objArrCopyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
