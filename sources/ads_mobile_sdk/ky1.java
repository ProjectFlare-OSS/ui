package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ly4;
import defpackage.q81;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ky1 extends dv3 implements q81 {
    public final /* synthetic */ qy1 a;
    public final /* synthetic */ ya1 b;
    public final /* synthetic */ ly4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky1(qy1 qy1Var, ya1 ya1Var, ly4 ly4Var, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.a = qy1Var;
        this.b = ya1Var;
        this.c = ly4Var;
    }

    public final defpackage.ee0 create(defpackage.ee0 ee0Var) {
        return new ky1(this.a, this.b, this.c, ee0Var);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return ((ky1) create((defpackage.ee0) obj)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ex1 ex1Var = this.a.c;
        ya1 ya1Var = this.b;
        ly4 ly4Var = this.c;
        ex1Var.getClass();
        ya1Var.getClass();
        ly4Var.getClass();
        return (y44) ex1Var.f.b("FinishJavaScriptSessionService", new uw1(ya1Var, ly4Var));
    }
}
