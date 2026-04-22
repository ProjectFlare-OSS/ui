package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r25 extends BroadcastReceiver {
    public final /* synthetic */ int a = 0;
    public boolean b;
    public boolean c;
    public final Object d;

    public r25(ut5 ut5Var) {
        n95.j(ut5Var);
        this.d = ut5Var;
    }

    public synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.b) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.c ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.b = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void b() {
        ut5 ut5Var = (ut5) this.d;
        ut5Var.k0();
        ut5Var.b().p();
        ut5Var.b().p();
        if (this.b) {
            ut5Var.a().o.b("Unregistering connectivity change receiver");
            this.b = false;
            this.c = false;
            try {
                ut5Var.l.a.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                ut5Var.a().g.c(e, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    public synchronized void c(Context context) {
        if (!this.b) {
            z65.h("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.b = false;
        }
    }

    public void d(Bundle bundle, zt ztVar, int i, rk5 rk5Var, long j, boolean z) {
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            nv1 nv1Var = (nv1) this.d;
            if (byteArray != null) {
                ((ps3) ((y85) nv1Var.d)).w(qj5.s(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")), j, z);
            } else {
                ((ps3) ((y85) nv1Var.d)).w(v85.b(23, i, ztVar, null, rk5Var), j, z);
            }
        } catch (Throwable unused) {
            z65.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0287  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        /*
            Method dump skipped, instruction units count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r25.onReceive(android.content.Context, android.content.Intent):void");
    }

    public r25(nv1 nv1Var, boolean z) {
        this.d = nv1Var;
        this.c = z;
    }
}
