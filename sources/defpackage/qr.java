package defpackage;

import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qr extends i43 {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                Log.wtf("BasePendingResult", pk4.k(i, "Don't know how to handle message: "), new Exception());
                return;
            } else {
                ((BasePendingResult) message.obj).W(Status.m);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        if (pair.first != null) {
            ki4.p();
            return;
        }
        try {
            throw null;
        } catch (RuntimeException e) {
            y8 y8Var = BasePendingResult.q;
            throw e;
        }
    }
}
