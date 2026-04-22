package ads_mobile_sdk;

import android.view.View;
import defpackage.dv3;
import defpackage.q81;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iy1 extends dv3 implements q81 {
    public final /* synthetic */ qy1 a;
    public final /* synthetic */ ya1 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ om0 d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy1(qy1 qy1Var, ya1 ya1Var, View view, om0 om0Var, String str, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.a = qy1Var;
        this.b = ya1Var;
        this.c = view;
        this.d = om0Var;
        this.e = str;
    }

    public final defpackage.ee0 create(defpackage.ee0 ee0Var) {
        return new iy1(this.a, this.b, this.c, this.d, this.e, ee0Var);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return ((iy1) create((defpackage.ee0) obj)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ex1 ex1Var = this.a.c;
        ya1 ya1Var = this.b;
        View view = this.c;
        om0 om0Var = this.d;
        String str = this.e;
        ex1Var.getClass();
        ya1Var.getClass();
        view.getClass();
        om0Var.getClass();
        return (y44) ex1Var.f.b("AddFriendlyObstructionToJavaScriptSessionService", new nw1(ya1Var, view, om0Var, str));
    }
}
