package ads_mobile_sdk;

import android.net.Network;
import android.net.NetworkCapabilities;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vt1 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ eu1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Network d;
    public final /* synthetic */ NetworkCapabilities e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt1(eu1 eu1Var, long j, Network network, NetworkCapabilities networkCapabilities, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = eu1Var;
        this.c = j;
        this.d = network;
        this.e = networkCapabilities;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new vt1(this.b, this.c, this.d, this.e, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((vt1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            eu1 eu1Var = this.b;
            long j = this.c;
            Network network = this.d;
            NetworkCapabilities networkCapabilities = this.e;
            this.a = 1;
            Object objA = eu1Var.a(j, network, networkCapabilities, false, this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objA == lf0Var) {
                return lf0Var;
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
