package ads_mobile_sdk;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import defpackage.dv3;
import defpackage.sp3;
import defpackage.wx4;
import defpackage.y44;
import defpackage.z15;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fc2 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ a61 a;
    public final /* synthetic */ gc2 b;
    public final /* synthetic */ a61 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc2(a61 a61Var, gc2 gc2Var, a61 a61Var2, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = a61Var;
        this.b = gc2Var;
        this.c = a61Var2;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new fc2(this.a, this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((fc2) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        z15 z15VarK;
        wx4.L(obj);
        a61 a61Var = this.a;
        if (a61Var != null && (z15VarK = a61Var.k()) != null) {
            z15VarK.a();
        }
        this.b.b().removeAllViews();
        this.b.b().a(this.c.j());
        View viewL = this.c.l();
        ViewParent parent = viewL.getParent();
        if (parent instanceof ViewGroup) {
            String str = ((a61) this.b.c().a()).getResponseInfo().a;
            sp3 sp3Var = fp0.a;
            fp0.c("Banner view provided from " + str + " already has a parent view. Removing its old parent.", null);
            ((ViewGroup) parent).removeView(viewL);
        }
        this.b.b().addView(viewL);
        return y44.a;
    }
}
