package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.ow;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pd2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public pd2(e41 e41Var, e41 e41Var2, e41 e41Var3) {
        this.a = e41Var;
        this.b = e41Var2;
        this.c = e41Var3;
    }

    @Override // defpackage.nv4
    public final Object get() {
        Optional optional = (Optional) this.a.get();
        Optional optional2 = (Optional) this.b.get();
        Optional optional3 = (Optional) this.c.get();
        optional.getClass();
        optional2.getClass();
        optional3.getClass();
        return new e33((qd2) ow.v(optional, new qd2()), (e91) ow.v(optional2, new e91()), (eg2) ow.v(optional3, new eg2()), new o6());
    }
}
