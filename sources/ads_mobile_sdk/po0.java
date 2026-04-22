package ads_mobile_sdk;

import defpackage.em4;
import defpackage.nt4;
import defpackage.xw;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class po0 extends em4 {
    public final ro0 a;
    public ro0 b;

    public po0(ro0 ro0Var) {
        this.a = ro0Var;
        if (ro0Var.j()) {
            xw.l("Default instance must be immutable.");
            throw null;
        }
        this.b = c();
    }

    public final ro0 a() {
        boolean zJ = this.b.j();
        ro0 ro0Var = this.b;
        if (zJ) {
            ro0Var.k();
            ro0Var = this.b;
        }
        ro0Var.getClass();
        if (ro0.a(ro0Var, true)) {
            return ro0Var;
        }
        throw new nt4();
    }

    public final void b() {
        if (this.b.j()) {
            return;
        }
        ro0 ro0Var = (ro0) this.a.a(4, (ro0) null);
        a(ro0Var, this.b);
        this.b = ro0Var;
    }

    public final ro0 c() {
        return this.a.m();
    }

    public final Object clone() {
        po0 po0Var = (po0) this.a.a(5, (ro0) null);
        boolean zJ = this.b.j();
        ro0 ro0Var = this.b;
        if (zJ) {
            ro0Var.k();
            ro0Var = this.b;
        }
        po0Var.b = ro0Var;
        return po0Var;
    }

    public static void a(ro0 ro0Var, Object obj) {
        r92 r92Var = r92.c;
        r92Var.getClass();
        r92Var.a(ro0Var.getClass()).a(ro0Var, obj);
    }
}
