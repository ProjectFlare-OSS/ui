package ads_mobile_sdk;

import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d51 implements defpackage.i31 {
    public final /* synthetic */ defpackage.i31 a;
    public final /* synthetic */ g51 b;

    public d51(defpackage.i31 i31Var, g51 g51Var) {
        this.a = i31Var;
        this.b = g51Var;
    }

    @Override // defpackage.i31
    public final Object collect(defpackage.j31 j31Var, defpackage.ee0 ee0Var) {
        Object objCollect = this.a.collect(new c51(j31Var, this.b), ee0Var);
        return objCollect == defpackage.lf0.a ? objCollect : y44.a;
    }
}
