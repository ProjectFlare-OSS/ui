package ads_mobile_sdk;

import android.widget.FrameLayout;
import android.widget.ImageView;
import defpackage.y44;
import defpackage.yx4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pq1 {
    public final cm0 a;
    public final tl1 b;
    public final cd1 c;

    public pq1(cm0 cm0Var, tl1 tl1Var) {
        cm0Var.getClass();
        tl1Var.getClass();
        this.a = cm0Var;
        this.b = tl1Var;
        this.c = new cd1();
    }

    public final y44 a() {
        FrameLayout frameLayoutC;
        if (this.c.b() && (frameLayoutC = ((xn1) ((yx4) this.c.a("The backing field has not yet been initialized."))).c()) != null) {
            cm0 cm0Var = this.a;
            cm0Var.getClass();
            if (((Boolean) cm0Var.a("gads:nas_interaction_ping_enabled_decagon", Boolean.FALSE, vl.b)).booleanValue()) {
                Map mapB = ((xn1) ((yx4) this.c.a("The backing field has not yet been initialized."))).b();
                ImageView.ScaleType scaleTypeE = ((xn1) ((yx4) this.c.a("The backing field has not yet been initialized."))).e();
                if (scaleTypeE == null) {
                    scaleTypeE = bo1.i;
                }
                tl1 tl1Var = this.b;
                tl1Var.getClass();
                mapB.getClass();
                scaleTypeE.getClass();
                if (!tl1Var.b.getAndSet(true)) {
                    tl1Var.b(frameLayoutC, scaleTypeE, mapB);
                }
            }
        }
        return y44.a;
    }
}
