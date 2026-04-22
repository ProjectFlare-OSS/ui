package defpackage;

import ads_mobile_sdk.ib;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rq1 extends kq1 {
    public static final ly l;
    public static final ly m;
    public static final ly n;
    public final m13 f;
    public final ex g;
    public int h;
    public long i;
    public int j;
    public String k;

    static {
        ly lyVar = ly.d;
        l = xm5.n("'\\");
        m = xm5.n("\"\\");
        n = xm5.n("{}[]:, \n\t\r\f/\\;#=");
        xm5.n("\n\r");
        xm5.n("*/");
    }

    public rq1(m13 m13Var) {
        this.b = new int[32];
        this.c = new String[32];
        this.d = new int[32];
        this.h = 0;
        this.f = m13Var;
        this.g = m13Var.b;
        M(6);
    }

    @Override // defpackage.kq1
    public final String E() {
        String strK;
        int iZ = this.h;
        if (iZ == 0) {
            iZ = Z();
        }
        if (iZ == 10) {
            strK = f0();
        } else if (iZ == 9) {
            strK = e0(m);
        } else if (iZ == 8) {
            strK = e0(l);
        } else if (iZ == 11) {
            strK = this.k;
            this.k = null;
        } else if (iZ == 16) {
            strK = Long.toString(this.i);
        } else {
            if (iZ != 17) {
                zz0.o(nm4.s(K()), h(), "Expected a string but was ");
                return null;
            }
            long j = this.j;
            ex exVar = this.g;
            exVar.getClass();
            strK = exVar.K(j, e20.a);
        }
        this.h = 0;
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return strK;
    }

    @Override // defpackage.kq1
    public final int K() throws EOFException, a50 {
        int iZ = this.h;
        if (iZ == 0) {
            iZ = Z();
        }
        switch (iZ) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
            case 15:
                return 5;
            case 16:
            case 17:
                return 7;
            case 18:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    @Override // defpackage.kq1
    public final int U(xg0 xg0Var) {
        int iZ = this.h;
        if (iZ == 0) {
            iZ = Z();
        }
        if (iZ < 12 || iZ > 15) {
            return -1;
        }
        if (iZ == 15) {
            return a0(this.k, xg0Var);
        }
        int iL = this.f.L((gl2) xg0Var.c);
        if (iL != -1) {
            this.h = 0;
            this.c[this.a - 1] = ((String[]) xg0Var.b)[iL];
            return iL;
        }
        String str = this.c[this.a - 1];
        String strC0 = c0();
        int iA0 = a0(strC0, xg0Var);
        if (iA0 == -1) {
            this.h = 15;
            this.k = strC0;
            this.c[this.a - 1] = str;
        }
        return iA0;
    }

    @Override // defpackage.kq1
    public final void V() {
        int iZ = this.h;
        if (iZ == 0) {
            iZ = Z();
        }
        if (iZ == 14) {
            long jD = this.f.d(n);
            ex exVar = this.g;
            if (jD == -1) {
                jD = exVar.b;
            }
            exVar.skip(jD);
        } else if (iZ == 13) {
            h0(m);
        } else if (iZ == 12) {
            h0(l);
        } else if (iZ != 15) {
            zz0.o(nm4.s(K()), h(), "Expected a name but was ");
            return;
        }
        this.h = 0;
        this.c[this.a - 1] = "null";
    }

    @Override // defpackage.kq1
    public final void W() {
        int i = 0;
        do {
            int iZ = this.h;
            if (iZ == 0) {
                iZ = Z();
            }
            if (iZ == 3) {
                M(1);
            } else if (iZ == 1) {
                M(3);
            } else {
                if (iZ == 4) {
                    i--;
                    if (i < 0) {
                        zz0.o(nm4.s(K()), h(), "Expected a value but was ");
                        return;
                    }
                    this.a--;
                } else if (iZ == 2) {
                    i--;
                    if (i < 0) {
                        zz0.o(nm4.s(K()), h(), "Expected a value but was ");
                        return;
                    }
                    this.a--;
                } else {
                    ex exVar = this.g;
                    if (iZ == 14 || iZ == 10) {
                        long jD = this.f.d(n);
                        if (jD == -1) {
                            jD = exVar.b;
                        }
                        exVar.skip(jD);
                    } else if (iZ == 9 || iZ == 13) {
                        h0(m);
                    } else if (iZ == 8 || iZ == 12) {
                        h0(l);
                    } else if (iZ == 17) {
                        exVar.skip(this.j);
                    } else if (iZ == 18) {
                        zz0.o(nm4.s(K()), h(), "Expected a value but was ");
                        return;
                    }
                }
                this.h = 0;
            }
            i++;
            this.h = 0;
        } while (i != 0);
        int[] iArr = this.d;
        int i2 = this.a - 1;
        iArr[i2] = iArr[i2] + 1;
        this.c[i2] = "null";
    }

    public final void Y() throws a50 {
        X("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x01a2, code lost:
    
        if (b0(r10) != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01a4, code lost:
    
        if (r1 != 2) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01a6, code lost:
    
        if (r4 == 0) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01ac, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01ae, code lost:
    
        if (r13 == 0) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x01b2, code lost:
    
        if (r8 != r18) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01b4, code lost:
    
        if (r13 != 0) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01b6, code lost:
    
        if (r13 == 0) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01b9, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01ba, code lost:
    
        r23.i = r8;
        r7.skip(r2);
        r9 = 16;
        r23.h = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01c5, code lost:
    
        if (r1 == 2) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x01c8, code lost:
    
        if (r1 == 4) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01cb, code lost:
    
        if (r1 != 7) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01cd, code lost:
    
        r23.j = r2;
        r9 = 17;
        r23.h = 17;
     */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int Z() throws java.io.EOFException, defpackage.a50 {
        /*
            Method dump skipped, instruction units count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq1.Z():int");
    }

    public final int a0(String str, xg0 xg0Var) {
        int length = ((String[]) xg0Var.b).length;
        for (int i = 0; i < length; i++) {
            if (str.equals(((String[]) xg0Var.b)[i])) {
                this.h = 0;
                this.c[this.a - 1] = str;
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.kq1
    public final void b() {
        int iZ = this.h;
        if (iZ == 0) {
            iZ = Z();
        }
        if (iZ != 3) {
            zz0.o(nm4.s(K()), h(), "Expected BEGIN_ARRAY but was ");
            return;
        }
        M(1);
        this.d[this.a - 1] = 0;
        this.h = 0;
    }

    public final boolean b0(int i) throws a50 {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case ib.M0 /* 91 */:
                        case ib.O0 /* 93 */:
                            return false;
                        case ib.N0 /* 92 */:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        Y();
        throw null;
    }

    @Override // defpackage.kq1
    public final void c() {
        int iZ = this.h;
        if (iZ == 0) {
            iZ = Z();
        }
        if (iZ != 1) {
            zz0.o(nm4.s(K()), h(), "Expected BEGIN_OBJECT but was ");
        } else {
            M(3);
            this.h = 0;
        }
    }

    public final String c0() throws EOFException, a50 {
        String strE0;
        int iZ = this.h;
        if (iZ == 0) {
            iZ = Z();
        }
        if (iZ == 14) {
            strE0 = f0();
        } else if (iZ == 13) {
            strE0 = e0(m);
        } else if (iZ == 12) {
            strE0 = e0(l);
        } else {
            if (iZ != 15) {
                zz0.o(nm4.s(K()), h(), "Expected a name but was ");
                return null;
            }
            strE0 = this.k;
        }
        this.h = 0;
        this.c[this.a - 1] = strE0;
        return strE0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws EOFException {
        this.h = 0;
        this.b[0] = 8;
        this.a = 1;
        this.g.c();
        this.f.close();
    }

    @Override // defpackage.kq1
    public final void d() {
        int iZ = this.h;
        if (iZ == 0) {
            iZ = Z();
        }
        if (iZ != 4) {
            zz0.o(nm4.s(K()), h(), "Expected END_ARRAY but was ");
            return;
        }
        int i = this.a;
        this.a = i - 1;
        int[] iArr = this.d;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.h = 0;
    }

    public final int d0(boolean z) throws EOFException, a50 {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            m13 m13Var = this.f;
            if (!m13Var.D(i2)) {
                if (z) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j = i;
            ex exVar = this.g;
            byte bQ = exVar.q(j);
            if (bQ != 10 && bQ != 32 && bQ != 13 && bQ != 9) {
                exVar.skip(j);
                if (bQ == 47) {
                    if (m13Var.D(2L)) {
                        Y();
                        throw null;
                    }
                } else if (bQ == 35) {
                    Y();
                    throw null;
                }
                return bQ;
            }
            i = i2;
        }
    }

    @Override // defpackage.kq1
    public final void e() {
        int iZ = this.h;
        if (iZ == 0) {
            iZ = Z();
        }
        if (iZ != 2) {
            zz0.o(nm4.s(K()), h(), "Expected END_OBJECT but was ");
            return;
        }
        int i = this.a;
        int i2 = i - 1;
        this.a = i2;
        this.c[i2] = null;
        int[] iArr = this.d;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.h = 0;
    }

    public final String e0(ly lyVar) throws EOFException, a50 {
        StringBuilder sb = null;
        while (true) {
            long jD = this.f.d(lyVar);
            if (jD == -1) {
                X("Unterminated string");
                throw null;
            }
            ex exVar = this.g;
            if (exVar.q(jD) != 92) {
                if (sb == null) {
                    String strK = exVar.K(jD, e20.a);
                    exVar.readByte();
                    return strK;
                }
                sb.append(exVar.K(jD, e20.a));
                exVar.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(exVar.K(jD, e20.a));
            exVar.readByte();
            sb.append(g0());
        }
    }

    public final String f0() {
        long jD = this.f.d(n);
        ex exVar = this.g;
        if (jD == -1) {
            return exVar.M();
        }
        exVar.getClass();
        return exVar.K(jD, e20.a);
    }

    public final char g0() throws a50, EOFException {
        int i;
        m13 m13Var = this.f;
        if (!m13Var.D(1L)) {
            X("Unterminated escape sequence");
            throw null;
        }
        ex exVar = this.g;
        byte b = exVar.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            X("Invalid escape sequence: \\" + ((char) b));
            throw null;
        }
        if (!m13Var.D(4L)) {
            throw new EOFException("Unterminated escape sequence at path ".concat(h()));
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte bQ = exVar.q(i2);
            char c2 = (char) (c << 4);
            if (bQ >= 48 && bQ <= 57) {
                i = bQ - 48;
            } else if (bQ >= 97 && bQ <= 102) {
                i = bQ - 87;
            } else {
                if (bQ < 65 || bQ > 70) {
                    X("\\u".concat(exVar.K(4L, e20.a)));
                    throw null;
                }
                i = bQ - 55;
            }
            c = (char) (i + c2);
        }
        exVar.skip(4L);
        return c;
    }

    public final void h0(ly lyVar) throws EOFException, a50 {
        while (true) {
            long jD = this.f.d(lyVar);
            if (jD == -1) {
                X("Unterminated string");
                throw null;
            }
            ex exVar = this.g;
            if (exVar.q(jD) != 92) {
                exVar.skip(jD + 1);
                return;
            } else {
                exVar.skip(jD + 1);
                g0();
            }
        }
    }

    @Override // defpackage.kq1
    public final boolean n() throws EOFException, a50 {
        int iZ = this.h;
        if (iZ == 0) {
            iZ = Z();
        }
        return (iZ == 2 || iZ == 4 || iZ == 18) ? false : true;
    }

    @Override // defpackage.kq1
    public final boolean p() throws EOFException, a50 {
        int iZ = this.h;
        if (iZ == 0) {
            iZ = Z();
        }
        if (iZ == 5) {
            this.h = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iZ != 6) {
            zz0.o(nm4.s(K()), h(), "Expected a boolean but was ");
            return false;
        }
        this.h = 0;
        int[] iArr2 = this.d;
        int i2 = this.a - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    @Override // defpackage.kq1
    public final double q() {
        int iZ = this.h;
        if (iZ == 0) {
            iZ = Z();
        }
        if (iZ == 16) {
            this.h = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iZ == 17) {
            long j = this.j;
            ex exVar = this.g;
            exVar.getClass();
            this.k = exVar.K(j, e20.a);
        } else if (iZ == 9) {
            this.k = e0(m);
        } else if (iZ == 8) {
            this.k = e0(l);
        } else if (iZ == 10) {
            this.k = f0();
        } else if (iZ != 11) {
            zz0.o(nm4.s(K()), h(), "Expected a double but was ");
            return 0.0d;
        }
        this.h = 11;
        try {
            double d = Double.parseDouble(this.k);
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                throw new a50("JSON forbids NaN and infinities: " + d + " at path " + h());
            }
            this.k = null;
            this.h = 0;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return d;
        } catch (NumberFormatException unused) {
            zz0.o(this.k, h(), "Expected a double but was ");
            return 0.0d;
        }
    }

    public final String toString() {
        return "JsonReader(" + this.f + ")";
    }

    @Override // defpackage.kq1
    public final int u() {
        int iZ = this.h;
        if (iZ == 0) {
            iZ = Z();
        }
        if (iZ == 16) {
            long j = this.i;
            int i = (int) j;
            if (j == i) {
                this.h = 0;
                int[] iArr = this.d;
                int i2 = this.a - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new x70("Expected an int but was " + this.i + " at path " + h());
        }
        if (iZ == 17) {
            long j2 = this.j;
            ex exVar = this.g;
            exVar.getClass();
            this.k = exVar.K(j2, e20.a);
        } else if (iZ == 9 || iZ == 8) {
            String strE0 = iZ == 9 ? e0(m) : e0(l);
            this.k = strE0;
            try {
                int i3 = Integer.parseInt(strE0);
                this.h = 0;
                int[] iArr2 = this.d;
                int i4 = this.a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iZ != 11) {
            zz0.o(nm4.s(K()), h(), "Expected an int but was ");
            return 0;
        }
        this.h = 11;
        try {
            double d = Double.parseDouble(this.k);
            int i5 = (int) d;
            if (i5 != d) {
                zz0.o(this.k, h(), "Expected an int but was ");
                return 0;
            }
            this.k = null;
            this.h = 0;
            int[] iArr3 = this.d;
            int i6 = this.a - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        } catch (NumberFormatException unused2) {
            zz0.o(this.k, h(), "Expected an int but was ");
            return 0;
        }
    }
}
