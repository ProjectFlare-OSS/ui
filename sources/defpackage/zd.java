package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zd implements ComponentCallbacks2 {
    public final /* synthetic */ r63 a;

    public zd(r63 r63Var) {
        this.a = r63Var;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        r63 r63Var = this.a;
        synchronized (r63Var) {
            r63Var.a.c();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        r63 r63Var = this.a;
        synchronized (r63Var) {
            r63Var.a.c();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        r63 r63Var = this.a;
        synchronized (r63Var) {
            r63Var.a.c();
        }
    }
}
