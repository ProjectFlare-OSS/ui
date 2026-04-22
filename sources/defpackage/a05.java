package defpackage;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a05 extends BroadcastReceiver {
    public Context a;
    public final ps3 b;

    public a05(ps3 ps3Var) {
        this.b = ps3Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            ps3 ps3Var = this.b;
            tz4 tz4Var = (tz4) ((t91) ps3Var.c).c;
            tz4Var.c.set(null);
            i43 i43Var = tz4Var.g.n;
            i43Var.sendMessage(i43Var.obtainMessage(3));
            AlertDialog alertDialog = (AlertDialog) ps3Var.b;
            if (alertDialog.isShowing()) {
                alertDialog.dismiss();
            }
            synchronized (this) {
                try {
                    Context context2 = this.a;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.a = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
