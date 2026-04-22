package ads_mobile_sdk;

import android.content.Context;
import android.os.HandlerThread;
import defpackage.dk4;
import defpackage.fr;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class co0 implements defpackage.er, fr {
    public final go0 a;
    public final String b;
    public final String c;
    public final LinkedBlockingQueue d;
    public final HandlerThread e;

    public co0(Context context, String str, String str2) {
        this.b = str;
        this.c = str2;
        HandlerThread handlerThread = new HandlerThread("GassClient");
        this.e = handlerThread;
        handlerThread.start();
        this.a = new go0(context, handlerThread.getLooper(), this, this, 9200000);
        this.d = new LinkedBlockingQueue();
        a();
    }

    public final void a() {
        this.a.checkAvailabilityAndConnect();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c3  */
    @Override // defpackage.er
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onConnected(android.os.Bundle r6) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.co0.onConnected(android.os.Bundle):void");
    }

    @Override // defpackage.fr
    public final void onConnectionFailed(defpackage.pb0 pb0Var) {
        try {
            LinkedBlockingQueue linkedBlockingQueue = this.d;
            dk4 dk4VarT = ib.t();
            dk4VarT.e(32768L);
            linkedBlockingQueue.put((ib) dk4VarT.a());
        } catch (InterruptedException unused) {
        }
    }

    @Override // defpackage.er
    public final void onConnectionSuspended(int i) {
        try {
            LinkedBlockingQueue linkedBlockingQueue = this.d;
            dk4 dk4VarT = ib.t();
            dk4VarT.e(32768L);
            linkedBlockingQueue.put((ib) dk4VarT.a());
        } catch (InterruptedException unused) {
        }
    }
}
