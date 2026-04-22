package ads_mobile_sdk;

import android.util.Log;
import defpackage.hx3;
import defpackage.hy4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y72 implements hy4 {
    public final d82 a;

    public y72(d82 d82Var) {
        this.a = d82Var;
    }

    public final void a(u52 u52Var) {
        d82 d82Var = this.a;
        ce1 ce1Var = d82.c;
        ce1Var.a("prewarm(%s)", d82Var.b);
        if (d82Var.a == null) {
            Object[] objArr = {"Play Store not found."};
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", ce1.a(ce1Var.a, "error: %s", objArr));
                return;
            }
            return;
        }
        hx3 hx3Var = new hx3();
        jo2 jo2Var = d82Var.a;
        b82 b82Var = new b82(d82Var, hx3Var, u52Var, hx3Var);
        jo2Var.getClass();
        jo2Var.b(new do2(jo2Var, hx3Var, hx3Var, b82Var));
    }
}
