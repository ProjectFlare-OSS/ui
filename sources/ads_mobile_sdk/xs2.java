package ads_mobile_sdk;

import android.content.Context;
import android.util.DisplayMetrics;
import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xs2 implements hw4 {
    public final cw4 a;

    public xs2(cw4 cw4Var) {
        this.a = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        DisplayMetrics displayMetrics = ((Context) this.a.get()).getResources().getDisplayMetrics();
        defpackage.cf1.h(displayMetrics);
        return displayMetrics;
    }
}
