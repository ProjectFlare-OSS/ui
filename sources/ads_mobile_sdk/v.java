package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.as4;
import defpackage.dv3;
import defpackage.ir4;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ x b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = xVar;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new v(this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new v(this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        y44 y44Var;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            cm0 cm0Var = this.b.f;
            cm0Var.getClass();
            int i2 = defpackage.es0.d;
            long j = ((defpackage.es0) cm0Var.a("gads:app_activity_tracker:notify_background_listeners_delay_ms", new defpackage.es0(as4.G(500, defpackage.gs0.MILLISECONDS)), vl.j)).a;
            this.a = 1;
            if (defpackage.rx.t(j, this) == lf0Var) {
                return lf0Var;
            }
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wx4.L(obj);
        }
        x xVar = this.b;
        synchronized (xVar) {
            try {
                if (xVar.k && !xVar.c()) {
                    fp0.b("App is now backgrounded", null);
                    xVar.n = true;
                    int i3 = defpackage.es0.d;
                    xVar.g.getClass();
                    long jH = as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS);
                    for (ir4 ir4Var : xVar.h) {
                        defpackage.kf0 kf0Var = xVar.e;
                        u uVar = new u(ir4Var, jH, null);
                        defpackage.zv0 zv0Var = defpackage.zv0.a;
                        kf0Var.getClass();
                        mk5.T(kf0Var, zv0Var, new q33(uVar, null), 2);
                    }
                }
                y44Var = y44.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y44Var;
    }
}
