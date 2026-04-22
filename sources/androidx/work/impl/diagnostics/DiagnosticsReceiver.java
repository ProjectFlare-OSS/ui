package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.bk1;
import defpackage.g02;
import defpackage.ig4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String a = g02.g("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String str = a;
        g02.e().b(str, "Requesting diagnostics", new Throwable[0]);
        try {
            ig4.b(context).a(new bk1(DiagnosticsWorker.class).i());
        } catch (IllegalStateException e) {
            g02.e().c(str, "WorkManager is not initialized", e);
        }
    }
}
