package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w21 extends es1 {
    @Override // defpackage.or
    public final Object f(ds1 ds1Var, float f) {
        return Float.valueOf(m(ds1Var, f));
    }

    public final float l() {
        return m(this.c.f(), c());
    }

    public final float m(ds1 ds1Var, float f) {
        float f2;
        Object obj = ds1Var.b;
        Object obj2 = ds1Var.b;
        if (obj == null || ds1Var.c == null) {
            xw.p("Missing values for keyframe.");
            return 0.0f;
        }
        xg0 xg0Var = this.e;
        if (xg0Var != null) {
            f2 = f;
            Float f3 = (Float) xg0Var.J(ds1Var.g, ds1Var.h.floatValue(), (Float) obj2, (Float) ds1Var.c, f2, d(), this.d);
            if (f3 != null) {
                return f3.floatValue();
            }
        } else {
            f2 = f;
        }
        if (ds1Var.i == -3987645.8f) {
            ds1Var.i = ((Float) obj2).floatValue();
        }
        float f4 = ds1Var.i;
        if (ds1Var.j == -3987645.8f) {
            ds1Var.j = ((Float) ds1Var.c).floatValue();
        }
        return r92.f(f4, ds1Var.j, f2);
    }
}
