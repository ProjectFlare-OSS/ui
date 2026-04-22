package ads_mobile_sdk;

import android.widget.FrameLayout;
import android.widget.ImageView;
import defpackage.on4;
import defpackage.y44;
import defpackage.yx4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fo1 implements on4 {
    public final tl1 a;
    public final cd1 b;

    public fo1(tl1 tl1Var) {
        tl1Var.getClass();
        this.a = tl1Var;
        this.b = new cd1();
    }

    @Override // defpackage.on4
    public final Object a(boolean z, defpackage.ee0 ee0Var) {
        FrameLayout frameLayoutC;
        if (z && this.b.b() && (frameLayoutC = ((xn1) ((yx4) this.b.a("The backing field has not yet been initialized."))).c()) != null) {
            Map mapB = ((xn1) ((yx4) this.b.a("The backing field has not yet been initialized."))).b();
            ImageView.ScaleType scaleTypeE = ((xn1) ((yx4) this.b.a("The backing field has not yet been initialized."))).e();
            if (scaleTypeE == null) {
                scaleTypeE = bo1.i;
            }
            tl1 tl1Var = this.a;
            tl1Var.getClass();
            mapB.getClass();
            scaleTypeE.getClass();
            if (!tl1Var.a.getAndSet(true)) {
                tl1Var.a(frameLayoutC, scaleTypeE, mapB);
            }
        }
        return y44.a;
    }
}
