package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ic0 {
    public int b;
    public boolean c;
    public final ad0 d;
    public final int e;
    public ic0 f;
    public xo3 i;
    public HashSet a = null;
    public int g = 0;
    public int h = Integer.MIN_VALUE;

    public ic0(ad0 ad0Var, int i) {
        this.d = ad0Var;
        this.e = i;
    }

    public final void a(ic0 ic0Var, int i, int i2) {
        if (ic0Var == null) {
            g();
            return;
        }
        this.f = ic0Var;
        if (ic0Var.a == null) {
            ic0Var.a = new HashSet();
        }
        HashSet hashSet = this.f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i;
        this.h = i2;
    }

    public final void b(int i, nd4 nd4Var, ArrayList arrayList) {
        HashSet hashSet = this.a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                mk5.D(((ic0) it.next()).d, i, arrayList, nd4Var);
            }
        }
    }

    public final int c() {
        if (this.c) {
            return this.b;
        }
        return 0;
    }

    public final int d() {
        ic0 ic0Var;
        if (this.d.f0 == 8) {
            return 0;
        }
        int i = this.h;
        return (i == Integer.MIN_VALUE || (ic0Var = this.f) == null || ic0Var.d.f0 != 8) ? this.g : i;
    }

    public final boolean e() {
        ic0 ic0Var;
        HashSet<ic0> hashSet = this.a;
        if (hashSet != null) {
            for (ic0 ic0Var2 : hashSet) {
                ad0 ad0Var = ic0Var2.d;
                int i = ic0Var2.e;
                switch (nm4.q(i)) {
                    case 0:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        ic0Var = null;
                        break;
                    case 1:
                        ic0Var = ad0Var.J;
                        break;
                    case 2:
                        ic0Var = ad0Var.K;
                        break;
                    case 3:
                        ic0Var = ad0Var.H;
                        break;
                    case 4:
                        ic0Var = ad0Var.I;
                        break;
                    default:
                        xw.i(nm4.p(i));
                        return false;
                }
                if (ic0Var.f()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean f() {
        return this.f != null;
    }

    public final void g() {
        HashSet hashSet;
        ic0 ic0Var = this.f;
        if (ic0Var != null && (hashSet = ic0Var.a) != null) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = Integer.MIN_VALUE;
        this.c = false;
        this.b = 0;
    }

    public final void h() {
        xo3 xo3Var = this.i;
        if (xo3Var == null) {
            this.i = new xo3(1);
        } else {
            xo3Var.c();
        }
    }

    public final void i(int i) {
        this.b = i;
        this.c = true;
    }

    public final String toString() {
        return this.d.g0 + ":" + nm4.p(this.e);
    }
}
