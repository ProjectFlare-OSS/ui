package ads_mobile_sdk;

import android.os.Bundle;
import defpackage.a74;
import defpackage.mk5;
import defpackage.nq4;
import defpackage.on4;
import defpackage.y44;
import defpackage.y73;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ki0 implements on4, nq4 {
    public final defpackage.rr a;
    public final pi0 b;
    public final h1 c;
    public final defpackage.kf0 d;

    public ki0(defpackage.rr rrVar, pi0 pi0Var, h1 h1Var, defpackage.kf0 kf0Var) {
        rrVar.getClass();
        pi0Var.getClass();
        h1Var.getClass();
        kf0Var.getClass();
        this.a = rrVar;
        this.b = pi0Var;
        this.c = h1Var;
        this.d = kf0Var;
    }

    @Override // defpackage.nq4
    public final y44 a(y73 y73Var, defpackage.ee0 ee0Var) {
        String strE;
        Object objA = this.b.a("generateEventId");
        String string = objA != null ? objA.toString() : null;
        y44 y44Var = y44.a;
        if (string == null || (strE = this.a.e()) == null) {
            return y44Var;
        }
        Bundle bundleF = a74.f(new defpackage.gm2("_ai", strE), new defpackage.gm2("reward_type", y73Var.getType()), new defpackage.gm2("reward_value", new Integer(y73Var.getAmount())));
        Bundle bundle = this.c.q;
        mi0 mi0Var = mi0.b;
        bundle.putBundle("_ar", bundleF);
        defpackage.kf0 kf0Var = this.d;
        ji0 ji0Var = new ji0(this, bundle, string, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(ji0Var, null), 2);
        return y44Var;
    }

    @Override // defpackage.on4
    public final Object a(boolean z, defpackage.ee0 ee0Var) {
        String strE = this.a.e();
        y44 y44Var = y44.a;
        if (strE == null) {
            return y44Var;
        }
        defpackage.kf0 kf0Var = this.d;
        ii0 ii0Var = new ii0(this, strE, z, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(ii0Var, null), 2);
        return y44Var;
    }
}
