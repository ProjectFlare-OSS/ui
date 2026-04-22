package defpackage;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tr5 extends w45 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tr5(Object obj, lk5 lk5Var, int i) {
        super(lk5Var);
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.w45
    public final void a() {
        int i = this.e;
        Object obj = this.f;
        switch (i) {
            case 0:
                zr5 zr5Var = (zr5) obj;
                cs5 cs5Var = zr5Var.d;
                cs5Var.p();
                ji5 ji5Var = (ji5) cs5Var.b;
                ji5Var.k.getClass();
                zr5Var.a(false, false, SystemClock.elapsedRealtime());
                z85 z85Var = ji5Var.n;
                ji5.i(z85Var);
                ji5Var.k.getClass();
                z85Var.s(SystemClock.elapsedRealtime());
                break;
            case 1:
                ls5 ls5Var = (ls5) obj;
                ls5Var.t();
                if5 if5Var = ((ji5) ls5Var.b).f;
                ji5.l(if5Var);
                if5Var.o.b("Starting upload from DelayedRunnable");
                ls5Var.c.q();
                break;
            default:
                ut5 ut5Var = (ut5) obj;
                ut5Var.b().p();
                String str = (String) ut5Var.q.pollFirst();
                if (str != null) {
                    ut5Var.f().getClass();
                    ut5Var.I = SystemClock.elapsedRealtime();
                    ut5Var.a().o.c(str, "Sending trigger URI notification to app");
                    Intent intent = new Intent();
                    intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intent.setPackage(str);
                    Context context = ut5Var.l.a;
                    if (Build.VERSION.SDK_INT < 34) {
                        context.sendBroadcast(intent);
                    } else {
                        context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                    }
                }
                ut5Var.H();
                break;
        }
    }
}
