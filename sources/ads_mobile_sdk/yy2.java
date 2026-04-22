package ads_mobile_sdk;

import defpackage.c6;
import defpackage.g72;
import defpackage.lq4;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yy2 implements lq4 {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ defpackage.pz b;
    public final /* synthetic */ cz2 c;

    public yy2(cz2 cz2Var, AtomicBoolean atomicBoolean, defpackage.pz pzVar) {
        this.a = atomicBoolean;
        this.b = pzVar;
        this.c = cz2Var;
    }

    public final void a(c6 c6Var) {
        c6Var.getClass();
        if (this.a.getAndSet(true)) {
            return;
        }
        this.b.resumeWith(new lp0(new g72(c6Var.a, c6Var.b, "com.google.android.libraries.ads.mobile.sdk")));
    }
}
