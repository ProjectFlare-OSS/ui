package ads_mobile_sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vm2 extends BroadcastReceiver {
    public final /* synthetic */ wm2 a = wm2.d;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
            wm2 wm2Var = this.a;
            wm2Var.a(true, wm2Var.c);
            this.a.b = true;
        } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
            wm2 wm2Var2 = this.a;
            wm2Var2.a(false, wm2Var2.c);
            this.a.b = false;
        }
    }
}
