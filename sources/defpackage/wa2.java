package defpackage;

import androidx.datastore.core.NativeSharedCounter;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wa2 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public final /* synthetic */ ab2 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wa2(ab2 ab2Var, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.u = ab2Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        ab2 ab2Var = this.u;
        switch (i) {
            case 0:
                return new wa2(ab2Var, ee0Var, 0);
            default:
                return new wa2(ab2Var, ee0Var, 1);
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
        return ((wa2) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        NativeSharedCounter nativeSharedCounter = qj3.b;
        ab2 ab2Var = this.u;
        wx4.L(obj);
        switch (i) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((qj3) ab2Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((qj3) ab2Var.i.getValue()).a));
        }
    }
}
