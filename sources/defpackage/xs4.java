package defpackage;

import ads_mobile_sdk.j;
import ads_mobile_sdk.po0;
import ads_mobile_sdk.q8;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xs4 extends po0 {
    public final void e(Set set) {
        b();
        q8 q8Var = (q8) this.b;
        sr4 sr4Var = q8Var.initializedAdapterClasses_;
        if (!((j) sr4Var).a) {
            q8Var.initializedAdapterClasses_ = ei4.c(sr4Var);
        }
        em4.a(set, q8Var.initializedAdapterClasses_);
    }
}
