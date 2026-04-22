package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ed4;
import defpackage.p14;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yb3 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ defpackage.xx2 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ac3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb3(defpackage.xx2 xx2Var, String str, ac3 ac3Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = xx2Var;
        this.b = str;
        this.c = ac3Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new yb3(this.a, this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((yb3) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        defpackage.xx2 xx2Var = this.a;
        String str = this.b;
        jt jtVar = this.c.g.c;
        new p14(8);
        defpackage.yx2 yx2Var = (defpackage.yx2) xx2Var;
        yx2Var.getClass();
        if (!ed4.h.b()) {
            throw ed4.a();
        }
        yx2Var.a.prefetchUrl(str, null, jtVar, new defpackage.nw(new defpackage.bw2()));
        return y44.a;
    }
}
