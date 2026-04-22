package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k05 extends i43 {
    public final Context a;
    public final /* synthetic */ mb1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k05(mb1 mb1Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 1);
        this.b = mb1Var;
        this.a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i);
            return;
        }
        int i2 = nb1.a;
        mb1 mb1Var = this.b;
        Context context = this.a;
        int iB = mb1Var.b(context, i2);
        int i3 = tb1.e;
        if (iB == 1 || iB == 2 || iB == 3 || iB == 9) {
            Intent intentA = mb1Var.a(iB, context, "n");
            mb1Var.g(context, iB, intentA == null ? null : PendingIntent.getActivity(context, 0, intentA, 201326592));
        }
    }
}
