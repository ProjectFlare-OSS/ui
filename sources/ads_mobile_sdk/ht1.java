package ads_mobile_sdk;

import android.view.View;
import defpackage.fn4;
import defpackage.y44;
import defpackage.yi4;
import defpackage.yx4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ht1 implements yi4 {
    public final tl1 a;
    public final cl1 b;

    public ht1(tl1 tl1Var, cl1 cl1Var) {
        tl1Var.getClass();
        cl1Var.getClass();
        this.a = tl1Var;
        this.b = cl1Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        xn1 xn1Var;
        View viewB;
        al1 al1Var = this.b.b;
        int i = al1Var == null ? -1 : fn4.a[al1Var.ordinal()];
        y44 y44Var = y44.a;
        if (i != -1) {
            if (i == 1) {
                yx4 yx4Var = (yx4) this.a.c.get();
                if (yx4Var != null && (viewB = (xn1Var = (xn1) yx4Var).b("3010")) != null) {
                    xn1Var.onClick(viewB);
                }
            } else if (i == 2) {
                this.a.a("_videoMediaView");
            }
        }
        return y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_NATIVE_VIDEO_CLICKED;
    }
}
