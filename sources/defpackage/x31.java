package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x31 extends dv3 implements f91 {
    public final /* synthetic */ int t;
    public int u;
    public /* synthetic */ j31 v;
    public /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x31(Object obj, ee0 ee0Var, int i) {
        super(3, ee0Var);
        this.t = i;
        this.x = obj;
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.t;
        y44 y44Var = y44.a;
        Object obj4 = this.x;
        j31 j31Var = (j31) obj;
        switch (i) {
            case 0:
                x31 x31Var = new x31((f41) obj4, (ee0) obj3, 0);
                x31Var.v = j31Var;
                x31Var.w = obj2;
                return x31Var.invokeSuspend(y44Var);
            default:
                x31 x31Var2 = new x31((ik3) obj4, (ee0) obj3, 1);
                x31Var2.v = j31Var;
                x31Var2.w = (Throwable) obj2;
                return x31Var2.invokeSuspend(y44Var);
        }
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        j31 j31Var;
        int i = this.t;
        y44 y44Var = y44.a;
        Object obj2 = this.x;
        lf0 lf0Var = lf0.a;
        switch (i) {
            case 0:
                int i2 = this.u;
                if (i2 == 0) {
                    wx4.L(obj);
                    j31Var = this.v;
                    Object obj3 = this.w;
                    this.v = j31Var;
                    this.u = 1;
                    obj = ((f41) obj2).invoke(obj3, this);
                    if (obj != lf0Var) {
                    }
                } else if (i2 == 1) {
                    j31Var = this.v;
                    wx4.L(obj);
                } else if (i2 != 2) {
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                } else {
                    wx4.L(obj);
                }
                this.v = null;
                this.u = 2;
                if (j31Var.emit(obj, this) != lf0Var) {
                }
                break;
            default:
                int i3 = this.u;
                if (i3 == 0) {
                    wx4.L(obj);
                    j31 j31Var2 = this.v;
                    Throwable th = (Throwable) this.w;
                    kh3 kh3VarA = ((ik3) obj2).b.a(null);
                    gh3 gh3Var = new gh3(kh3VarA, null, null);
                    Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + kh3VarA.a);
                    this.v = null;
                    this.u = 1;
                    if (j31Var2.emit(gh3Var, this) == lf0Var) {
                    }
                } else if (i3 != 1) {
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                } else {
                    wx4.L(obj);
                }
                break;
        }
        return lf0Var;
    }
}
