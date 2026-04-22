package ads_mobile_sdk;

import defpackage.ly4;
import defpackage.xq4;
import defpackage.y44;
import java.util.Iterator;
import java.util.Timer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uw1 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ ya1 a;
    public final /* synthetic */ ly4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw1(ya1 ya1Var, ly4 ly4Var) {
        super(0);
        this.a = ya1Var;
        this.b = ly4Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        ya1 ya1Var = this.a;
        ly4 ly4Var = this.b;
        Iterator it = ya1Var.e.values().iterator();
        while (it.hasNext()) {
            ((xq4) it.next()).a();
        }
        Timer timer = new Timer();
        timer.schedule(new va1(ya1Var, ly4Var, timer), 1000L);
        return y44.a;
    }
}
