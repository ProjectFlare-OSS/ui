package ads_mobile_sdk;

import android.app.Activity;
import defpackage.xi2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cm extends fk {
    public final f91 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm(f91 f91Var) {
        super(f91Var);
        f91Var.getClass();
        this.b = f91Var;
    }

    public final void show(Activity activity, xi2 xi2Var) {
        activity.getClass();
        xi2Var.getClass();
        f91 f91Var = this.b;
        f91Var.getClass();
        pd0 pd0VarH = f91Var.h();
        synchronized (pd0VarH) {
            pd0VarH.m = xi2Var;
        }
        f91Var.a(activity);
    }
}
