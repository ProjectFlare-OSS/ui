package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oo extends dv3 implements defpackage.e91 {
    public yc2 a;
    public qo b;
    public int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ qo e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo(long j, qo qoVar, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.d = j;
        this.e = qoVar;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new oo(this.d, this.e, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new oo(this.d, this.e, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        qo qoVar;
        yc2 yc2Var;
        int i = this.c;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        if (i == 0) {
            wx4.L(obj);
            long j = this.d;
            this.c = 1;
            if (defpackage.rx.t(j, this) != lf0Var) {
            }
            return lf0Var;
        }
        if (i != 1) {
            if (i != 2) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qoVar = this.b;
            yc2Var = this.a;
            wx4.L(obj);
            try {
                qoVar.j = qoVar.b();
                qoVar.k = null;
                return y44.a;
            } finally {
                yc2Var.c(null);
            }
        }
        wx4.L(obj);
        qoVar = this.e;
        yc2 yc2Var2 = qoVar.h;
        this.a = yc2Var2;
        this.b = qoVar;
        this.c = 2;
        if (yc2Var2.b(this) != lf0Var) {
            yc2Var = yc2Var2;
            qoVar.j = qoVar.b();
            qoVar.k = null;
            return y44.a;
        }
        return lf0Var;
    }
}
