package ads_mobile_sdk;

import android.view.WindowManager;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class od1 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ WindowManager a;
    public final /* synthetic */ bs0 b;
    public final /* synthetic */ WindowManager.LayoutParams c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od1(WindowManager windowManager, bs0 bs0Var, WindowManager.LayoutParams layoutParams, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = windowManager;
        this.b = bs0Var;
        this.c = layoutParams;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new od1(this.a, this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((od1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        this.a.updateViewLayout(this.b, this.c);
        return y44.a;
    }
}
