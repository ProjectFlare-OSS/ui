package ads_mobile_sdk;

import android.os.RemoteException;
import defpackage.hx3;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eo2 extends em2 {
    public final /* synthetic */ jo2 b;

    public eo2(jo2 jo2Var) {
        this.b = jo2Var;
    }

    @Override // ads_mobile_sdk.em2
    public final void a() {
        synchronized (this.b.f) {
            try {
                if (this.b.l.get() > 0 && this.b.l.decrementAndGet() > 0) {
                    this.b.b.a("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                jo2 jo2Var = this.b;
                if (jo2Var.n != null) {
                    jo2Var.b.a("Unbind from service.", new Object[0]);
                    jo2 jo2Var2 = this.b;
                    jo2Var2.a.unbindService(jo2Var2.m);
                    jo2 jo2Var3 = this.b;
                    jo2Var3.g = false;
                    jo2Var3.n = null;
                    jo2Var3.m = null;
                }
                jo2 jo2Var4 = this.b;
                Iterator it = jo2Var4.e.iterator();
                while (it.hasNext()) {
                    ((hx3) it.next()).b(new RemoteException(jo2Var4.c + " : Binder has died."));
                }
                jo2Var4.e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
