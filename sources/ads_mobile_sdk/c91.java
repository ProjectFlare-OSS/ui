package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.ow;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c91 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public c91(cw4 cw4Var, cw4 cw4Var2) {
        this.a = cw4Var;
        this.b = cw4Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        Optional optional = (Optional) this.a.get();
        Optional optional2 = (Optional) this.b.get();
        optional.getClass();
        optional2.getClass();
        return new e33((qd2) ow.v(optional, new qd2()), (e91) ow.v(optional2, new e91()), new eg2(), new o6());
    }
}
