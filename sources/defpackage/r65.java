package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r65 extends ResultReceiver {
    public final /* synthetic */ hx3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r65(Handler handler, hx3 hx3Var) {
        super(handler);
        this.a = hx3Var;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        this.a.c(null);
    }
}
