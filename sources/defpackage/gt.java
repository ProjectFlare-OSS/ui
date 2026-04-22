package defpackage;

import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gt extends dv3 implements e91 {
    public int t;
    public /* synthetic */ boolean u;
    public final /* synthetic */ st v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt(st stVar, ee0 ee0Var) {
        super(2, ee0Var);
        this.v = stVar;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        gt gtVar = new gt(this.v, ee0Var);
        gtVar.u = ((Boolean) obj).booleanValue();
        return gtVar;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((gt) create(bool, (ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z = this.u;
        int i = this.t;
        if (i == 0) {
            wx4.L(obj);
            if (z) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                st stVar = this.v;
                if (jElapsedRealtime - stVar.f > 14400000) {
                    stVar.f = SystemClock.elapsedRealtime();
                    uk5 uk5Var = st.s;
                    Log.v("st", "Skus not fresh, requerying");
                    this.u = z;
                    this.t = 1;
                    Object objF = st.f(stVar, this);
                    lf0 lf0Var = lf0.a;
                    if (objF == lf0Var) {
                        return lf0Var;
                    }
                }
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
