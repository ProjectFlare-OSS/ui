package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h22 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ j22 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h22(j22 j22Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = j22Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new h22(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new h22(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        List list = this.a.g;
        if (list == null) {
            defpackage.um1.w("renderingJobs");
            throw null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((defpackage.ep1) it.next()).c(new CancellationException("Best possible ad config has been rendered, cancelling inflight renderers."));
        }
        return y44.a;
    }
}
