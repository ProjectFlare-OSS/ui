package ads_mobile_sdk;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e02 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ ViewParent a;
    public final /* synthetic */ f02 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e02(ViewParent viewParent, f02 f02Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = viewParent;
        this.b = f02Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new e02(this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new e02(this.a, this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ((ViewGroup) this.a).removeView(this.b.g());
        Context contextB = this.b.L.b();
        if (contextB == null) {
            contextB = this.b.a;
        }
        return Boolean.valueOf(this.b.a(contextB));
    }
}
