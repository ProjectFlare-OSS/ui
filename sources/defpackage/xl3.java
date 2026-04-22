package defpackage;

import ads_mobile_sdk.vl1;
import com.tombayley.volumepanel.app.ui.modules.preferences.SingleAdPreference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xl3 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public final /* synthetic */ yl3 u;
    public final /* synthetic */ pd2 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xl3(int i, ee0 ee0Var, pd2 pd2Var, yl3 yl3Var) {
        super(2, ee0Var);
        this.t = i;
        this.u = yl3Var;
        this.v = pd2Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        pd2 pd2Var = this.v;
        yl3 yl3Var = this.u;
        switch (i) {
            case 0:
                return new xl3(0, ee0Var, pd2Var, yl3Var);
            default:
                return new xl3(1, ee0Var, pd2Var, yl3Var);
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.t;
        y44 y44Var = y44.a;
        kf0 kf0Var = (kf0) obj;
        ee0 ee0Var = (ee0) obj2;
        switch (i) {
            case 0:
                ((xl3) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
                break;
            default:
                ((xl3) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
                break;
        }
        return y44Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.t;
        pd2 pd2Var = this.v;
        yl3 yl3Var = this.u;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                wx4.L(obj);
                SingleAdPreference singleAdPreference = (SingleAdPreference) yl3Var.m;
                if (singleAdPreference != null) {
                    vl1 vl1Var = pd2Var.a;
                    vl1Var.getClass();
                    singleAdPreference.M = vl1Var;
                    singleAdPreference.L();
                }
                break;
            default:
                wx4.L(obj);
                SingleAdPreference singleAdPreference2 = (SingleAdPreference) yl3Var.m;
                if (singleAdPreference2 != null) {
                    vl1 vl1Var2 = pd2Var.a;
                    vl1Var2.getClass();
                    singleAdPreference2.M = vl1Var2;
                    singleAdPreference2.L();
                }
                break;
        }
        return y44Var;
    }
}
