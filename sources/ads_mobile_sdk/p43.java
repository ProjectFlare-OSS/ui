package ads_mobile_sdk;

import android.os.IInterface;
import defpackage.dv3;
import defpackage.el4;
import defpackage.wx4;
import defpackage.y44;
import defpackage.yj4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p43 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ q43 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p43(q43 q43Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = q43Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new p43(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new p43(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        try {
            IInterface service = this.a.d.getService();
            service.getClass();
            String packageName = this.a.b.getPackageName();
            packageName.getClass();
            ((yj4) ((el4) service)).u(new rc0(packageName), this.a);
        } catch (Throwable th) {
            q43 q43Var = this.a;
            jp0 jp0Var = new jp0(th, null, 0 == true ? 1 : 0, 6);
            int i = q43.i;
            if (!q43Var.f.getAndSet(true)) {
                ((defpackage.q70) q43Var.h).N(jp0Var);
            }
            ((w23) this.a.c).a("Throwable caught getting trustless token", th);
        }
        return y44.a;
    }
}
