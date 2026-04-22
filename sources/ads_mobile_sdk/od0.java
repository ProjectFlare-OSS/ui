package ads_mobile_sdk;

import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import defpackage.dv3;
import defpackage.rl5;
import defpackage.wx4;
import defpackage.xi2;
import defpackage.y44;
import defpackage.y73;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class od0 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ pd0 a;
    public final /* synthetic */ y73 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od0(defpackage.ee0 ee0Var, pd0 pd0Var, y73 y73Var) {
        super(2, ee0Var);
        this.a = pd0Var;
        this.b = y73Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new od0(ee0Var, this.a, this.b);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new od0((defpackage.ee0) obj2, this.a, this.b).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        xi2 xi2Var;
        wx4.L(obj);
        pd0 pd0Var = this.a;
        synchronized (pd0Var) {
            xi2Var = pd0Var.m;
        }
        if (xi2Var != null) {
            rl5 rl5Var = (rl5) xi2Var;
            this.b.getClass();
            rl5Var.b = true;
            StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) rl5Var.d;
            styleCreatorActivity.runOnUiThread(new defpackage.z73(2, rl5Var, styleCreatorActivity));
        }
        return y44.a;
    }
}
