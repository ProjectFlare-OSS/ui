package defpackage;

import ads_mobile_sdk.ro0;
import ads_mobile_sdk.zk0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lf extends dv3 implements e91 {
    public final /* synthetic */ int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lf(int i, ee0 ee0Var, int i2) {
        super(i, ee0Var);
        this.t = i2;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        switch (this.t) {
            case 0:
                return new lf(2, ee0Var, 0);
            case 1:
                return new lf(2, ee0Var, 1);
            case 2:
                return new lf(2, ee0Var, 2);
            case 3:
                return new lf(2, ee0Var, 3);
            default:
                return new lf(2, ee0Var, 4);
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.t;
        int i2 = 2;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                break;
            case 1:
                ((lf) create((j31) obj, (ee0) obj2)).invokeSuspend(y44Var);
                break;
            case 2:
                break;
            case 3:
                new lf(i2, (ee0) obj2, 3);
                wx4.L(y44Var);
                break;
            default:
                new lf(i2, (ee0) obj2, 4);
                wx4.L(y44Var);
                break;
        }
        return y44Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                wx4.L(obj);
                break;
            case 1:
                wx4.L(obj);
                break;
            case 2:
                wx4.L(obj);
                ny4 ny4VarW = zk0.w();
                ny4VarW.getClass();
                ny4VarW.b();
                zk0 zk0Var = (zk0) ny4VarW.b;
                zk0Var.bitField0_ |= 4;
                zk0Var.hasSdkInitializedPreviously_ = true;
                ro0 ro0VarA = ny4VarW.a();
                ro0VarA.getClass();
                break;
            case 3:
                wx4.L(obj);
                break;
            default:
                wx4.L(obj);
                break;
        }
        return y44Var;
    }
}
