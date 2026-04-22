package ads_mobile_sdk;

import android.widget.FrameLayout;
import defpackage.yx4;
import defpackage.zn4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jo1 {
    public final zn4 a;
    public final fo1 b;
    public final pq1 c;

    public jo1(zn4 zn4Var, fo1 fo1Var, pq1 pq1Var) {
        zn4Var.getClass();
        fo1Var.getClass();
        pq1Var.getClass();
        this.a = zn4Var;
        this.b = fo1Var;
        this.c = pq1Var;
    }

    public final void a(yx4 yx4Var) throws Throwable {
        yx4Var.getClass();
        this.b.b.a(yx4Var);
        this.c.c.a(yx4Var);
        FrameLayout frameLayoutC = ((xn1) yx4Var).c();
        if (frameLayoutC != null) {
            zn4 zn4Var = this.a;
            zn4Var.getClass();
            zn4Var.e = frameLayoutC;
            zn4Var.f = true;
            zn4Var.a(frameLayoutC);
        }
    }
}
