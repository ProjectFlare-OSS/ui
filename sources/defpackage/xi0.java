package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xi0 implements ServiceConnection {
    private Context mApplicationContext;

    public abstract void onCustomTabsServiceConnected(ComponentName componentName, si0 si0Var);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        qh1 qh1Var;
        if (this.mApplicationContext == null) {
            xw.p("Custom Tabs Service connected before an applicationcontext has been provided.");
            return;
        }
        int i = ph1.a;
        if (iBinder == null) {
            qh1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(qh1.ko);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof qh1)) {
                oh1 oh1Var = new oh1();
                oh1Var.a = iBinder;
                qh1Var = oh1Var;
            } else {
                qh1Var = (qh1) iInterfaceQueryLocalInterface;
            }
        }
        onCustomTabsServiceConnected(componentName, new wi0(qh1Var, componentName));
    }

    public void setApplicationContext(Context context) {
        this.mApplicationContext = context;
    }
}
