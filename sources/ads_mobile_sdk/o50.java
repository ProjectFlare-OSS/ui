package ads_mobile_sdk;

import android.content.ComponentName;
import android.content.Context;
import android.os.RemoteException;
import defpackage.qh1;
import defpackage.yi0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o50 extends defpackage.xi0 {
    public final Context a;
    public final defpackage.kf0 b;
    public final kk2 c;
    public yi0 d;
    public defpackage.si0 e;
    public final AtomicBoolean f;

    public o50(Context context, defpackage.kf0 kf0Var, kk2 kk2Var) {
        context.getClass();
        kf0Var.getClass();
        kk2Var.getClass();
        this.a = context;
        this.b = kf0Var;
        this.c = kk2Var;
        this.f = new AtomicBoolean(false);
    }

    @Override // defpackage.xi0
    public final void onCustomTabsServiceConnected(ComponentName componentName, defpackage.si0 si0Var) {
        componentName.getClass();
        si0Var.getClass();
        qh1 qh1Var = si0Var.a;
        this.e = si0Var;
        try {
            ((defpackage.oh1) qh1Var).I();
        } catch (RemoteException unused) {
        }
        defpackage.ri0 ri0Var = new defpackage.ri0(new n50(this));
        yi0 yi0Var = !((defpackage.oh1) qh1Var).u(ri0Var) ? null : new yi0(qh1Var, ri0Var, si0Var.b);
        this.d = yi0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.d = null;
        this.e = null;
    }
}
