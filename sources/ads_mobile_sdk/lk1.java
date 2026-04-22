package ads_mobile_sdk;

import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lk1 implements defpackage.i31 {
    public final /* synthetic */ defpackage.i31 a;
    public final /* synthetic */ ok1 b;

    public lk1(defpackage.i31 i31Var, ok1 ok1Var) {
        this.a = i31Var;
        this.b = ok1Var;
    }

    @Override // defpackage.i31
    public final Object collect(defpackage.j31 j31Var, defpackage.ee0 ee0Var) {
        Object objCollect = this.a.collect(new kk1(j31Var, this.b), ee0Var);
        return objCollect == defpackage.lf0.a ? objCollect : y44.a;
    }
}
