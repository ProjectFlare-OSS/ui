package ads_mobile_sdk;

import android.app.Activity;
import android.view.ViewGroup;
import android.view.Window;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kj1 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ lj1 b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ uh2 d;
    public final /* synthetic */ Activity e;
    public final /* synthetic */ Window f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj1(lj1 lj1Var, ViewGroup viewGroup, uh2 uh2Var, Activity activity, Window window, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = lj1Var;
        this.c = viewGroup;
        this.d = uh2Var;
        this.e = activity;
        this.f = window;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new kj1(this.b, this.c, this.d, this.e, this.f, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((kj1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            lj1 lj1Var = this.b;
            ViewGroup viewGroup = this.c;
            uh2 uh2Var = this.d;
            Activity activity = this.e;
            Window window = this.f;
            window.getClass();
            lj1 lj1Var2 = this.b;
            bs0 bs0Var = lj1Var2.h;
            ss0 ss0Var = lj1Var2.g;
            this.a = 1;
            Object objA = lj1Var.a(viewGroup, uh2Var, activity, window, bs0Var, ss0Var, this);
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
