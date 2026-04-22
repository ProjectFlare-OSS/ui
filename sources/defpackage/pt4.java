package defpackage;

import ads_mobile_sdk.q73;
import ads_mobile_sdk.zh0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pt4 implements dm {
    public final /* synthetic */ int a;
    public final /* synthetic */ q73 b;

    public /* synthetic */ pt4(q73 q73Var, int i) {
        this.a = i;
        this.b = q73Var;
    }

    @Override // defpackage.dm
    public final my1 apply(Object obj) {
        int i = this.a;
        q73 q73Var = this.b;
        switch (i) {
            case 0:
                return q73Var.a((Boolean) obj);
            default:
                return q73Var.b((zh0) obj);
        }
    }
}
