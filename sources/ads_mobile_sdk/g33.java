package ads_mobile_sdk;

import defpackage.as4;
import defpackage.cw4;
import defpackage.uy4;
import defpackage.vl4;
import defpackage.wx4;
import defpackage.y44;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g33 extends ug2 {
    public LinkedHashMap k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g33(cw4 cw4Var, vl4 vl4Var, cm0 cm0Var, uy4 uy4Var) {
        super(cw4Var, vl4Var, cm0Var, uy4Var);
        cw4Var.getClass();
        vl4Var.getClass();
        cm0Var.getClass();
        uy4Var.getClass();
    }

    @Override // ads_mobile_sdk.ug2
    public final boolean a() {
        boolean z;
        synchronized (this) {
            try {
                Iterator it = this.j.iterator();
                int length = 0;
                while (it.hasNext()) {
                    length += ((i33) it.next()).b.length;
                }
                cm0 cm0Var = this.c;
                cm0Var.getClass();
                z = length >= ((Number) cm0Var.a("gads:cui_buffer_size", 1000, vl.f)).intValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // ads_mobile_sdk.ug2
    public final long b() {
        cm0 cm0Var = this.c;
        cm0Var.getClass();
        int i = defpackage.es0.d;
        return ((defpackage.es0) cm0Var.a("gads:cui_monitoring_interval_ms", new defpackage.es0(as4.G(5, defpackage.gs0.MINUTES)), vl.j)).a;
    }

    @Override // ads_mobile_sdk.ug2
    public final Object a(defpackage.ee0 ee0Var) {
        Object objU = wx4.u(new f33(this, null), ee0Var);
        return objU == defpackage.lf0.a ? objU : y44.a;
    }
}
