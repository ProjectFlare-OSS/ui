package ads_mobile_sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import defpackage.eo4;
import defpackage.pp4;
import defpackage.rw4;
import defpackage.vl5;
import defpackage.wo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m31 implements ServiceConnection {
    public final rw4 a;
    public final /* synthetic */ n31 b;

    public m31(n31 n31Var, a41 a41Var) {
        this.b = n31Var;
        this.a = a41Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        pp4 eo4Var;
        vl5.f("Install Referrer service connected.");
        n31 n31Var = this.b;
        int i = wo4.i;
        if (iBinder == null) {
            eo4Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            eo4Var = iInterfaceQueryLocalInterface instanceof pp4 ? (pp4) iInterfaceQueryLocalInterface : new eo4(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        }
        n31Var.d = eo4Var;
        this.b.a = 2;
        ((a41) this.a).a(0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        vl5.i("Install Referrer service disconnected.");
        n31 n31Var = this.b;
        n31Var.d = null;
        n31Var.a = 0;
        this.a.getClass();
    }
}
