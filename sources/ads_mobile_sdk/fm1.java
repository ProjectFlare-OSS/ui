package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.gw0;
import defpackage.hw4;
import defpackage.ud2;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fm1 implements hw4 {
    public final cw4 a;

    public fm1(cw4 cw4Var) {
        this.a = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        Optional optional = (Optional) this.a.get();
        optional.getClass();
        if (optional.isPresent()) {
            ((ud2) ((defpackage.xd2) optional.get())).getClass();
        }
        return gw0.a;
    }
}
