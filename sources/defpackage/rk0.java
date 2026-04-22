package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rk0 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rk0(int i, ee0 ee0Var, int i2) {
        super(i, ee0Var);
        this.t = i2;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        switch (this.t) {
            case 0:
                rk0 rk0Var = new rk0(2, ee0Var, 0);
                rk0Var.u = obj;
                return rk0Var;
            case 1:
                rk0 rk0Var2 = new rk0(2, ee0Var, 1);
                rk0Var2.u = obj;
                return rk0Var2;
            case 2:
                rk0 rk0Var3 = new rk0(2, ee0Var, 2);
                rk0Var3.u = obj;
                return rk0Var3;
            default:
                rk0 rk0Var4 = new rk0(2, ee0Var, 3);
                rk0Var4.u = obj;
                return rk0Var4;
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                return ((rk0) create((vq3) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 1:
                return ((rk0) create((z13) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 2:
                ((rk0) create((String) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
            default:
                return ((rk0) create((kk3) obj, (ee0) obj2)).invokeSuspend(y44Var);
        }
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.t) {
            case 0:
                wx4.L(obj);
                return Boolean.valueOf(!(((vq3) this.u) instanceof j01));
            case 1:
                wx4.L(obj);
                return Boolean.valueOf(((z13) this.u) == z13.a);
            case 2:
                wx4.L(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.u));
                return y44.a;
            default:
                wx4.L(obj);
                return Boolean.valueOf(((kk3) this.u) != kk3.a);
        }
    }
}
