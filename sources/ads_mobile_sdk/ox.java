package ads_mobile_sdk;

import android.view.MotionEvent;
import android.view.View;
import defpackage.dv3;
import defpackage.ea4;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ox extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ zl2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox(zl2 zl2Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = zl2Var;
    }

    public static final boolean a(zl2 zl2Var, View view, MotionEvent motionEvent) {
        zl2Var.g.set(true);
        view.performClick();
        return false;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        ox oxVar = new ox(this.b, ee0Var);
        oxVar.a = obj;
        return oxVar;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        ox oxVar = new ox(this.b, (defpackage.ee0) obj2);
        oxVar.a = (bs0) obj;
        return oxVar.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        bs0 bs0Var = (bs0) this.a;
        bs0Var.b().r = this.b;
        bs0Var.setOnClickListener(new ea4(18, this.b));
        bs0Var.setOnTouchListener(new defpackage.bl(4, this.b));
        return y44.a;
    }

    public static final void a(zl2 zl2Var, View view) {
        zl2Var.g.set(true);
    }
}
