package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import defpackage.cp;
import defpackage.fx2;
import defpackage.l35;
import defpackage.r64;
import defpackage.ra;
import defpackage.s15;
import defpackage.w24;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        w24.b(context);
        s15 s15VarA = cp.a();
        s15VarA.y(queryParameter);
        s15VarA.d = fx2.b(iIntValue);
        if (queryParameter2 != null) {
            s15VarA.c = Base64.decode(queryParameter2, 0);
        }
        l35 l35Var = w24.a().d;
        ((Executor) l35Var.e).execute(new r64(l35Var, s15VarA.i(), i, new ra(0)));
    }
}
