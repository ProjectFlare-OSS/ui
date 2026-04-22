package defpackage;

import ads_mobile_sdk.fi1;
import ads_mobile_sdk.gi1;
import ads_mobile_sdk.hi1;
import ads_mobile_sdk.q33;
import ads_mobile_sdk.yg0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class to4 extends yg0 implements aq4 {
    @Override // defpackage.aq4
    public final Object c(ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            hi1 hi1Var = new hi1("onMraidUnload", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(hi1Var, null), 2);
        }
        return y44.a;
    }

    @Override // defpackage.aq4
    public final y44 d(ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            fi1 fi1Var = new fi1("onMraidAdResized", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(fi1Var, null), 2);
        }
        return y44.a;
    }

    @Override // defpackage.aq4
    public final y44 h(ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            gi1 gi1Var = new gi1("onMraidResizedAdClosed", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(gi1Var, null), 2);
        }
        return y44.a;
    }
}
