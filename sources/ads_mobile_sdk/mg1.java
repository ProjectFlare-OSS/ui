package ads_mobile_sdk;

import defpackage.c6;
import defpackage.h72;
import defpackage.lq4;
import defpackage.q81;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mg1 implements h72 {
    public final /* synthetic */ q81 a;
    public final /* synthetic */ lq4 b;
    public final /* synthetic */ rd0 c;

    public mg1(rd0 rd0Var, yy2 yy2Var, q81 q81Var) {
        this.a = q81Var;
        this.b = yy2Var;
        this.c = rd0Var;
    }

    @Override // defpackage.h72
    public final void onFailure(c6 c6Var) {
        c6Var.getClass();
        ((yy2) this.b).a(c6Var);
    }
}
