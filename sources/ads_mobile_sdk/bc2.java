package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.e73;
import defpackage.ev4;
import defpackage.wx4;
import defpackage.xv4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bc2 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ gc2 a;
    public final /* synthetic */ ev4 b;
    public final /* synthetic */ e73 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc2(e73 e73Var, gc2 gc2Var, ev4 ev4Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = gc2Var;
        this.b = ev4Var;
        this.c = e73Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new bc2(this.c, this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((bc2) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        gc2 gc2Var = this.a;
        defpackage.dr1[] dr1VarArr = gc2.y;
        xv4 xv4Var = gc2Var.n;
        if (xv4Var != null) {
            xv4Var.a(db2.a((ip0) this.b, this.c));
        }
        return y44.a;
    }
}
