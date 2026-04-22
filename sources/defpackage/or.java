package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class or {
    public final lr c;
    public xg0 e;
    public final ArrayList a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;
    public Object f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    public or(List list) {
        lr nrVar;
        if (list.isEmpty()) {
            nrVar = new xm5(14);
        } else {
            nrVar = list.size() == 1 ? new nr(list) : new mr(list);
        }
        this.c = nrVar;
    }

    public final void a(kr krVar) {
        this.a.add(krVar);
    }

    public float b() {
        if (this.h == -1.0f) {
            this.h = this.c.i();
        }
        return this.h;
    }

    public final float c() {
        Interpolator interpolator;
        ds1 ds1VarF = this.c.f();
        if (ds1VarF == null || ds1VarF.c() || (interpolator = ds1VarF.d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(d());
    }

    public final float d() {
        if (this.b) {
            return 0.0f;
        }
        ds1 ds1VarF = this.c.f();
        if (ds1VarF.c()) {
            return 0.0f;
        }
        return (this.d - ds1VarF.b()) / (ds1VarF.a() - ds1VarF.b());
    }

    public Object e() {
        float fD = d();
        xg0 xg0Var = this.e;
        lr lrVar = this.c;
        if (xg0Var == null && lrVar.d(fD) && !k()) {
            return this.f;
        }
        ds1 ds1VarF = lrVar.f();
        Interpolator interpolator = ds1VarF.e;
        Interpolator interpolator2 = ds1VarF.f;
        Object objF = (interpolator == null || interpolator2 == null) ? f(ds1VarF, c()) : g(ds1VarF, fD, interpolator.getInterpolation(fD), interpolator2.getInterpolation(fD));
        this.f = objF;
        return objF;
    }

    public abstract Object f(ds1 ds1Var, float f);

    public Object g(ds1 ds1Var, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void h() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            ((kr) arrayList.get(i)).a();
            i++;
        }
    }

    public void i(float f) {
        lr lrVar = this.c;
        if (lrVar.isEmpty()) {
            return;
        }
        if (this.g == -1.0f) {
            this.g = lrVar.j();
        }
        float f2 = this.g;
        if (f < f2) {
            if (f2 == -1.0f) {
                this.g = lrVar.j();
            }
            f = this.g;
        } else if (f > b()) {
            f = b();
        }
        if (f == this.d) {
            return;
        }
        this.d = f;
        if (lrVar.g(f)) {
            h();
        }
    }

    public final void j(xg0 xg0Var) {
        xg0 xg0Var2 = this.e;
        if (xg0Var2 != null) {
            xg0Var2.getClass();
        }
        this.e = xg0Var;
    }

    public boolean k() {
        return false;
    }
}
