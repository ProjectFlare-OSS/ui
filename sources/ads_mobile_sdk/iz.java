package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iz extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ xz b;
    public final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz(xz xzVar, long j, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = xzVar;
        this.c = j;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new iz(this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new iz(this.b, this.c, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            xz xzVar = this.b;
            AtomicReference atomicReference = xzVar.k;
            defpackage.t70 t70Var = xzVar.m;
            Long l = new Long(this.c);
            this.a = 1;
            Object objA = xzVar.a(atomicReference, t70Var, l, this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objA == lf0Var) {
                return lf0Var;
            }
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wx4.L(obj);
        }
        return y44.a;
    }
}
