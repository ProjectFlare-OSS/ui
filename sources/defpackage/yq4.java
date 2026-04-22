package defpackage;

import ads_mobile_sdk.co2;
import ads_mobile_sdk.i51;
import ads_mobile_sdk.j51;
import ads_mobile_sdk.k51;
import ads_mobile_sdk.l51;
import ads_mobile_sdk.q33;
import ads_mobile_sdk.yg0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yq4 extends yg0 implements js4 {
    @Override // defpackage.js4
    public final Object a(co2 co2Var, ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            co2 co2Var2 = co2Var;
            i51 i51Var = new i51("onAdResponse", str, value, null, co2Var2);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(i51Var, null), 2);
            co2Var = co2Var2;
        }
        return y44.a;
    }

    @Override // defpackage.js4
    public final Object b(ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            j51 j51Var = new j51("onRequestStarted", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(j51Var, null), 2);
        }
        return y44.a;
    }

    @Override // defpackage.js4
    public final y44 f() {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            l51 l51Var = new l51("onSignalCollectionSucceeded", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(l51Var, null), 2);
        }
        return y44.a;
    }

    @Override // defpackage.js4
    public final Object a(rr rrVar, ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            kf0 kf0Var = this.a;
            rr rrVar2 = rrVar;
            k51 k51Var = new k51("onSignalCollectionStarted", str, value, null, rrVar2);
            kf0Var.getClass();
            mk5.T(kf0Var, zv0.a, new q33(k51Var, null), 2);
            rrVar = rrVar2;
        }
        return y44.a;
    }
}
