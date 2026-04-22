package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.kk4;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class od2 implements hw4 {
    public final cw4 a;

    public od2(cw4 cw4Var) {
        this.a = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        ((kk4) this.a.get()).getClass();
        String strValueOf = String.valueOf(new Random().nextInt(Integer.MAX_VALUE));
        defpackage.cf1.h(strValueOf);
        return strValueOf;
    }
}
