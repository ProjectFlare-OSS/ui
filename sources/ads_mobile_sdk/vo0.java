package ads_mobile_sdk;

import defpackage.gm4;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vo0 extends CancellationException implements gm4 {
    public final CancellationException a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo0(CancellationException cancellationException) {
        super(cancellationException.getMessage());
        cancellationException.getClass();
        this.a = cancellationException;
    }

    @Override // defpackage.gm4
    public final Throwable a() {
        return this.a;
    }
}
