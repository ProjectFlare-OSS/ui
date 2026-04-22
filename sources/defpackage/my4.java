package defpackage;

import ads_mobile_sdk.bs0;
import ads_mobile_sdk.fs0;
import ads_mobile_sdk.kq0;
import ads_mobile_sdk.ks0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class my4 implements yi4 {
    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, ee0 ee0Var) {
        boolean zContains = map.keySet().contains("start");
        y44 y44Var = y44.a;
        if (zContains) {
            ks0 ks0VarB = bs0Var.b();
            ks0VarB.j.incrementAndGet();
            ks0VarB.f();
            return y44Var;
        }
        if (map.keySet().contains("stop")) {
            ks0 ks0VarB2 = bs0Var.b();
            ks0VarB2.j.decrementAndGet();
            ks0VarB2.f();
            return y44Var;
        }
        if (map.keySet().contains("cancel")) {
            ks0 ks0VarB3 = bs0Var.b();
            ks0VarB3.i.set(true);
            mk5.T(ks0VarB3.c, null, new fs0(ks0VarB3, null), 3);
            ks0VarB3.f();
        }
        return y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_DELAY_PAGE_LOADED;
    }

    @Override // defpackage.yi4
    public final boolean c() {
        return true;
    }
}
