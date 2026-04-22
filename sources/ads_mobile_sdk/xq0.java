package ads_mobile_sdk;

import defpackage.gm4;
import defpackage.i04;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xq0 extends CancellationException implements gm4 {
    public final i04 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq0(i04 i04Var) {
        super(i04Var.getMessage());
        i04Var.getClass();
        this.a = i04Var;
    }

    @Override // defpackage.gm4
    public final Throwable a() {
        return this.a;
    }
}
