package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ek3 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public int u;
    public final /* synthetic */ ik3 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ek3(ik3 ik3Var, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.v = ik3Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        ik3 ik3Var = this.v;
        switch (i) {
            case 0:
                return new ek3(ik3Var, ee0Var, 0);
            default:
                return new ek3(ik3Var, ee0Var, 1);
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.t;
        y44 y44Var = y44.a;
        kf0 kf0Var = (kf0) obj;
        ee0 ee0Var = (ee0) obj2;
        switch (i) {
        }
        return ((ek3) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        Object obj2 = y44.a;
        lf0 lf0Var = lf0.a;
        ik3 ik3Var = this.v;
        int i2 = 1;
        ee0 ee0Var = null;
        switch (i) {
            case 0:
                int i3 = this.u;
                if (i3 != 0) {
                    if (i3 == 1) {
                        wx4.L(obj);
                        return obj2;
                    }
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wx4.L(obj);
                i31 data = ik3Var.e.getData();
                x31 x31Var = new x31(ik3Var, ee0Var, i2);
                int i4 = 2;
                pt ptVar = new pt(data, x31Var, i4);
                xk0 xk0Var = new xk0(i4, ik3Var);
                this.u = 1;
                return ptVar.collect(xk0Var, this) == lf0Var ? lf0Var : obj2;
            default:
                int i5 = this.u;
                try {
                    if (i5 == 0) {
                        wx4.L(obj);
                        kk0 kk0Var = ik3Var.e;
                        gk3 gk3Var = new gk3(ik3Var, ee0Var, 0);
                        this.u = 1;
                        if (kk0Var.a(gk3Var, this) == lf0Var) {
                            obj2 = lf0Var;
                        }
                    } else {
                        if (i5 != 1) {
                            xw.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wx4.L(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    gh3 gh3Var = ik3Var.h;
                    if (gh3Var == null) {
                        um1.w("localSessionData");
                        throw null;
                    }
                    ik3Var.d.getClass();
                    ik3Var.h = gh3.a(gh3Var, null, e04.a(), null, 5);
                    return obj2;
                }
        }
    }
}
