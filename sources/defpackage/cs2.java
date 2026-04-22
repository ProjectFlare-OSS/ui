package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class cs2 extends bs2 {
    public final yr2 d;
    public Object e;
    public boolean f;
    public int g;

    public cs2(yr2 yr2Var, d34[] d34VarArr) {
        super(yr2Var.b, d34VarArr);
        this.d = yr2Var;
        this.g = yr2Var.d;
    }

    public final void d(int i, c34 c34Var, Object obj, int i2) {
        int i3 = i2 * 5;
        d34[] d34VarArr = this.a;
        if (i3 <= 30) {
            int iT = 1 << n52.t(i, i3);
            if (c34Var.h(iT)) {
                d34VarArr[i2].a(c34Var.d, Integer.bitCount(c34Var.a) * 2, c34Var.f(iT));
                this.b = i2;
                return;
            } else {
                int iT2 = c34Var.t(iT);
                c34 c34VarS = c34Var.s(iT2);
                d34VarArr[i2].a(c34Var.d, Integer.bitCount(c34Var.a) * 2, iT2);
                d(i, c34VarS, obj, i2 + 1);
                return;
            }
        }
        d34 d34Var = d34VarArr[i2];
        Object[] objArr = c34Var.d;
        d34Var.a(objArr, objArr.length, 0);
        while (true) {
            d34 d34Var2 = d34VarArr[i2];
            if (um1.d(d34Var2.a[d34Var2.c], obj)) {
                this.b = i2;
                return;
            } else {
                d34VarArr[i2].c += 2;
            }
        }
    }

    @Override // defpackage.bs2, java.util.Iterator
    public final Object next() {
        if (this.d.d != this.g) {
            y2.c();
            return null;
        }
        if (!this.c) {
            tk3.h();
            return null;
        }
        d34 d34Var = this.a[this.b];
        this.e = d34Var.a[d34Var.c];
        this.f = true;
        return super.next();
    }

    @Override // defpackage.bs2, java.util.Iterator
    public final void remove() {
        if (!this.f) {
            ki4.i();
            return;
        }
        boolean z = this.c;
        yr2 yr2Var = this.d;
        if (!z) {
            z34.f(yr2Var).remove(this.e);
        } else {
            if (!z) {
                tk3.h();
                return;
            }
            d34 d34Var = this.a[this.b];
            Object obj = d34Var.a[d34Var.c];
            z34.f(yr2Var).remove(this.e);
            d(obj != null ? obj.hashCode() : 0, yr2Var.b, obj, 0);
        }
        this.e = null;
        this.f = false;
        this.g = yr2Var.d;
    }
}
