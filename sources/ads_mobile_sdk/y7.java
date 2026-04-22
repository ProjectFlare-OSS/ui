package ads_mobile_sdk;

import defpackage.iy4;
import defpackage.y44;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y7 implements iy4 {
    public final e2 a;
    public final AtomicBoolean b;

    public y7(e2 e2Var) {
        e2Var.getClass();
        this.a = e2Var;
        this.b = new AtomicBoolean(false);
    }

    @Override // defpackage.iy4
    public final Object a(f93 f93Var, defpackage.ee0 ee0Var) {
        Object objQ;
        return (f93Var.b && this.b.compareAndSet(false, true) && (objQ = this.a.q(ee0Var)) == defpackage.lf0.a) ? objQ : y44.a;
    }
}
