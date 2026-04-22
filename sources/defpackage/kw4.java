package defpackage;

import ads_mobile_sdk.j;
import ads_mobile_sdk.le1;
import ads_mobile_sdk.po0;
import ads_mobile_sdk.xp0;
import java.util.ArrayList;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kw4 extends po0 {
    public final void e(ArrayList arrayList) {
        b();
        xp0 xp0Var = (xp0) this.b;
        RandomAccess randomAccess = xp0Var.experimentId_;
        if (!((j) randomAccess).a) {
            le1 le1Var = (le1) randomAccess;
            xp0Var.experimentId_ = le1Var.a(le1Var.c * 2);
        }
        em4.a(arrayList, xp0Var.experimentId_);
    }
}
