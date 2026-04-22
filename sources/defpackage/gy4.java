package defpackage;

import ads_mobile_sdk.co2;
import ads_mobile_sdk.h1;
import ads_mobile_sdk.ip0;
import ads_mobile_sdk.q33;
import ads_mobile_sdk.v41;
import ads_mobile_sdk.w41;
import ads_mobile_sdk.yg0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gy4 extends yg0 implements kz4 {
    @Override // defpackage.kz4
    public final Object a(co2 co2Var, h1 h1Var, e73 e73Var, ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            co2 co2Var2 = co2Var;
            h1 h1Var2 = h1Var;
            e73 e73Var2 = e73Var;
            w41 w41Var = new w41("onAdLoaded", str, value, null, co2Var2, h1Var2, e73Var2);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(w41Var, null), 2);
            co2Var = co2Var2;
            h1Var = h1Var2;
            e73Var = e73Var2;
        }
        return y44.a;
    }

    @Override // defpackage.kz4
    public final Object a(ip0 ip0Var, e73 e73Var, ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            ip0 ip0Var2 = ip0Var;
            e73 e73Var2 = e73Var;
            v41 v41Var = new v41("onAdFailedToLoad", str, value, null, ip0Var2, e73Var2);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(v41Var, null), 2);
            ip0Var = ip0Var2;
            e73Var = e73Var2;
        }
        return y44.a;
    }
}
