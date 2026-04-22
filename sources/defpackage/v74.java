package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v74 extends or {
    public final Object i;

    public v74(xg0 xg0Var, Object obj) {
        super(Collections.EMPTY_LIST);
        j(xg0Var);
        this.i = obj;
    }

    @Override // defpackage.or
    public final float b() {
        return 1.0f;
    }

    @Override // defpackage.or
    public final Object e() {
        xg0 xg0Var = this.e;
        Object obj = this.i;
        float f = this.d;
        return xg0Var.J(0.0f, 0.0f, obj, obj, f, f, f);
    }

    @Override // defpackage.or
    public final Object f(ds1 ds1Var, float f) {
        return e();
    }

    @Override // defpackage.or
    public final void h() {
        if (this.e != null) {
            super.h();
        }
    }

    @Override // defpackage.or
    public final void i(float f) {
        this.d = f;
    }
}
