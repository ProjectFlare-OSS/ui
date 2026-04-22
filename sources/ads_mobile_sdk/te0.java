package ads_mobile_sdk;

import android.webkit.WebView;
import defpackage.zu4;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class te0 implements Runnable {
    public final /* synthetic */ float a;
    public final /* synthetic */ ue0 b;

    public te0(ue0 ue0Var, float f) {
        this.b = ue0Var;
        this.a = f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        zu4 zu4Var = this.b.a.e;
        float f = this.a;
        ty1 ty1Var = (ty1) zu4Var;
        ty1Var.a = f;
        if (ty1Var.e == null) {
            ty1Var.e = s4.c;
        }
        Iterator it = Collections.unmodifiableCollection(ty1Var.e.b).iterator();
        while (it.hasNext()) {
            t4 t4Var = ((r4) it.next()).d;
            kx1.a.a((WebView) t4Var.b.get(), "setDeviceVolume", Float.valueOf(f), t4Var.a);
        }
    }
}
