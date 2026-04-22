package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zv1 implements hw4 {
    public final cw4 a;

    public zv1(cw4 cw4Var) {
        this.a = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        cm0 cm0Var = (cm0) this.a.get();
        cm0Var.getClass();
        return Long.valueOf(defpackage.es0.e(((defpackage.es0) cm0Var.a("gads:http_url_connection_factory:timeout_millis", new defpackage.es0(cm0.y), vl.j)).a));
    }
}
