package ads_mobile_sdk;

import defpackage.q81;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class aj2 extends defpackage.nt1 implements q81 {
    public final /* synthetic */ f91 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj2(f91 f91Var) {
        super(1);
        this.a = f91Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        y44 y44Var;
        defpackage.a83 a83Var = (defpackage.a83) obj;
        pd0 pd0VarH = this.a.h();
        synchronized (pd0VarH) {
            pd0VarH.i = a83Var;
            pd0VarH.a((defpackage.d6) a83Var);
            pd0VarH.a((defpackage.wh2) a83Var);
            y44Var = y44.a;
        }
        return y44Var;
    }
}
