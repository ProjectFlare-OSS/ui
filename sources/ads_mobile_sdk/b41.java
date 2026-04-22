package ads_mobile_sdk;

import defpackage.cw0;
import defpackage.dv3;
import defpackage.gm4;
import defpackage.i04;
import defpackage.wx4;
import defpackage.y44;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b41 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ c41 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b41(c41 c41Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = c41Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new b41(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new b41(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        c41 c41Var = this.a;
        kk2 kk2Var = c41Var.g;
        iq0 iq0Var = iq0.CUI_NAME_INSTALL_REFERRER_TASK;
        e33 e33Var = new e33(new qd2(), new e91(), new eg2(), new o6());
        p23 p23Var = c33.b().a;
        y44 y44Var = y44.a;
        cw0 cw0Var = cw0.a;
        if (p23Var == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
            try {
                c41Var.h.a(new a41(c41Var));
                defpackage.t83.g(o82VarA, null);
            } catch (Throwable th) {
                try {
                    o82VarA.b(th);
                    if (th instanceof gm4) {
                        throw th;
                    }
                    o82VarA.a(th);
                    if (th instanceof i04) {
                        throw new xq0(th);
                    }
                    if (th instanceof CancellationException) {
                        throw new vo0(th);
                    }
                    if (th instanceof tp0) {
                        throw th;
                    }
                    throw new bp0(th);
                } finally {
                }
            }
        } else {
            p23 p23VarA = c33.a(iq0Var, cw0Var, true);
            try {
                c41Var.h.a(new a41(c41Var));
                defpackage.t83.g(p23VarA, null);
            } catch (Throwable th2) {
                try {
                    p23VarA.b(th2);
                    if (th2 instanceof gm4) {
                        throw th2;
                    }
                    p23VarA.a(th2);
                    if (th2 instanceof i04) {
                        throw new xq0(th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new vo0(th2);
                    }
                    if (th2 instanceof tp0) {
                        throw th2;
                    }
                    throw new bp0(th2);
                } finally {
                }
            }
        }
        return y44Var;
    }
}
