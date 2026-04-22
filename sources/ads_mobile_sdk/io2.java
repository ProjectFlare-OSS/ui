package ads_mobile_sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class io2 implements ServiceConnection {
    public final /* synthetic */ jo2 a;

    public io2(jo2 jo2Var) {
        this.a = jo2Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.a.b.a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.a.b(new go2(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a.b.a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.a.b(new ho2(this));
    }
}
