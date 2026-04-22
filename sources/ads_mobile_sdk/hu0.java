package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.view.WindowManager;
import android.widget.FrameLayout;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;
import defpackage.yx4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hu0 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ bs0 a;
    public final /* synthetic */ iu0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu0(bs0 bs0Var, iu0 iu0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = bs0Var;
        this.b = iu0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new hu0(this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new hu0(this.a, this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        FrameLayout frameLayoutC;
        wx4.L(obj);
        this.a.setVisibility(8);
        WindowManager windowManager = (WindowManager) this.b.b.a.get();
        yx4 yx4Var = (yx4) ((tl1) this.b.c.get()).c.get();
        Context context = (yx4Var == null || (frameLayoutC = ((xn1) yx4Var).c()) == null) ? null : frameLayoutC.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        WindowManager windowManager2 = activity != null ? (WindowManager) activity.getSystemService(WindowManager.class) : null;
        if (this.a.getWindowToken() != null) {
            if (windowManager != null) {
                windowManager.removeView(this.a);
            }
            if (windowManager2 != null) {
                windowManager2.removeView(this.a);
            }
        } else {
            r33.a("Failed to remove validator from WindowManager", null, 6);
        }
        return y44.a;
    }
}
