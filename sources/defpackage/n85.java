package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n85 implements ServiceConnection {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n85(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        v45 t45Var;
        switch (this.a) {
            case 0:
                z65.g("BillingClientTesting", "Billing Override Service connected.");
                r85 r85Var = (r85) this.b;
                int i = u45.b;
                if (iBinder == null) {
                    t45Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    t45Var = iInterfaceQueryLocalInterface instanceof v45 ? (v45) iInterfaceQueryLocalInterface : new t45(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", 3);
                }
                r85Var.G = t45Var;
                r85Var.F = 2;
                r85Var.M(26);
                break;
            default:
                ux5 ux5Var = (ux5) this.b;
                ux5Var.b.a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                ux5Var.a().post(new dc5(this, iBinder));
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                z65.h("BillingClientTesting", "Billing Override Service disconnected.");
                r85 r85Var = (r85) this.b;
                r85Var.G = null;
                r85Var.F = 0;
                break;
            default:
                ux5 ux5Var = (ux5) this.b;
                ux5Var.b.a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                ux5Var.a().post(new nq5(1, this));
                break;
        }
    }
}
