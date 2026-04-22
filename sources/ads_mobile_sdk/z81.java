package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.mr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z81 implements hw4 {
    public final cw4 a;

    public z81(cw4 cw4Var) {
        this.a = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        ((mr4) this.a.get()).getClass();
        return Long.valueOf(SystemClock.elapsedRealtime());
    }
}
