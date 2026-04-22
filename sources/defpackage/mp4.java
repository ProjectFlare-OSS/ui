package defpackage;

import ads_mobile_sdk.gj2;
import ads_mobile_sdk.hj2;
import ads_mobile_sdk.ij2;
import ads_mobile_sdk.q33;
import ads_mobile_sdk.yg0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mp4 extends yg0 implements nq4 {
    @Override // defpackage.nq4
    public final y44 a(y73 y73Var, ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            y73 y73Var2 = y73Var;
            gj2 gj2Var = new gj2("onRewardGranted", str, value, null, y73Var2);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(gj2Var, null), 2);
            y73Var = y73Var2;
        }
        return y44.a;
    }

    @Override // defpackage.nq4
    public final Object f(ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            hj2 hj2Var = new hj2("onRewardedVideoComplete", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(hj2Var, null), 2);
        }
        return y44.a;
    }

    @Override // defpackage.nq4
    public final Object k(ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            ij2 ij2Var = new ij2("onRewardedVideoStart", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(ij2Var, null), 2);
        }
        return y44.a;
    }
}
