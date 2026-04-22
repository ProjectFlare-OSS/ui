package ads_mobile_sdk;

import defpackage.q81;
import defpackage.qm1;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q91 extends defpackage.nt1 implements q81 {
    public final /* synthetic */ r91 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q91(r91 r91Var) {
        super(1);
        this.a = r91Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        y44 y44Var;
        qm1 qm1Var = (qm1) obj;
        pd0 pd0VarH = this.a.b.h();
        synchronized (pd0VarH) {
            pd0VarH.h = qm1Var;
            pd0VarH.a((defpackage.d6) qm1Var);
            pd0VarH.a((defpackage.zh2) qm1Var);
            y44Var = y44.a;
        }
        return y44Var;
    }
}
