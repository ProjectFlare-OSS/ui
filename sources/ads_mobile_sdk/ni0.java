package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw0;
import defpackage.gm4;
import defpackage.i04;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ni0 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ pi0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni0(pi0 pi0Var) {
        super(0);
        this.a = pi0Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        Object objInvoke;
        cm0 cm0Var;
        pi0 pi0Var = this.a;
        kk2 kk2Var = pi0Var.c;
        iq0 iq0Var = iq0.CUI_NAME_INIT_FIREBASE_ANALYTICS;
        e33 e33Var = new e33(new qd2(), new e91(), new eg2(), new o6());
        p23 p23Var = c33.b().a;
        cw0 cw0Var = cw0.a;
        if (p23Var == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
            try {
                try {
                    cm0 cm0Var2 = pi0Var.d;
                    cm0Var2.getClass();
                    if (!((Boolean) cm0Var2.a("gads:firebase_analytics_integration:enabled", Boolean.TRUE, vl.b)).booleanValue()) {
                        defpackage.t83.g(o82VarA, null);
                        return null;
                    }
                    objInvoke = Class.forName(pi0Var.d.D()).getMethod("getInstance", Context.class).invoke(null, pi0Var.a);
                } catch (Exception e) {
                    r33.a("Exception while getting Firebase Analytics SDK instance", e, 4);
                    objInvoke = null;
                }
                if (objInvoke instanceof ip0) {
                    r33.a((ip0) objInvoke, false);
                }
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
                try {
                    cm0Var = pi0Var.d;
                    cm0Var.getClass();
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
            } catch (Exception e2) {
                r33.a("Exception while getting Firebase Analytics SDK instance", e2, 4);
                objInvoke = null;
            }
            if (!((Boolean) cm0Var.a("gads:firebase_analytics_integration:enabled", Boolean.TRUE, vl.b)).booleanValue()) {
                defpackage.t83.g(p23VarA, null);
                return null;
            }
            objInvoke = Class.forName(pi0Var.d.D()).getMethod("getInstance", Context.class).invoke(null, pi0Var.a);
            if (objInvoke instanceof ip0) {
                r33.a((ip0) objInvoke, false);
            }
            defpackage.t83.g(p23VarA, null);
        }
        return objInvoke;
    }
}
