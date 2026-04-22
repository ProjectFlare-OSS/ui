package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ze2 extends kc0 {
    public static final String e = g02.g("NetworkMeteredCtrlr");

    @Override // defpackage.kc0
    public final boolean a(og4 og4Var) {
        return og4Var.j.a == 5;
    }

    @Override // defpackage.kc0
    public final boolean b(Object obj) {
        cf2 cf2Var = (cf2) obj;
        if (Build.VERSION.SDK_INT >= 26) {
            return (cf2Var.a && cf2Var.c) ? false : true;
        }
        g02.e().b(e, "Metered network constraint is not supported before API 26, only checking for connected state.", new Throwable[0]);
        return !cf2Var.a;
    }
}
