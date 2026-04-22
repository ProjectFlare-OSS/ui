package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oq1 extends jq1 {
    public static final nq1 t = new nq1();
    public static final Object u = new Object();
    public Object[] p;
    public int q;
    public String[] r;
    public int[] s;

    @Override // defpackage.jq1
    public final String E() {
        return q0(true);
    }

    @Override // defpackage.jq1
    public final boolean K() throws x22 {
        int iF0 = f0();
        return (iF0 == 4 || iF0 == 2 || iF0 == 10) ? false : true;
    }

    @Override // defpackage.jq1
    public final boolean V() {
        p0(8);
        boolean zB = ((iq1) u0()).b();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zB;
    }

    @Override // defpackage.jq1
    public final double W() throws x22 {
        int iF0 = f0();
        if (iF0 != 7 && iF0 != 6) {
            zz0.l("Expected ", nm4.t(7), " but was ", nm4.t(iF0), r0());
            return 0.0d;
        }
        double dC = ((iq1) t0()).c();
        if (this.o != 1 && (Double.isNaN(dC) || Double.isInfinite(dC))) {
            throw new x22("JSON forbids NaN and infinities: " + dC);
        }
        u0();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return dC;
    }

    @Override // defpackage.jq1
    public final int X() throws x22 {
        int iF0 = f0();
        if (iF0 != 7 && iF0 != 6) {
            zz0.l("Expected ", nm4.t(7), " but was ", nm4.t(iF0), r0());
            return 0;
        }
        int iE = ((iq1) t0()).e();
        u0();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iE;
    }

    @Override // defpackage.jq1
    public final long Y() throws x22 {
        int iF0 = f0();
        if (iF0 != 7 && iF0 != 6) {
            zz0.l("Expected ", nm4.t(7), " but was ", nm4.t(iF0), r0());
            return 0L;
        }
        long jQ = ((iq1) t0()).q();
        u0();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return jQ;
    }

    @Override // defpackage.jq1
    public final String Z() {
        return s0(false);
    }

    @Override // defpackage.jq1
    public final void b() {
        p0(1);
        v0(((pp1) t0()).a.iterator());
        this.s[this.q - 1] = 0;
    }

    @Override // defpackage.jq1
    public final void b0() {
        p0(9);
        u0();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // defpackage.jq1
    public final void c() {
        p0(3);
        v0(((hx1) ((fq1) t0()).a.entrySet()).iterator());
    }

    @Override // defpackage.jq1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.p = new Object[]{u};
        this.q = 1;
    }

    @Override // defpackage.jq1
    public final String d0() throws x22 {
        int iF0 = f0();
        if (iF0 != 6 && iF0 != 7) {
            zz0.l("Expected ", nm4.t(6), " but was ", nm4.t(iF0), r0());
            return null;
        }
        String strS = ((iq1) u0()).s();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return strS;
    }

    @Override // defpackage.jq1
    public final int f0() throws x22 {
        if (this.q == 0) {
            return 10;
        }
        Object objT0 = t0();
        if (objT0 instanceof Iterator) {
            boolean z = this.p[this.q - 2] instanceof fq1;
            Iterator it = (Iterator) objT0;
            if (!it.hasNext()) {
                return z ? 4 : 2;
            }
            if (z) {
                return 5;
            }
            v0(it.next());
            return f0();
        }
        if (objT0 instanceof fq1) {
            return 3;
        }
        if (objT0 instanceof pp1) {
            return 1;
        }
        if (objT0 instanceof iq1) {
            Serializable serializable = ((iq1) objT0).a;
            if (serializable instanceof String) {
                return 6;
            }
            if (serializable instanceof Boolean) {
                return 8;
            }
            if (serializable instanceof Number) {
                return 7;
            }
            throw new AssertionError();
        }
        if (objT0 instanceof eq1) {
            return 9;
        }
        if (objT0 == u) {
            xw.p("JsonReader is closed");
            return 0;
        }
        throw new x22("Custom JsonElement subclass " + objT0.getClass().getName() + " is not supported");
    }

    @Override // defpackage.jq1
    public final void h() {
        p0(2);
        u0();
        u0();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // defpackage.jq1
    public final void m0() {
        int iQ = nm4.q(f0());
        if (iQ == 1) {
            h();
            return;
        }
        if (iQ != 9) {
            if (iQ == 3) {
                n();
                return;
            }
            if (iQ == 4) {
                s0(true);
                return;
            }
            u0();
            int i = this.q;
            if (i > 0) {
                int[] iArr = this.s;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
        }
    }

    @Override // defpackage.jq1
    public final void n() {
        p0(4);
        this.r[this.q - 1] = null;
        u0();
        u0();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    public final void p0(int i) {
        if (f0() == i) {
            return;
        }
        zz0.l("Expected ", nm4.t(i), " but was ", nm4.t(f0()), r0());
    }

    @Override // defpackage.jq1
    public final String q() {
        return q0(false);
    }

    public final String q0(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.q;
            if (i >= i2) {
                return sb.toString();
            }
            Object[] objArr = this.p;
            Object obj = objArr[i];
            if (obj instanceof pp1) {
                i++;
                if (i < i2 && (objArr[i] instanceof Iterator)) {
                    int i3 = this.s[i];
                    if (z && i3 > 0 && (i == i2 - 1 || i == i2 - 2)) {
                        i3--;
                    }
                    sb.append('[');
                    sb.append(i3);
                    sb.append(']');
                }
            } else if ((obj instanceof fq1) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                sb.append('.');
                String str = this.r[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    public final String r0() {
        return " at path ".concat(q0(false));
    }

    public final String s0(boolean z) {
        p0(5);
        Map.Entry entry = (Map.Entry) ((Iterator) t0()).next();
        String str = (String) entry.getKey();
        this.r[this.q - 1] = z ? "<skipped>" : str;
        v0(entry.getValue());
        return str;
    }

    public final Object t0() {
        return this.p[this.q - 1];
    }

    @Override // defpackage.jq1
    public final String toString() {
        return oq1.class.getSimpleName().concat(r0());
    }

    public final Object u0() {
        Object[] objArr = this.p;
        int i = this.q - 1;
        this.q = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public final void v0(Object obj) {
        int i = this.q;
        Object[] objArr = this.p;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.p = Arrays.copyOf(objArr, i2);
            this.s = Arrays.copyOf(this.s, i2);
            this.r = (String[]) Arrays.copyOf(this.r, i2);
        }
        Object[] objArr2 = this.p;
        int i3 = this.q;
        this.q = i3 + 1;
        objArr2[i3] = obj;
    }
}
