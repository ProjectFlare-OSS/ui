package ads_mobile_sdk;

import defpackage.ev4;
import defpackage.ol3;
import defpackage.zi4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class or2 implements zi4 {
    public final i00 a;
    public final ol3 b;
    public final List c;
    public final boolean d;
    public final List e;

    public or2(cm0 cm0Var, i00 i00Var, ol3 ol3Var) {
        cm0Var.getClass();
        i00Var.getClass();
        ol3Var.getClass();
        this.a = i00Var;
        this.b = ol3Var;
        this.c = cm0Var.H();
        this.d = cm0Var.g0();
        this.e = cm0Var.C();
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.AD_RESPONSE_ENCRYPTION_KEY;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        if (!(this.d ? this.e : this.c).contains(String.valueOf(this.b.k.getNumber()))) {
            return new op0(new nr2(null));
        }
        ev4 ev4VarB = this.a.b();
        if (ev4VarB instanceof ip0) {
            return (ip0) ev4VarB;
        }
        ev4VarB.getClass();
        return new op0(new nr2((String) ((op0) ev4VarB).b));
    }
}
