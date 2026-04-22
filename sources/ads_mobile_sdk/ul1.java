package ads_mobile_sdk;

import defpackage.kd2;
import defpackage.q81;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ul1 extends defpackage.nt1 implements q81 {
    public final /* synthetic */ vl1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul1(vl1 vl1Var) {
        super(1);
        this.a = vl1Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        y44 y44Var;
        kd2 kd2Var = (kd2) obj;
        pd0 pd0VarH = this.a.b.h();
        synchronized (pd0VarH) {
            pd0VarH.k = kd2Var;
            pd0VarH.a(kd2Var);
            y44Var = y44.a;
        }
        return y44Var;
    }
}
