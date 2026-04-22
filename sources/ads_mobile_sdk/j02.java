package ads_mobile_sdk;

import android.app.Activity;
import android.content.ComponentName;
import android.net.Uri;
import android.os.RemoteException;
import defpackage.qh1;
import defpackage.yi0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j02 extends defpackage.xi0 {
    public final /* synthetic */ o02 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ Uri c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Map e;

    public j02(o02 o02Var, Activity activity, Uri uri, String str, Map map) {
        this.a = o02Var;
        this.b = activity;
        this.c = uri;
        this.d = str;
        this.e = map;
    }

    @Override // defpackage.xi0
    public final void onCustomTabsServiceConnected(ComponentName componentName, defpackage.si0 si0Var) {
        componentName.getClass();
        si0Var.getClass();
        qh1 qh1Var = si0Var.a;
        try {
            ((defpackage.oh1) qh1Var).I();
        } catch (RemoteException unused) {
        }
        yi0 yi0Var = null;
        defpackage.ri0 ri0Var = new defpackage.ri0(null);
        try {
            if (((defpackage.oh1) qh1Var).u(ri0Var)) {
                yi0Var = new yi0(qh1Var, ri0Var, si0Var.b);
            }
        } catch (RemoteException unused2) {
        }
        this.a.a(yi0Var, this.b, this.c, this.d, this.e);
        this.b.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClass();
    }
}
