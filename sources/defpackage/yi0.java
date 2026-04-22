package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yi0 {
    public final Object a = new Object();
    public final qh1 b;
    public final ri0 c;
    public final ComponentName d;

    public yi0(qh1 qh1Var, ri0 ri0Var, ComponentName componentName) {
        this.b = qh1Var;
        this.c = ri0Var;
        this.d = componentName;
    }

    public final void a(String str) {
        Bundle bundle = new Bundle();
        synchronized (this.a) {
            try {
                try {
                    ((oh1) this.b).F(this.c, str, bundle);
                } catch (RemoteException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
