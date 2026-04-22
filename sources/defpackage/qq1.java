package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qq1 extends uq1 {
    public static final pq1 r = new pq1();
    public static final iq1 s = new iq1("closed");
    public final ArrayList o;
    public String p;
    public xp1 q;

    public qq1() {
        super(r);
        this.o = new ArrayList();
        this.q = eq1.a;
    }

    @Override // defpackage.uq1
    public final void V(double d) {
        if (this.h == 1 || (!Double.isNaN(d) && !Double.isInfinite(d))) {
            d0(new iq1(Double.valueOf(d)));
        } else {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d);
        }
    }

    @Override // defpackage.uq1
    public final void W(long j) {
        d0(new iq1(Long.valueOf(j)));
    }

    @Override // defpackage.uq1
    public final void X(Boolean bool) {
        if (bool == null) {
            d0(eq1.a);
        } else {
            d0(new iq1(bool));
        }
    }

    @Override // defpackage.uq1
    public final void Y(Number number) {
        if (number == null) {
            d0(eq1.a);
            return;
        }
        if (this.h != 1) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                zz0.p(number, "JSON forbids NaN and infinities: ");
                return;
            }
        }
        d0(new iq1(number));
    }

    @Override // defpackage.uq1
    public final void Z(String str) {
        if (str == null) {
            d0(eq1.a);
        } else {
            d0(new iq1(str));
        }
    }

    @Override // defpackage.uq1
    public final void a0(boolean z) {
        d0(new iq1(Boolean.valueOf(z)));
    }

    @Override // defpackage.uq1
    public final void c() {
        pp1 pp1Var = new pp1();
        d0(pp1Var);
        this.o.add(pp1Var);
    }

    public final xp1 c0() {
        return (xp1) this.o.get(r1.size() - 1);
    }

    @Override // defpackage.uq1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.o;
        if (arrayList.isEmpty()) {
            arrayList.add(s);
        } else {
            zz0.j("Incomplete document");
        }
    }

    @Override // defpackage.uq1
    public final void d() {
        fq1 fq1Var = new fq1();
        d0(fq1Var);
        this.o.add(fq1Var);
    }

    public final void d0(xp1 xp1Var) {
        if (this.p != null) {
            if (!(xp1Var instanceof eq1) || this.k) {
                ((fq1) c0()).t(this.p, xp1Var);
            }
            this.p = null;
            return;
        }
        if (this.o.isEmpty()) {
            this.q = xp1Var;
            return;
        }
        xp1 xp1VarC0 = c0();
        if (xp1VarC0 instanceof pp1) {
            ((pp1) xp1VarC0).t(xp1Var);
        } else {
            ki4.i();
        }
    }

    @Override // defpackage.uq1, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.uq1
    public final void h() {
        ArrayList arrayList = this.o;
        if (arrayList.isEmpty() || this.p != null) {
            ki4.i();
        } else if (c0() instanceof pp1) {
            arrayList.remove(arrayList.size() - 1);
        } else {
            ki4.i();
        }
    }

    @Override // defpackage.uq1
    public final void n() {
        ArrayList arrayList = this.o;
        if (arrayList.isEmpty() || this.p != null) {
            ki4.i();
        } else if (c0() instanceof fq1) {
            arrayList.remove(arrayList.size() - 1);
        } else {
            ki4.i();
        }
    }

    @Override // defpackage.uq1
    public final void p(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.o.isEmpty() || this.p != null) {
            xw.p("Did not expect a name");
        } else if (c0() instanceof fq1) {
            this.p = str;
        } else {
            xw.p("Please begin an object before writing a name.");
        }
    }

    @Override // defpackage.uq1
    public final uq1 u() {
        d0(eq1.a);
        return this;
    }
}
