package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bf0 extends k0 implements we0 {
    public static final af0 b = new af0(ju0.f, new qw(1));

    public bf0() {
        super(ju0.f);
    }

    public abstract void U(ye0 ye0Var, Runnable runnable);

    public void V(ye0 ye0Var, Runnable runnable) {
        z34.N(this, ye0Var, runnable);
    }

    public boolean W(ye0 ye0Var) {
        return !(this instanceof s44);
    }

    public bf0 X(int i, String str) {
        z34.j(i);
        return new kw1(this, i, str);
    }

    @Override // defpackage.k0, defpackage.ye0
    public final we0 get(xe0 xe0Var) {
        xe0Var.getClass();
        if (xe0Var instanceof af0) {
            af0 af0Var = (af0) xe0Var;
            xe0 key = getKey();
            key.getClass();
            if (key != af0Var && af0Var.b != key) {
                return null;
            }
            we0 we0Var = (we0) af0Var.a.invoke(this);
            if (we0Var instanceof we0) {
                return we0Var;
            }
        } else if (ju0.f == xe0Var) {
            return this;
        }
        return null;
    }

    @Override // defpackage.k0, defpackage.ye0
    public final ye0 minusKey(xe0 xe0Var) {
        xe0Var.getClass();
        if (xe0Var instanceof af0) {
            af0 af0Var = (af0) xe0Var;
            xe0 key = getKey();
            key.getClass();
            if ((key != af0Var && af0Var.b != key) || ((we0) af0Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (ju0.f != xe0Var) {
            return this;
        }
        return zv0.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + ll0.w(this);
    }
}
