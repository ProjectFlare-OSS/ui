package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.dx4;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y40 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ bs0 a;
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y40(bs0 bs0Var, boolean z, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = bs0Var;
        this.b = z;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new y40(this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new y40(this.a, this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        dx4 dx4Var = this.a.m;
        if (dx4Var != null) {
            vn0 vn0Var = (vn0) dx4Var;
            if ((!this.b || vn0Var.h()) && !vn0Var.f()) {
                rr rrVar = vn0Var.r;
                if (rrVar != null) {
                    rrVar.setVisibility(0);
                }
                vn0Var.s = false;
            } else {
                rr rrVar2 = vn0Var.r;
                if (rrVar2 != null) {
                    rrVar2.setVisibility(8);
                }
                vn0Var.s = true;
            }
        }
        return y44.a;
    }
}
