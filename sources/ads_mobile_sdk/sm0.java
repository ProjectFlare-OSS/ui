package ads_mobile_sdk;

import android.view.View;
import defpackage.dv3;
import defpackage.ow4;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sm0 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ tm0 b;
    public final /* synthetic */ View c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm0(tm0 tm0Var, View view, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = tm0Var;
        this.c = view;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new sm0(this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new sm0(this.b, this.c, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            ow4 ow4Var = this.b.E;
            View view = this.c;
            this.a = 1;
            Object objA = ow4Var.a(view, this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objA == lf0Var) {
                return lf0Var;
            }
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wx4.L(obj);
        }
        return y44.a;
    }
}
