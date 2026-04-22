package ads_mobile_sdk;

import android.os.Binder;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n43 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ q43 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n43(q43 q43Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = q43Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new n43(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new n43(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        q43 q43Var = this.a;
        q43Var.g.set(true);
        if (q43Var.d.isConnected() || q43Var.d.isConnecting()) {
            q43Var.d.disconnect();
        }
        Binder.flushPendingCommands();
        return y44.a;
    }
}
