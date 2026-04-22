package defpackage;

import ads_mobile_sdk.ag1;
import ads_mobile_sdk.bl2;
import ads_mobile_sdk.ej2;
import ads_mobile_sdk.ik2;
import ads_mobile_sdk.mf;
import ads_mobile_sdk.oa1;
import ads_mobile_sdk.rz0;
import ads_mobile_sdk.u91;
import ads_mobile_sdk.we;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sl4 implements jn4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ rz0 b;
    public final /* synthetic */ ky4 c;

    public /* synthetic */ sl4(rz0 rz0Var, ky4 ky4Var, int i) {
        this.a = i;
        this.b = rz0Var;
        this.c = ky4Var;
    }

    @Override // defpackage.jn4
    public final void a() {
        int i = this.a;
        ky4 ky4Var = this.c;
        rz0 rz0Var = this.b;
        switch (i) {
            case 0:
                ej2.a((ag1) rz0Var, (ej2) ky4Var);
                break;
            case 1:
                ik2.a((bl2) rz0Var, (ik2) ky4Var);
                break;
            case 2:
                mf.a((bl2) rz0Var, (mf) ky4Var);
                break;
            case 3:
                oa1.a((bl2) rz0Var, (oa1) ky4Var);
                break;
            case 4:
                u91.a((ag1) rz0Var, (u91) ky4Var);
                break;
            default:
                we.a((ag1) rz0Var, (we) ky4Var);
                break;
        }
    }
}
