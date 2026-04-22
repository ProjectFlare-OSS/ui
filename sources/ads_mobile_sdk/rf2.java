package ads_mobile_sdk;

import defpackage.y44;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rf2 implements defpackage.j31 {
    public final /* synthetic */ defpackage.ep1 a;

    public rf2(defpackage.ep1 ep1Var) {
        this.a = ep1Var;
    }

    @Override // defpackage.j31
    public final Object emit(Object obj, defpackage.ee0 ee0Var) {
        this.a.c(new oc2(new CancellationException("Ad request cancelled by publisher action.")));
        return y44.a;
    }
}
